package com.spring_security.service;

import java.util.Arrays;

import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Component;

@Component
public class CustomAuthenticationProvider implements AuthenticationProvider {

	@Override
	public @Nullable Authentication authenticate(final Authentication authentication) 
			                        throws AuthenticationException {
		
		String userName = authentication.getName();
		String password = String.valueOf(authentication.getCredentials());
		
		if ("user".equals(userName) && "1234".equals(password)) {
			System.out.println("Custom Auth provider working !!");
			return new UsernamePasswordAuthenticationToken(userName, password, Arrays.asList());
		}
		else {
		throw new AuthenticationCredentialsNotFoundException("Error!");
		}
	}

	@Override
	public boolean supports(Class<?> authentication) {
		return UsernamePasswordAuthenticationToken
				.class.isAssignableFrom(authentication);
	}

}
