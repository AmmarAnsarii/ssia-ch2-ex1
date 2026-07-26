package com.spring_security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class ProjectConfig {

	private final AuthenticationProvider authenticationProvider;

	ProjectConfig(AuthenticationProvider authenticationProvider) {
		this.authenticationProvider = authenticationProvider;
	}
	
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) {
		
		http.httpBasic(Customizer.withDefaults());
		
		http.authenticationProvider(
				           authenticationProvider);
		
		http.authorizeHttpRequests(
				req -> req.anyRequest().authenticated());
		
		return http.build();
	}
}
