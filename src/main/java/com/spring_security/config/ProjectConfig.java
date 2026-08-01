package com.spring_security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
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
		
		UserDetails user1 = User.withUsername("john")
				                .password("1234")
				                .roles("ADMIN").build();
		
		UserDetails user2 = User.withUsername("jane")
				                .password("1234")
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
		
		// Only users with the ROLE ADMIN Can access this /hola endpoint.
		// Only users with MANAGER ROLE can access /ciao endpoint
		// All remaining end points are authenticated.
		http.authorizeHttpRequests(c -> c.requestMatchers("/hola").hasRole("ADMIN")
				                         .requestMatchers("/ciao").hasRole("MANAGER")
				                         .anyRequest().authenticated());
		
//		http.authorizeHttpRequests(req -> 
//		                           req.anyRequest()
//		                           .access((auth, context) -> {
//		                        	   		                        	   
//		                        	   Collection<? extends GrantedAuthority> authorities =
//		                        			   auth.get().getAuthorities();
//		                        	   
//		                        	   // This checks if the user is an admin
//		                        	   boolean isAdmin = authorities
//		                        			             .stream()
//		                        			             .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
//		                        	   
//		                        	   // This checks if the user is an editor
//		                        	   boolean isEditor = authorities
//                      			             .stream()
//                      			             .anyMatch(a -> a.getAuthority().equals("ROLE_EDITOR"));
//		                        	   
//		                        	   /**
//		                        	    * ACCESS GRANTED IF:
//		                        	    * 1) USER IS AN ADMIN
//		                        	    * 2) USER IS NOT AN EDITOR
//		                        	    */
//		                        	   return new AuthorizationDecision(isAdmin && !isEditor);
//		                           }));
		
		return http.build();
	}
	

}
