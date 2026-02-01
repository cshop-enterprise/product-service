package com.cshop.microservices.product;

import org.springframework.boot.SpringApplication;

public class TestCshopApplication {

	public static void main(String[] args) {
		SpringApplication.from(CshopApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
