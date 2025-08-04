package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.example")
public class Application {

    public static void main(String... args) {

        SpringApplication.run(Application.class, args);

        System.out.println("=================================");
        System.out.println("🚀 CRM System Started Successfully!");
        System.out.println("📊 Camunda Console: http://localhost:8080");
        System.out.println("🔧 H2 Console: http://localhost:8080/h2-console");
        System.out.println("📚 API Docs: http://localhost:8080/swagger-ui.html");
        System.out.println("=================================");
    }

}