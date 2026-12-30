package com.gaya3.GreetServiceAPI.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name= "Welcome")
public interface GreetFeignClient {
	
	@GetMapping("/Welcome")
	String  getMsg();

}
