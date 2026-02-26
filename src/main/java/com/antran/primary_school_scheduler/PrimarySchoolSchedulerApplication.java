package com.antran.primary_school_scheduler;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PrimarySchoolSchedulerApplication {

	public static void main(String[] args) {
		// Nạp biến môi trường từ file .env vào System properties
		Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
		dotenv.entries().forEach(entry -> System.setProperty(entry.getKey(), entry.getValue()));

		SpringApplication.run(PrimarySchoolSchedulerApplication.class, args);
	}

}
