package com.spring_security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

	@GetMapping("/hello")
	public String hello() {
		return "Hello";
	}
	
	@GetMapping("/a")
	public String getEndpointA() {
		return "getEndpointA is working.";
	}
	
	@PostMapping("/a")
	public String postEndpointA() {
		return "postEndpointA is working.";
	}
	
	@GetMapping("/a/b")
	public String getEndpointAB() {
		return "getEndpointAB is working.";
	}
	
	@GetMapping("/a/b/c")
	public String getEndpointABC() {
		return "getEndpointABC is working.";
	}
}
