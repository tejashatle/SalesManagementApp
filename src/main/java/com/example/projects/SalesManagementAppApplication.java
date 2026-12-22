package com.example.projects;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {"com.example.project", "com.example.projects"})
@EntityScan(basePackages = {"com.example.project.entity"})
@EnableJpaRepositories(basePackages = {"com.example.project.repository"})
public class SalesManagementAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(SalesManagementAppApplication.class, args);
	}

}
