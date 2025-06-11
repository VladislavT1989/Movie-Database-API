package com.vladt.moviedatabaseapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MovieDatabaseAPIApplication {

	public static void main(String[] args) {
		SpringApplication.run(MovieDatabaseAPIApplication.class, args);
		System.out.println("Movie Database API is loading...");

		String baseUrl = "http://localhost:8080";
		System.out.println("Application URL: " + baseUrl);
	}

}
