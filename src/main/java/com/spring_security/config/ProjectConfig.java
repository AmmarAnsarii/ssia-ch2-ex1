package com.spring_security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

import com.spring_security.filter.AuthenticationLoggingFilter;
import com.spring_security.filter.RequestValidationFilter;

@Configuration
public class ProjectConfig {
	
	@Bean
	UserDetailsService userDetailsService() {
		
		UserDetails user = User.withUsername("user")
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
	SecurityFilterChain securityFilterChain(HttpSecurity http) {
		
		http.httpBasic(Customizer.withDefaults());
		
		// We add our custom filter before the authentication filter
		http.addFilterBefore(new RequestValidationFilter(), BasicAuthenticationFilter.class)
		    .addFilterAfter(new AuthenticationLoggingFilter(), BasicAuthenticationFilter.class)
		    .authorizeHttpRequests(req -> req.anyRequest().authenticated());
		
		return http.build();
	}
}
