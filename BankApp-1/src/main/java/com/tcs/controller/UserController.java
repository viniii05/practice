package com.tcs.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

//import com.tcs.Dto.RegistrationDto;
import com.tcs.Dto.LoginDto;
import com.tcs.entity.User;
import com.tcs.service.UserService;

@Controller
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@GetMapping("/input")
	public String showLoginForm(Model model) {
		model.addAttribute("loginDto", new LoginDto());
		return "input";
	}
	
	@PostMapping("/login")
	   public String loginUser(@Validated LoginDto loginDto, BindingResult result, Model model) {
	       if (result.hasErrors()) {
	    	   System.out.println("has error from controller");
	           return "login";  
	       }
	       try {
	           User user = userService.loginUser(loginDto);
	    	   System.out.println("user found from controller");

	           model.addAttribute("message", "Login successful!");
	           return "dashboard"; 
	       } catch (IllegalArgumentException e) {
	           model.addAttribute("error", e.getMessage());
	           return "login";  
	       }
	   }
	
//	@PostMapping("/register")
//    public String registerUser(@Validated RegistrationDto registrationDto, BindingResult result, Model model) {
//        if (result.hasErrors()) {
//            return "register";  
//        }
//
//        try {
//            User user = registrationService.registerUser(registrationDto);
//            model.addAttribute("message", "Registration successful! You can now log in.");
//            return "login";  
//        } catch (IllegalArgumentException e) {
//            model.addAttribute("error", e.getMessage());
//            return "register";  
//        }
//    }

	
}
