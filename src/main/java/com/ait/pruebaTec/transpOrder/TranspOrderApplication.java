package com.ait.pruebaTec.transpOrder;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories
public class TranspOrderApplication {

	public static void main(String[] args) {
		SpringApplication.run(TranspOrderApplication.class, args);
	}

}
