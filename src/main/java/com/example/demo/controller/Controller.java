package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.DeleteExchange;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;

@RestController
public class Controller {

	@Autowired
	public UserService userService;
	
	@GetMapping("/")
	public String home() {
	return "Welcome to Feedback Page";
	}
	
	
	@GetMapping("/user")
	public List<User>getAllUsers(){
		return userService.getAllUsers();
	}
	
	@GetMapping("/user/{id}")
	public User getUserByIdUser(@PathVariable Long id) {
		return userService.getUserByIdUser(id);
	}
	
	
	@GetMapping("/user/email/{email}")
	public User getUserByEmail(@PathVariable String email) {
		return userService.getUserByEmail(email);
	}
	
	
	@PostMapping("/user")
	public User createUser(@RequestBody User user) {
	    return userService.createUser(user);
	}
	
	
}
