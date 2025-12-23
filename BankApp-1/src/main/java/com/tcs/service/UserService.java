package com.tcs.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.tcs.Dto.LoginDto;
import com.tcs.controller.UserController;
import com.tcs.entity.User;
import com.tcs.repository.UserRepository;

@Service
public class UserService {

    private final UserController userController;
	@Autowired
	private UserRepository userRepository;

    UserService(UserController userController) {
        this.userController = userController;
    }
//	@Autowired
//    private PasswordEncoder passwordEncoder;
	
	public User loginUser(LoginDto loginDto) {
	    User user = userRepository.findByUsername(loginDto.getUsername());
	    
	    if (user == null) {
	        System.out.println("User not found: " + loginDto.getUsername());
	        throw new IllegalArgumentException("User does not exist");
	    }

	    if (loginDto.getPassword().equals( user.getPassword())) {
	        return user;
	    } else {
	        System.out.println("Password mismatch for user: " + loginDto.getUsername());
	        throw new IllegalArgumentException("Incorrect password");
	    }
	}

}
