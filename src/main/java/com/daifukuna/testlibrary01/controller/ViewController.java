package com.daifukuna.testlibrary01.controller;

import com.daifukuna.testlibrary01.dto.UserRegistrationDto;
import com.daifukuna.testlibrary01.service.BookService;
import com.daifukuna.testlibrary01.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ViewController {

	private final UserService userService;
	private final BookService bookService; // Inject your BookService

	// Update the constructor to include BookService
	public ViewController(UserService userService, BookService bookService) {
		this.userService = userService;
		this.bookService = bookService;
	}

	@GetMapping("/login")
	public String showLoginPage() {
		return "login"; // This returns the login.html view
	}

	@GetMapping("/register")
	public String showRegistrationPage(Model model) {
		// Add a new DTO object to the model, named "userRegistrationDto"
		model.addAttribute("userRegistrationDto", new UserRegistrationDto());
		return "register";
	}

	@PostMapping("/register")
	public String registerUser(@ModelAttribute("userRegistrationDto") UserRegistrationDto registrationDto, RedirectAttributes redirectAttributes) {
		try {
			userService.registerUser(
					registrationDto.getUsername(),
					registrationDto.getPassword(),
					registrationDto.getFirstName(),
					registrationDto.getLastName(),
					registrationDto.getBirthdate(),
					registrationDto.getGender(),
					registrationDto.getEmail()
			);

			redirectAttributes.addFlashAttribute("successMessage", "Registration successful! Please log in.");
			return "redirect:/login";
		} catch (IllegalArgumentException e) {
			redirectAttributes.addFlashAttribute("errorMessage", "Registration failed: " + e.getMessage());
			return "redirect:/register";
		}
	}

	@GetMapping("/dashboard")
	public String showDashboard() {
		return "dashboard";
	}
}
