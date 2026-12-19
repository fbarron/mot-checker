package com.fbarron.mot_checker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class MotCheckerApplication {

	public static void main(String[] args) {
		SpringApplication.run(MotCheckerApplication.class, args);
	}

}
