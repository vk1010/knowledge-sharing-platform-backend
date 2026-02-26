package com.knowledge.service;

import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.knowledge.dto.*;
import com.knowledge.entities.User;
import com.knowledge.exception.ResourceNotFoundException;
import com.knowledge.repository.UserRepository;
import com.knowledge.security.JwtUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
	
	private final UserRepository userRepository;
	
	private final PasswordEncoder passwordEncoder;
	
	private final AuthenticationManager authenticationManager;

	private final JwtUtil jwtUtil;
	
	@Override
	public AuthResponse signup(SignupRequest request) {
		if (userRepository.existsByEmail(request.getEmail())) {
			throw new RuntimeException("Email already exists");
		}
		if (userRepository.existsByUsername(request.getUsername())) {
			throw new RuntimeException("Username already exists");
		}
		
		User user = User.builder()
				.username(request.getUsername())
				.email(request.getEmail())
				.password(passwordEncoder.encode(request.getPassword()))
				.role("ROLE_USER")
				.build();
		
		user = userRepository.save(user);
		
		Authentication auth = new UsernamePasswordAuthenticationToken(
				user.getEmail(), null, user.getAuthorities());
		String token = jwtUtil.createToken(auth);
		
		return AuthResponse.builder()
				.token(token)
				.username(user.getUsername())
				.email(user.getEmail())
				.userId(user.getId())
				.build();
	}
	
	@Override
	public AuthResponse login(Credentials credentials) {
		Authentication auth = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(credentials.getEmail(), credentials.getPassword()));
		
		String token = jwtUtil.createToken(auth);
		User user = userRepository.findByEmail(credentials.getEmail())
				.orElseThrow(() -> new ResourceNotFoundException("User not found"));
		
		return AuthResponse.builder()
				.token(token)
				.username(user.getUsername())
				.email(user.getEmail())
				.userId(user.getId())
				.build();
	}
}
