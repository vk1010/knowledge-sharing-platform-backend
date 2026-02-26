package com.knowledge.service;

import java.util.Optional;

import com.knowledge.entities.User;

public interface UserService {
	Optional <User> findByEmail(String email);
}
