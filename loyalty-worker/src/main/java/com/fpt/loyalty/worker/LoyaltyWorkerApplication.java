package com.fpt.loyalty.worker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.fpt.loyalty")
public class LoyaltyWorkerApplication {

	public static void main(String[] args) {
		SpringApplication.run(LoyaltyWorkerApplication.class, args);
	}

}
