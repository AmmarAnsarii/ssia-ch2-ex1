package com.spring_security.config;

import java.util.Collection;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class ProjectConfig {

	@Bean
	UserDetailsService userDetailsService() {
		
		var manager = new InMemoryUserDetailsManager();
		
		UserDetails user1 = User.withUsername("john")
				                .password("1234")
				                .authorities("READ", "WRITE")
				                .build();
		
		UserDetails user2 = User.withUsername("jane")
				                .password("5678")
				                .authorities("READ", "WRITE", "DELETE")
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
		 * All requests are un-authenticated. 
		 */ 
		// http.authorizeHttpRequests(req -> req.anyRequest().permitAll());
		
		/**
		 * This means that the users with WRITE authority can access all the 
		 * end points in the application.
		 */ 
		// http.authorizeHttpRequests(req -> req.anyRequest().hasAuthority("WRITE"));
		
		/**
		 * This means that the users who have any one of the authority can 
		 * access all the end points in the application.
		 */
		// http.authorizeHttpRequests(req -> req.anyRequest().hasAnyAuthority("WRITE", "READ"));
		
		/**
		 * Business RULE
		 * The user should have the authority - READ and the user
		 * should not have the authority - DELETE 
		 */
		http.authorizeHttpRequests(req ->
		                           req.anyRequest()
		                              .access((auth, context) -> {
		                            	  
		                            	  // [()->"READ", ()-> "WRITE", ()-> "DELETE"]
		                            	  Collection<? extends GrantedAuthority> authorities =
		                            			                   auth.get().getAuthorities();
		                            	  
		                            	  // now we have all the authorities of the user
		                            	  // we will check if one of the authority is READ
		                            	  boolean hasRead = authorities
		                            			            .stream()
		                            			            .anyMatch(a -> a.getAuthority()
		                            			            		.equals("READ"));
		                            	  
		                            	  // we will check if one of the authority is DELETE
		                            	  boolean hasDelete = authorities
		                            			              .stream()
		                            			              .anyMatch(a -> a.getAuthority()
		                            			            		  .equals("DELETE"));
		                            	  
		                            	  return new AuthorizationDecision(hasRead && !hasDelete);
		                              }));
		return http.build();
	}
}
