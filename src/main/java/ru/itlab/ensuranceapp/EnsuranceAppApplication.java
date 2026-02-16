package ru.itlab.ensuranceapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@EnableCaching
@EnableScheduling
@SpringBootApplication
@EnableTransactionManagement
public class EnsuranceAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(EnsuranceAppApplication.class, args);
	}

}
