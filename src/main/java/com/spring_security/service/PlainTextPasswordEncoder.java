package com.spring_security.service;

import java.util.Objects;
import org.jspecify.annotations.Nullable;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * This is the most basic implementation of the password encoder. 
 */
public class PlainTextPasswordEncoder implements PasswordEncoder {

	/**
	 * This method simply takes the input/raw password and returns it
	 * as it is. 
	 */
	@Override
	public @Nullable String encode(@Nullable CharSequence rawPassword) {
		return rawPassword.toString();
	}

	/**
	 * This method simply checks if the input password is the same as the encoded password.
	 * Since we simply return the password as it is, we apply a simple equals. 
	 */
	@Override
	public boolean matches(@Nullable CharSequence rawPassword,
			               @Nullable String encodedPassword) {
		
		return Objects.equals(rawPassword, encodedPassword);
	}
}
