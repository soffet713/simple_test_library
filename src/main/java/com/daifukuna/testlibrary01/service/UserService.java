package com.daifukuna.testlibrary01.service;

import com.daifukuna.testlibrary01.model.User;
import com.daifukuna.testlibrary01.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@Transactional
	public User registerUser(String username, String password, String firstName, String lastName, LocalDate birthdate,
							 String gender, String email) {
		// Validate required parameters
		if (username == null || username.trim().isEmpty()) {
			throw new IllegalArgumentException("Username cannot be null or empty.");
		}
		if (password == null || password.trim().isEmpty()) {
			throw new IllegalArgumentException("Password cannot be null or empty.");
		}
		if (email == null || email.trim().isEmpty()) {
			throw new IllegalArgumentException("Email cannot be null or empty.");
		}
		if (birthdate == null) {
			throw new IllegalArgumentException("Birthdate cannot be null.");
		}
		
		// Check if a user with the same username already exists
		if (userRepository.findByUsername(username).isPresent()) {
			throw new IllegalArgumentException("That username already exists.");
		}
		// Check if a user with the same email already exists
		if (userRepository.findByEmail(email).isPresent()) {
			throw new IllegalArgumentException("An account with that email already exists.");
		}

		// Create a new user object
		User newUser = new User();
		Date userBirthdate = Date.from(birthdate.atStartOfDay(ZoneId.systemDefault()).toInstant());

		// Set all the values for the new user
		newUser.setFirstName(firstName);
		newUser.setLastName(lastName);
		newUser.setUsername(username);
		newUser.setBirthdate(userBirthdate);
		newUser.setGender(gender);
		newUser.setEmail(email);

		String hashedPassword = passwordEncoder.encode(password);
		newUser.setPassword(hashedPassword);

		// Save the new user and return
		return userRepository.save(newUser);
	}

	public Optional<User> findByUsername(String username) {
		return userRepository.findByUsername(username);
	}

	public List<User> getAllUsers() {
		return userRepository.findAll();
	}
}
