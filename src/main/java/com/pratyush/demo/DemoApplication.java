package com.pratyush.demo;

import com.pratyush.demo.model.User;
import com.pratyush.demo.repository.UserRepository;
import com.pratyush.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

	@Autowired
	private UserService userService;

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}


	@Bean
	CommandLineRunner run() {
		return args -> {
			// Returning a CommandLineRunner bean that Spring Boot will execute when the application starts
			User user = new User();
			user.setName("Pratyush");
			user.setEmail("pratyush@mail.com");

			userService.createUser(user);

			System.out.println("User added to DB");
		};
	}
}
