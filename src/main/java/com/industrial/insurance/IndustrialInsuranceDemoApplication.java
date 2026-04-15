package com.industrial.insurance;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class IndustrialInsuranceDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(IndustrialInsuranceDemoApplication.class, args);
	}

}
