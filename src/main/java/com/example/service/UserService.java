package com.example.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.User;
import com.example.repository.UserRepository;
import com.example.request.LoginRequest;

@Service
public class UserService {
	@Autowired
	private UserRepository userRepository;
	public User add(User user)
	{
		return userRepository.save(user);
	}
	public boolean loginUser(LoginRequest loginRequest) {
	    Optional<User> optionalUser = userRepository.findById(loginRequest.getEmail());

	    if (optionalUser.isEmpty()) {
	        return false; // User not found
	    }

	    User user = optionalUser.get();
	    if (!user.getPassword().equals(loginRequest.getPassword())) {
	        return false; // Wrong password
	    }

	    return true; // Login successful
	}

}
