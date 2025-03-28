package com.example.demo;

import java.beans.BeanProperty;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class Service1UserApplication {

	public static void main(String[] args) {
		SpringApplication.run(Service1UserApplication.class, args);
	}
	
	@Bean
	public RestTemplate resttemplate() {
		
		return new RestTemplate();
	}

}
