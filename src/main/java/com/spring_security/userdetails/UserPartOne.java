package com.spring_security.userdetails;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

/**
 * Now look at this class. 
 * It represents a User in our database.
 * It has getters and setters too.
 * 
 * Now what if we implement the UserDetails class ??
 * Now it is handling 2 responsibilities.
 * It represents our user in the database and also
 * acting as a bridge for Spring Security.
 * 
 * We should separate the responsibilities.
 */
@Entity
@Getter
@Setter
public class UserPartOne {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String username;
	
	private String password;
	
	private String authority;
}
