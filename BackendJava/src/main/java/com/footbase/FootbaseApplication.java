package com.footbase;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class FootbaseApplication {
    public static void main(String[] args) {
        SpringApplication.run(FootbaseApplication.class, args);
    }
}


