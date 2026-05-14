package com.example.demo.service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.Register;
import com.example.demo.entity.User;
import com.example.demo.repo.UserRepo;

@Service
public class RegisterService {

		@Autowired
	    private  UserRepo userRepo;
		@Autowired
	    private  PasswordEncoder passwordEncoder;

	    

	    public User register(Register req) {

	        User user = new User();
	        user.setUsername(req.getUsername());
	        user.setEmail(req.getEmail());
	        user.setPassword(passwordEncoder.encode(req.getPassword()));
	        

	        return userRepo.save(user);
	    }
	
}
