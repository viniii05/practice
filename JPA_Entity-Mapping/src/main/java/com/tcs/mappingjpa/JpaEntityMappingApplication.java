package com.tcs.mappingjpa;

import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.tcs.mappingjpa.entity.Book;
import com.tcs.mappingjpa.entity.Page;
import com.tcs.mappingjpa.repository.BookRepository;
import com.tcs.mappingjpa.repository.PageRepository;

@SpringBootApplication
public class JpaEntityMappingApplication {
	@Autowired
	BookRepository bookRepository;
	@Autowired
	PageRepository pageRepository;

	public static void main(String[] args) {
		SpringApplication.run(JpaEntityMappingApplication.class, args);
	}

	@Bean
	public CommandLineRunner mappingDemo(BookRepository bookRepository, PageRepository pageRepository) {
		return (args) -> {
			Book book = new Book("Spring", "Rod Johnson", "3435");
			
			Page p1 = new Page(1, "Introduction", "IOC Dependency", book);
			Page p65 = new Page(65, "Java 8 contents", "Java 8", book);
			Page p95 = new Page(95, "Concurrency", "Virtual threads", book);
			book.getPages().add(p1);
			book.getPages().add(p65);
			book.getPages().add(p95);
			bookRepository.save(book);

			Set<Page> pages = book.getPages();
			
			for(Page page: pages) {
				System.out.println(page.getNumber()+ ",  "+ page.getChapter()+",  "+ page.getContent()+",  "+page.getId());
			}
			
			
			Book book2 = new Book("Harry Potter", "J K rowling","5455");
			 Page h1 = new Page (1, "Content", "page1 " , book2);
			 Page h2 = new Page (2, "Content", "page2 " , book2);
			 Page h3 = new Page (3, "Content", "page3 " , book2);

			book2.getPages().add(h1);
			book2.getPages().add(h2);
			book2.getPages().add(h3);
			
			bookRepository.save(book2);

			Set<Page> pages2 = book2.getPages();
			for(Page page: pages2) {
				System.out.println(page.getNumber()+ ",  "+ page.getChapter()+",  "+ page.getContent()+",  "+page.getId());
			}	
					
			Optional<Page> tempPageOptional = pageRepository.findById(1L);
			System.out.println("0987654321  -----------"+tempPageOptional.get());
		};
	}

}
