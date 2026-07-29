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
public class ProjectConfig2 {

	@Bean
	UserDetailsService userDetailsService() {
		
		UserDetails user1 = User.withUsername("john")
				                .password("1234")
				                .roles("ADMIN").build();
		
		UserDetails user2 = User.withUsername("jane")
                                .password("5678")
                                .roles("MANAGER").build();
		
		return new InMemoryUserDetailsManager(user1, user2);
	}
	
	@Bean
	PasswordEncoder passwordEncoder() {
		return NoOpPasswordEncoder.getInstance();
	}
	
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) {
		
		http.httpBasic(Customizer.withDefaults());
		
		/**
		 * This rule means the following.
		 * The USER who has the role ADMIN, for them all the requests are open.
		 * The USER who does not have the role ADMIN, for them the requests will give 403. 
		 */
		// http.authorizeHttpRequests(req -> req.anyRequest().hasRole("ADMIN"));
		
		// Lets try to write this out using the access method.
		http.authorizeHttpRequests(req -> 
		                           req.anyRequest()
		                           .access((auth, context) -> {
		                        	   
		                        	   // We have the list of granted authorities of the user.
		                        	   Collection<? extends GrantedAuthority> 
		                        	   authorities = auth.get().getAuthorities();
		                        	   
		                        	   // now we will iterate over the authorities
		                        	   boolean hasRead = authorities
		                        			             .stream()
		                        			             .anyMatch(a -> a.getAuthority()
		                        			            		   .equals("ROLE_ADMIN"));
		                        	   
		                        	   return new AuthorizationDecision(hasRead);
		                           }));
		
		return http.build();
	}
}
