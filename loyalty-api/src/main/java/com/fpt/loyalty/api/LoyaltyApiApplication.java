package com.fpt.loyalty.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.fpt.loyalty")
public class LoyaltyApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(LoyaltyApiApplication.class, args);
	}

}
