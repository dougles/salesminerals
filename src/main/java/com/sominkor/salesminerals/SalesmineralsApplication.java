package com.sominkor.salesminerals;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SalesmineralsApplication {

	public static void main(String[] args) {
		SpringApplication.run(SalesmineralsApplication.class, args);
	}

}
