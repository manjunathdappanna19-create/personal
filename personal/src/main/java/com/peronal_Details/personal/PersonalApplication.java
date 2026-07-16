package com.peronal_Details.personal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories
public class PersonalApplication {

	public static void main(String[] args) {

        SpringApplication.run(PersonalApplication.class, args);
	}

}
