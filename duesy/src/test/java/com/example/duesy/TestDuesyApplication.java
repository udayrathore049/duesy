package com.example.duesy;

import org.springframework.boot.SpringApplication;

public class TestDuesyApplication {

	public static void main(String[] args) {
		SpringApplication.from(DuesyApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
