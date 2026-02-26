package com.knowledge.service;

import java.util.Optional;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.knowledge.entities.User;
import com.knowledge.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService, UserDetailsService {
	private final UserRepository userRepository;
	
	 @Override
	 public UserDetails loadUserByUsername(String email) throws RuntimeException {
		 User user =  userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
		 return new org.springframework.security.core.userdetails.User(
			        user.getEmail(),
			        user.getPassword(),
			        user.getAuthorities()
			    );
	 }

	 @Override
	 public Optional<User> findByEmail(String email) {
		return userRepository.findByEmail(email);
	 }
}
