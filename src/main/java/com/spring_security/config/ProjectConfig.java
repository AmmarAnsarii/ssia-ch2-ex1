package com.spring_security.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.spring_security.services.InMemoryUserDetailsService;

@Configuration
public class ProjectConfig {

	@Bean
	UserDetailsService userDetailsService() {
		
		List<UserDetails> users = List.of(
				User.withUsername("ania").password("1234").authorities("READ").build(), 
                User.withUsername("admin").password("admin").authorities("READ").build(), 
                User.withUsername("miso").password("password").authorities("READ").build());
		
		return new InMemoryUserDetailsService(users);
	}
	
	@Bean
	PasswordEncoder passwordEncoder() {
		return NoOpPasswordEncoder.getInstance();
	}
	
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) {
		
		http.httpBasic(Customizer.withDefaults());
		
		http.authorizeHttpRequests(
				req -> req.anyRequest().authenticated());
		
		return http.build();
	}
}
