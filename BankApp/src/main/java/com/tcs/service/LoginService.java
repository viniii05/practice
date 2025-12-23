package com.tcs.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.tcs.DTO.LoginDto;
import com.tcs.entity.User;
import com.tcs.repositroy.UserRepository;

@Service
public class LoginService {
	@Autowired
	private UserRepository userRepository;
	@Autowired
    private PasswordEncoder passwordEncoder;

	public User loginUser(LoginDto loginDto) {
	    User user = userRepository.findByUsername(loginDto.getUsername());
	    
	    if (user == null) {
	        System.out.println("User not found: " + loginDto.getUsername());
	        throw new IllegalArgumentException("User does not exist");
	    }

	    if (passwordEncoder.matches(loginDto.getPassword(), user.getPassword())) {
	        return user;
	    } else {
	        System.out.println("Password mismatch for user: " + loginDto.getUsername());
	        throw new IllegalArgumentException("Incorrect password");
	    }
	}

}
