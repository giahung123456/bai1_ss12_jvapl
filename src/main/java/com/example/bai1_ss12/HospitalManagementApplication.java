package com.example.bai1_ss12;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class HospitalManagementApplication {

    public static void main(String[] args) {
  
        ConfigurableApplicationContext context = SpringApplication.run(HospitalManagementApplication.class, args);


        System.out.println("Hospital Web Service is ready on Embedded Tomcat!");
    }
}