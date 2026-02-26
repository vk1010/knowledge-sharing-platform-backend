package com.knowledge.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.knowledge.dto.ApiResponse;
import com.knowledge.dto.AuthResponse;
import com.knowledge.dto.Credentials;
import com.knowledge.dto.SignupRequest;
import com.knowledge.service.AuthService;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
	private final AuthService authService;

    @PostMapping("/signup")
	public ResponseEntity<?> signup(@Valid @RequestBody SignupRequest request) {
		AuthResponse response = authService.signup(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody Credentials credentials) {
    	return ResponseEntity.ok(authService.login(credentials));
    }
    
    @PostMapping("/logout")
	public ResponseEntity<?> logout() {
		// JWT is stateless, logout handled on frontend by removing token
		return ResponseEntity.ok(new ApiResponse("Logged out successfully", true));
	}
}
