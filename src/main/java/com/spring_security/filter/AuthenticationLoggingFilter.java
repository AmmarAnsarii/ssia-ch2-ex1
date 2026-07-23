package com.spring_security.filter;

import java.io.IOException;

import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j(topic = "logging-filter")
public class AuthenticationLoggingFilter extends OncePerRequestFilter {
	
	@Override
	public void doFilterInternal(HttpServletRequest request,
			                     HttpServletResponse response,
			                     FilterChain filterChain) 
			                    		 throws IOException, ServletException {
	
		String header = request.getHeader("Request-Id");
		
		log.info("Successfully authenticated request with the ID: {}", header);
		filterChain.doFilter(request, response);
	}

}
