package com.fitness.userservice.service;

import org.springframework.stereotype.Service;


import com.fitness.userservice.dto.RegisterRequest;
import com.fitness.userservice.dto.UserResponse;
import com.fitness.userservice.modals.User;
import com.fitness.userservice.repository.UserRepository;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@AllArgsConstructor
@Slf4j
public class UserService {

	private final UserRepository userRepository;

	public UserResponse register(RegisterRequest request) {

		if (userRepository.existsByEmail(request.getEmail())) {
			throw new RuntimeException("Email Already Exists");
		}

		User user = new User();
		user.setEmail(request.getEmail());
		user.setPassword(request.getPassword());
		user.setFirstName(request.getFirstName());
		user.setLastName(request.getLastName());

		User savedUser = userRepository.save(user);
		UserResponse userResponse = new UserResponse();
		userResponse.setId(savedUser.getId());
		userResponse.setEmail(savedUser.getEmail());
		userResponse.setPassword(savedUser.getPassword());
		userResponse.setFirstName(savedUser.getFirstName());
		userResponse.setLastName(savedUser.getLastName());
		userResponse.setCreatedAt(savedUser.getCreatedAt());
		userResponse.setUpdatedAt(savedUser.getUpdatedAt());
		return userResponse;

	}

	public UserResponse getUserProfile(String userId) {
		User userProfile = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User Not Found"));

		UserResponse userResponse = new UserResponse();
		userResponse.setId(userProfile.getId());
		userResponse.setEmail(userProfile.getEmail());
		userResponse.setPassword(userProfile.getPassword());
		userResponse.setFirstName(userProfile.getFirstName());
		userResponse.setLastName(userProfile.getLastName());
		userResponse.setCreatedAt(userProfile.getCreatedAt());
		userResponse.setUpdatedAt(userProfile.getUpdatedAt());
		return userResponse;
	}

	public Boolean existByUserId(String userId) {
		log.info("Calling User Service for {}", userId);
		return userRepository.existsById(userId);
	}

}
