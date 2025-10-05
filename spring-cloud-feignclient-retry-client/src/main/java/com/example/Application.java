package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
//import org.springframework.retry.annotation.EnableRetry;


@SpringBootApplication
@EnableFeignClients(basePackages = "com.example.external")
public class Application { 

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

}