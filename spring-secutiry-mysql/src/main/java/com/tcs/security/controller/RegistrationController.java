package com.tcs.security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.security.repository.UserRepository;
import com.tcs.security.entity.MyUser;


@RestController
@RequestMapping("/register")
public class RegistrationController {
	
	@Autowired
	UserRepository repository;
	
	@Autowired
	PasswordEncoder encoder;
	
	
	
	@PostMapping("/add")
	public MyUser newUser(@RequestBody MyUser user) {
		user.setPassword(encoder.encode(user.getPassword()));
		return repository.save(user);
	}
}
