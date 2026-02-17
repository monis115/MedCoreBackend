package com.medcore.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MedCoreBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(MedCoreBackendApplication.class, args);
        System.out.println("MedCore Backend is running...! ");
    }

}
