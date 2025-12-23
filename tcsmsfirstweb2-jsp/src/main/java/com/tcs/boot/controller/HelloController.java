package com.tcs.boot.controller;

import java.util.Date;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
@RequestMapping("/test")
public class HelloController {
	
	@RequestMapping(method= RequestMethod.GET)
	public String method(Model model) {
		model.addAttribute("tech", "Spring Boot mvc");
		model.addAttribute("name", "vinii");
		model.addAttribute("company", "TCS");
		Date date =new Date();
		model.addAttribute("date", date);
		
		return"hello";
	}
}
