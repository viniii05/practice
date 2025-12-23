package com.tcs.mappingjpa;

import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.tcs.mappingjpa.entity.Tags;
import com.tcs.mappingjpa.entity.Post;
import com.tcs.mappingjpa.repository.PostRepository;
import com.tcs.mappingjpa.repository.TagsRepository;

@SpringBootApplication
public class JpaEntityMappingApplication implements CommandLineRunner{
	@Autowired
	PostRepository postRepository;
	@Autowired
	TagsRepository tagsRepository;

	public static void main(String[] args) {
		SpringApplication.run(JpaEntityMappingApplication.class, args);
	}

	@Override
	public void run(String...args) throws Exception{
		Post post = new Post("JPA Hibernate Many to Many example using Spring Boot",
				"Learn how to map a many to many relationship using JPA",
				"Code Example with Java Maven");

		
		Tags tag1 = new Tags("Spring Boot");
		Tags tag2 = new Tags("JPA- Hibernate");
		Tags tag3 = new Tags("Annotation configuration");
		
		post.getTags().add(tag1);
		post.getTags().add(tag3);
		post.getTags().add(tag2);
		
		postRepository.save(post);
		
		Post post2 = new Post("JPA Hibernate Many to Many example using Spring Boot",
				"Learn how to map a many to many relationship using JPA",
				"Code Example with Java Maven");

		
		Tags tag11 = new Tags("Spring Boot");
		Tags tag22= new Tags("JPA- Hibernate");
		Tags tag33 = new Tags("Annotation configuration");
		
		post2.getTags().add(tag11);
		post2.getTags().add(tag33);
		post2.getTags().add(tag22);
		
		postRepository.save(post2);
		
		Optional<Post> optional =  postRepository.findById(1L);
		Post postRef = optional.isPresent() ? 
				optional.get(): optional.orElseThrow(() -> new NoSuchElementException("no such id"));
		System.out.println("Post is: "+ optional.get());
		System.out.println("Post is: "+ optional.get().getTitle());
		System.out.println("Post is: "+ optional.get().getDescription());
		System.out.println("Post is: "+ optional.get().getContent());
		
		Set<Tags> tags = optional.get().getTags();
		for(Tags tag: tags) {
			System.out.println("Tag is: " + tag.getName());
		}
		
		
	}
}
