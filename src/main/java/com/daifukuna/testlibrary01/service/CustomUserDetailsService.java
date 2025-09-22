package com.daifukuna.testlibrary01.service;

import com.daifukuna.testlibrary01.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

	private final UserRepository userRepository;

	public CustomUserDetailsService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		return userRepository.findByUsername(username)
				.map(user -> org.springframework.security.core.userdetails.User
						.withUsername(user.getUsername())
						.password(user.getPasswordHash()) // Password must be the hashed version
						.authorities("USER") // Assign a default authority
						.build())
				.orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));
	}
}
