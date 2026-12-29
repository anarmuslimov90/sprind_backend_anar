package com.anar.library.library;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@SpringBootApplication
public class LibraryApplication {

	public static void main(String[] args) {
		SpringApplication.run(LibraryApplication.class, args);
	}

}
@RestController
class HelloController {

	@GetMapping("/")
	public String home() {
		return "Hello Spring Boot!";
	}

	@GetMapping("/student")
	public String student() {
		return "My name is Alex. I am learning Spring Boot!";
	}

	@GetMapping("/minecraft")
	public String minecraft() {
		return "Welcome to Minecraft Server!";
	}

	@GetMapping("/favorite-game")
	public String favoriteGame() {
		return "Minecraft";
	}

	@GetMapping("/about")
	public String about() {
		return "Name: Alex, Age: 20, Hobby: Java and Spring Boot";
	}
}
