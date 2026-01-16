package com.scheduler.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
@EnableScheduling
@SpringBootApplication
public class SchedulerprojectApplication {

	public static void main(String[] args) {
		SpringApplication.run(SchedulerprojectApplication.class, args);
	}

}
