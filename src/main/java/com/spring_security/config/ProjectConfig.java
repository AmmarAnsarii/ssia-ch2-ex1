package com.spring_security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class ProjectConfig {

	@Bean
	UserDetailsService userDetailsService() {
		
		var manager = new InMemoryUserDetailsManager();
		
		UserDetails user1 = User.withUsername("john")
				                .password("1234")
				                .roles("ADMIN")
				                .build();
		
		UserDetails user2 = User.withUsername("jane")
				                .password("1234")
				                .roles("MANAGER")
				                .build();
		
		manager.createUser(user1);
		manager.createUser(user2);
		
		return manager;
	}
	
	@Bean
	PasswordEncoder passwordEncoder() {
		return NoOpPasswordEncoder.getInstance();
	}
	
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) {
		
		http.httpBasic(Customizer.withDefaults());
		
		/**
		 * Rule - Starts with "/admin/" -> followed by whatever, then all endpoints must be authenticated.
		 *  The specific endpoint - "/student/foo" will be authenticated. 
		 */
		http.authorizeHttpRequests(c -> c.requestMatchers("/admin/**").hasAnyRole("ADMIN")
				                         .requestMatchers("/student/foo").authenticated()
				                         .requestMatchers("/mobile-number/{code:[0-9]+}").permitAll()
				                         .anyRequest().authenticated());
		
		http.csrf(csrf -> csrf.disable());
		
		return http.build();		
	}
}
