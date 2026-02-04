package com.web.logger;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LoggerGenerateApplication {

	public static void main(String[] args) {
		SpringApplication.run(LoggerGenerateApplication.class, args);
		System.out.println("Logger Application Started:------------------------------->>>>>>>>>");
	}

}
