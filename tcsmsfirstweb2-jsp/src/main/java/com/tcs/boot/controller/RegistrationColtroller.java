package com.tcs.boot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestParam;

import com.tcs.boot.model.User;
import com.tcs.boot.repository.UserRepository;

@Controller
public class RegistrationColtroller {
	
	@Autowired
	UserRepository repository;
	
	
	@GetMapping("/signup")
	public String method() {
		return "register";
	}
	
	@PostMapping("/register")
	public String registerUser(@ModelAttribute User user, Model model) {
		if(user.getUsername().length() >= 4 && user.getPassword().length() >= 8) {
			
			User newUser = repository.save(user);
			model.addAttribute("uid", user.getUserId());
			model.addAttribute("username", user.getUsername());
			
			model.addAttribute("password", user.getPassword());

			return "success";
		}
		return "register";
	}

//	@PostMapping("/register")
//	public String registerUser(@RequestParam String username, @RequestParam String password) {
//		if(username.length() >=4 && password.length() >= 8) {
//			return "success";
//		}
//		else return "register";
//	}
}
