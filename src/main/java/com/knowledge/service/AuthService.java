package com.knowledge.service;

import com.knowledge.dto.*;

public interface AuthService {
	
	AuthResponse signup(SignupRequest request);
	
	AuthResponse login(Credentials credentials );
}