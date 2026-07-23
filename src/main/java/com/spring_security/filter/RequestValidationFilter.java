package com.spring_security.filter;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RequestValidationFilter implements Filter {

	@Override
	public void doFilter(final ServletRequest request,
			             final ServletResponse response,
			             final FilterChain chain) throws IOException, ServletException {

		// First we type cast the parameters into httpservlet request and responses
		HttpServletRequest httpRequest = (HttpServletRequest) request;
		HttpServletResponse httpResponse = (HttpServletResponse) response;
		
		// extracting the specific header from the request
		String header = httpRequest.getHeader("Request-Id");
		
		// if there is no header of our desired type, we set the response status to be 400
		if (header == null || header.isBlank()) {
			httpResponse.setStatus(HttpServletResponse.SC_BAD_REQUEST);
			return;
		}
		
		// passing the request to the next filter in the chain
		chain.doFilter(request, response);
	}

}
