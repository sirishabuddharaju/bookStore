package com.example.demo;

import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableScheduling;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(
        info = @Info(
        title = "Ecommerc Book Store Management",
        version = "1.0",
        description = "Welcome to E-Book Store",
        contact = @Contact(name ="E-Book Store",email = "e-bookstore@gmail.com")))

@SpringBootApplication
@EnableCaching
@EnableScheduling
public class EcBookStoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(EcBookStoreApplication.class, args);
	}

}
