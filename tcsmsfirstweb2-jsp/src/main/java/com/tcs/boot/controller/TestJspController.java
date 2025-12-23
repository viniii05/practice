package com.tcs.boot.controller;

import java.util.*;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("/testjsp")
public class TestJspController {
	@GetMapping("/send")
	public String method(Model model) {
		ArrayList<Integer> salariesArrayList = new ArrayList<>(Arrays.asList(232343,2465,242,6554,3,22,5,4554323));
		model.addAttribute("pay", salariesArrayList);
		return "2";
	}
}
