package com.spring_security.userdetails;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.User.UserBuilder;
import org.springframework.security.core.userdetails.UserDetails;

public class Learning {
	
	public static void main(String[] args) {
				
		SimpleUser s1 = new SimpleUser("ania", "1234");
		
		System.out.println(String.format("Username: %s, Password: %s,", 
				                         s1.getUsername(), s1.getPassword()));
		
		UserDetails userDetails1 = User.withUsername("john")
				                       .password("XYZ").authorities("write")
				                       .build();
		
		UserBuilder builder = User.builder().username("roki").password("5656");
		
		UserDetails userDetails2 = builder.build();
		
		UserBuilder withUserDetails = User.withUserDetails(userDetails2);
		
	}
	
	

}
