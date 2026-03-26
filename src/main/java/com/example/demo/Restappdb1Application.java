package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.klef.fsd", "com.klef.resdb"})
public class Restappdb1Application {
    public static void main(String[] args) {
        SpringApplication.run(Restappdb1Application.class, args);
    }
}