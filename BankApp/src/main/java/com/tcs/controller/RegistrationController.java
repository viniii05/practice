package com.tcs.controller;

import com.tcs.DTO.LoginDto;
import com.tcs.DTO.RegistrationDto;
import com.tcs.entity.Account;
import com.tcs.entity.User;
import com.tcs.repositroy.UserRepository;
import com.tcs.service.BankingService;
import com.tcs.service.LoginService;
import com.tcs.service.RegistrationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/bank/server")
public class RegistrationController {

    @Autowired
    private RegistrationService registrationService;
    
    @Autowired 
    private LoginService loginService;
 
    
    @Autowired
    private BankingService bankingService;
    
    @Autowired
    private UserRepository userRepository ;
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("registrationDto", new RegistrationDto());
        return "register";  
    }
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("loginDto", new LoginDto());
        return "login";
    }
    @PostMapping("/register")
    public String registerUser(@Validated RegistrationDto registrationDto, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "register";  
        }

        try {
            User user = registrationService.registerUser(registrationDto);
            model.addAttribute("message", "Registration successful! You can now log in.");
            return "login";  
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "register";  
        }
    }

   
   @PostMapping("/login")
   public String loginUser(@Validated LoginDto loginDto, BindingResult result, Model model) {
       if (result.hasErrors()) {
    	   System.out.println("has error from controller");
           return "login";  
       }
       try {
           User user = loginService.loginUser(loginDto);
    	   System.out.println("user found from controller");

           model.addAttribute("message", "Login successful!");
           return "dashboard"; 
       } catch (IllegalArgumentException e) {
           model.addAttribute("error", e.getMessage());
           return "login";  
       }
   }
   @GetMapping("/dashboard")
   public String showDashboard(Model model) {
       // Fetch the current logged-in user
       String username = SecurityContextHolder.getContext().getAuthentication().getName();
       
       User user = userRepository.findByUsername(username);
       
       System.out.println("Logged-in user: " + user);

       if (user == null) {
           model.addAttribute("error", "User not found!");
           return "dashboard";
       }

       Account account = bankingService.getAccountByUser(user);

       System.out.println("Account for user " + username + ": " + account);

       if (account == null) {
           model.addAttribute("error", "No account found for the logged-in user.");
       } else {
           model.addAttribute("account", account);
       }

       return "dashboard";
   }
   @GetMapping("/logout")
   public String logout() {
       // Explicitly clear the authentication details
       SecurityContextHolder.clearContext();
       
       // Redirect to login page after logout
       return "redirect:/login";
   }
}
