package com.spring_security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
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

    /**
     * Creates an in-memory user store containing two users.
     *
     * <p>Users:
     * <ul>
     *     <li><b>john</b> - Role: ADMIN</li>
     *     <li><b>jane</b> - Role: MANAGER</li>
     * </ul>
     *
     * <p>Since the users exist only in memory, they are recreated every time
     * the application starts. This is useful for demos and testing without
     * requiring a database.
     *
     * @return an {@link UserDetailsService} backed by an
     *         {@link InMemoryUserDetailsManager}
     */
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
		
		http.csrf(csrf -> csrf.disable());
		
		http.authorizeHttpRequests(c -> c.requestMatchers(HttpMethod.GET, "/a").authenticated()
				                         .requestMatchers(HttpMethod.POST, "/a").permitAll()
				                         .anyRequest().denyAll());
		
		return http.build();
		
	}
}
