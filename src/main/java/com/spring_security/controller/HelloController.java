package com.spring_security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

	@GetMapping("/hello")
	public String hello() {
		return "Hello";
	}
	
	@GetMapping("/admin/foo")
	public String getAdminFoo() {
		return "Admin Endpoint";
	}
	
	@GetMapping("/admin")
	public String getAdmin() {
		return "Admin !!";
	}
	
	@GetMapping("/student/foo")
	public String getStudentFoo() {
		return "Student Endpoint";
	}
	
	@GetMapping("/mobile-number/{code}")
	public String getOtp(@PathVariable final String code) {
		
		String newValue = "XXXXXX";		
		String substring = code.substring(5);
		
		String newNumber = newValue + substring;
		System.out.println("New Mobile Number: " +newNumber);
		
		return "Your OTP has been sent to you mobile number: " +newNumber;
	}
	
	@GetMapping("/video/{country}/{language}")
	public String getVideo(@PathVariable final String country,
			               @PathVariable final String language) {
		
		String message = String.format("Video available for country: %s and language: %s",
				                                                       country, language);
		return message;		
	}
}
