package com.spring_security.userdetails;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.annotation.Nullable;


public class DummyUser implements UserDetails {
	
	@Override
	public String getUsername() {
		return "bill";
	}
	
	@Override
	public @Nullable String getPassword() {
		return "12345";
	}
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return List.of(() -> "READ");
	}
}
