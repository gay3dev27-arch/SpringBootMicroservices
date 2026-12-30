package com.gaya3.WelcomeServiceAPI;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class WelcomeServiceApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(WelcomeServiceApiApplication.class, args);
	}

}
