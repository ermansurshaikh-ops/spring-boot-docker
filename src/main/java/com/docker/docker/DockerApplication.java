package com.docker.docker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DockerApplication {

	public static void main(String[] args) {
		System.out.println("Hello Docker");
		SpringApplication.run(DockerApplication.class, args);

	}

}
