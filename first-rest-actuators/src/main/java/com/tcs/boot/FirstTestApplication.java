package com.tcs.boot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.*;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class FirstTestApplication {

	public static void main(String[] args) {
		SpringApplication.run(FirstTestApplication.class, args);
	}
	@Bean
	@Scope("singleton")
	RestTemplate createTemplate() {
		return new RestTemplate();
	}
}
