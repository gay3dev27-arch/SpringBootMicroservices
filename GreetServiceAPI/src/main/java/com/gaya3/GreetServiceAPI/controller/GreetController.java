package com.gaya3.GreetServiceAPI.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gaya3.GreetServiceAPI.client.GreetFeignClient;

@RestController
public class GreetController {
	private final GreetFeignClient client;
	
	 public GreetController(GreetFeignClient client) {
			this.client=client;
		 }
	 public GreetFeignClient getClient() {
			return client;
		 }

	
	 @GetMapping("/greet")
	    public String greet() {
		 
	        return "Hello Gayatri 🙋‍♀️🙋‍♀️,Hii 👋👋";
	    }


	

	 

}
