package com.tcs.boot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;
import org.springframework.core.env.Environment;
import com.tcs.boot.service.LoanService;

@SpringBootApplication
////@PropertySource("connection properties")
//@PropertySources(value= {@PropertySource("connection.properties")})
public class FirstTestApplication{

	@Autowired
	LoanService loanService;
//	@Value("${username}")
//	String username;
	
	@Autowired
//	private Environment environment;
	
//	void setEnviromnet (Environment env) {
//		this.environment = env;
//	}
	public static void main(String[] args) {
//		ConfigurableApplicationContext context =  
				SpringApplication.run(FirstTestApplication.class, args);
//		Environment environment= context.getEnvironment();
//		System.out.println(environment.getProperty("spring.application.name"));
//		System.out.println(environment.getProperty("username"));
//		System.out.println(environment.getProperty("username"));
	}
	
//	@Override
//	public void run(String...args) throws Exception{
//		System.out.println(username);
//	}

}
