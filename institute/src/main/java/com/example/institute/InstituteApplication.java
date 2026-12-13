package com.example.institute;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class InstituteApplication {

	public static void main(String[] args) {
		SpringApplication.run(
				InstituteApplication.class, args
		);
	}
}