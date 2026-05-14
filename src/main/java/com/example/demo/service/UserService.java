package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.repo.UserRepo;

@Service
public class UserService {

	  private final UserRepo userRepo;

	    public UserService(UserRepo userRepo) {
	        this.userRepo = userRepo;
	    }
	
	public List<User>getAllUsers(){
		return userRepo.findAll();
	}
	
	
	public User getUserByIdUser(Long id) {
		return userRepo.findById(id)
				.orElseThrow(()-> new RuntimeException("Employee not found with this id :"+ id));
	}
	

	public User getUserByEmail(String email) {
		return userRepo.findByEmail(email)
				.orElseThrow(()->new RuntimeException("Email not found "));
	}
	
	
	public User createUser(User user) {
	    return userRepo.save(user);
	}
	
	
}
