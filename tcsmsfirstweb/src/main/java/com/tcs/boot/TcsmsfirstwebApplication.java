package com.tcs.boot;

import java.sql.Date;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import com.tcs.boot.controller.HelloController;
import com.tcs.boot.model.Product;
import com.tcs.boot.repository.ProductRepository;

@SpringBootApplication
public class TcsmsfirstwebApplication implements ApplicationRunner{

    private final HelloController helloController;
	
	
	
	@Autowired
	ProductRepository repository;

    TcsmsfirstwebApplication(HelloController helloController) {
        this.helloController = helloController;
    }

	public static void main(String[] args) {
		SpringApplication.run(TcsmsfirstwebApplication.class, args);
//		ConfigurableApplicationContext context = SpringApplication
//				.run(TcsmsfirstwebApplication.class, args);
//		
//		String beans[] = context.getBeanDefinitionNames();
//		
//		for(String bean: beans) {
//		System.out.println(bean);
//		}
//		
	}

	@Override
	public void run(ApplicationArguments args) throws Exception {
//		// TODO Auto-generated method stub
//		Product p1 = new Product();
//		p1.setDescription("Charger");
//		p1.setPurchasedOn(Date.valueOf(LocalDate.now()));
//		p1.setQty(12);
//		p1.setPrice(2500);
//		
//		System.out.println( repository.save(p1));
		
	}

}
