package com.spring_security.services;

import java.util.List;
import java.util.Objects;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

public class InMemoryUserDetailsService implements UserDetailsService {
	
	private final List<UserDetails> users;
	
	public InMemoryUserDetailsService(List<UserDetails> users) {
		this.users = users;
	}
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		UserDetails u = users.stream()
				    .filter(user -> Objects.equals(user.getUsername(), username))
				    .findFirst()
				    .orElseThrow(
				    		() -> new UsernameNotFoundException(
				    				"User not found with the username: " +username));
		
		return User.withUserDetails(u).build();
	}

}
