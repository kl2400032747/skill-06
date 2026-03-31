package com.library;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Spring Boot Online Library MVC Demo.
 *
 * @SpringBootApplication combines:
 *   - @Configuration      : marks as config source
 *   - @EnableAutoConfiguration : enables Spring Boot auto-config
 *   - @ComponentScan      : scans com.library for components
 *
 * Run this class and access endpoints at http://localhost:8080
 */
@SpringBootApplication
public class LibraryApplication {

    public static void main(String[] args) {
        SpringApplication.run(LibraryApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("  Online Library System Started!        ");
        System.out.println("  Base URL: http://localhost:8080        ");
        System.out.println("========================================");
        System.out.println("  Available Endpoints:                  ");
        System.out.println("  GET  /welcome                         ");
        System.out.println("  GET  /count                           ");
        System.out.println("  GET  /price                           ");
        System.out.println("  GET  /books                           ");
        System.out.println("  GET  /books/{id}                      ");
        System.out.println("  GET  /search?title={title}            ");
        System.out.println("  GET  /author/{name}                   ");
        System.out.println("  POST /addbook        (JSON body)      ");
        System.out.println("  GET  /viewbooks                       ");
        System.out.println("========================================\n");
    }
}
