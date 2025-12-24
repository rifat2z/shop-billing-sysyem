package com.supershop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SuperShopApplication {
    public static void main(String[] args) {
        SpringApplication.run(SuperShopApplication.class, args);
        System.out.println("✅ Super Shop Billing System Started!");
        System.out.println("📡 URL: http://localhost:8080");
        System.out.println("📚 Swagger: http://localhost:8080/swagger-ui.html");
    }
}