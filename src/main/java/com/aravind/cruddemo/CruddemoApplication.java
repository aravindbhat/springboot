package com.aravind.cruddemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Configuration;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {

        SpringApplication.run(CruddemoApplication.class, args);
        System.out.println("Application STARTED!!!!!");
	}

}
