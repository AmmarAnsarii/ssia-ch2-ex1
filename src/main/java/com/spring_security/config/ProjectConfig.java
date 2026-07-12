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

import com.spring_security.service.CustomAuthenticationProvider;

@Configuration
public class ProjectConfig {
	
	private final CustomAuthenticationProvider authProvider;
	
	public ProjectConfig(CustomAuthenticationProvider authenticationProvider) {		
		this.authProvider = authenticationProvider;
	}

	/**
	 * Bean to configure and manage the user details service. 
	 */
	@Bean
	UserDetailsService userDetailsService() {
		
		// This is the modern approach
		UserDetails user = User.builder()
				               .username("user")
				               .password("1234")
				               .authorities("read")
				               .build();
		
		return new InMemoryUserDetailsManager(user);
	}
	
	@Bean
	PasswordEncoder passwordEncoder() {
		return NoOpPasswordEncoder.getInstance();
	}
	
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		
		// Due to this, the app will use basic http authentication
		http.httpBasic(Customizer.withDefaults());
		
		http.authenticationProvider(authProvider);
		
		/**
		 * Now we configure all the requests to require authentication.
		 * Meaning they have to provide their credentials: using Basic Authentication.
		 */ 
		http.authorizeHttpRequests(
				req -> req.anyRequest().authenticated());
		
		/**
		 * Using this configuration, we allow all incoming 
		 * requests without any credentials 
		 */
//		http.authorizeHttpRequests(
//				req -> req.anyRequest().permitAll());
		
		return http.build();
	}

}
