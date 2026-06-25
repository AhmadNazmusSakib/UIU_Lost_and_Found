package com.university.lostandfound;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * =============================================
 * UIU Lost and Found System
 * =============================================
 *
 * Main entry point for the Spring Boot application.
 *
 * @SpringBootApplication is a shortcut that enables:
 *   - @Configuration       (marks this as a config class)
 *   - @EnableAutoConfiguration (Spring Boot auto-wires everything)
 *   - @ComponentScan       (finds controllers, services, repositories)
 */
@SpringBootApplication
public class LostAndFoundApplication {

    public static void main(String[] args) {
        // Launches the embedded Tomcat server and starts the app
        SpringApplication.run(LostAndFoundApplication.class, args);
        System.out.println("===========================================");
        System.out.println("  UIU Lost and Found System is RUNNING!");
        System.out.println("  URL:         http://localhost:8080");
        System.out.println("  H2 Console:  http://localhost:8080/h2-console");
        System.out.println("===========================================");
    }
}
