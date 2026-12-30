package com.gaya3.GreetServiceAPI;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class GreetServiceApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(GreetServiceApiApplication.class, args);
	}

}
