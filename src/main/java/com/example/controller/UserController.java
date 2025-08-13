package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.User;
import com.example.request.LoginRequest;
import com.example.service.UserService;
@RestController
public class UserController {
	@Autowired
private UserService userService;
	@PostMapping("/register")
	public User saveUser(@RequestBody  User user)
	{
		return userService.add(user);
	}
	@PostMapping("/login")
	public boolean loginUser(@RequestBody LoginRequest loginRequest)
	{
		return userService.loginUser(loginRequest);
	}
}
