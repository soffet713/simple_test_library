package com.daifukuna.testlibrary01.controller;

import com.daifukuna.testlibrary01.dto.UserRegistrationDto;
import com.daifukuna.testlibrary01.model.User;
import com.daifukuna.testlibrary01.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {

	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@GetMapping
	public List<User> getAllUsers() {
		return userService.getAllUsers();
	}

	@PostMapping
	public ResponseEntity<String> createUser(@Valid @RequestBody UserRegistrationDto userDto) {
		if (userDto == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Request body cannot be null");
		}
		try {
			userService.registerUser(
					userDto.getUsername(),
					userDto.getPassword(),
					userDto.getFirstName(),
					userDto.getLastName(),
					userDto.getBirthdate(),
					userDto.getGender(),
					userDto.getEmail()
			);
			return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully");
		} catch (IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Registration failed");
		}
	}

	@GetMapping("/{username}")
	public ResponseEntity<User> getUserByUsername(@PathVariable String username) {
		try {
			Optional<User> user = userService.findByUsername(username);
			return user.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
}
