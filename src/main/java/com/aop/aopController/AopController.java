package com.aop.aopController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AopController {
	@GetMapping("/error")
	public String triggerError() {
		// Simulate an error by throwing an exception
		throw new RuntimeException("This is a  error 1 !");
	}
	
	
	
	@GetMapping("/error2")
	public String triggerError2() {
		// Simulate an error by throwing an exception
		throw new RuntimeException("This is a error  2 ");
	}
}
