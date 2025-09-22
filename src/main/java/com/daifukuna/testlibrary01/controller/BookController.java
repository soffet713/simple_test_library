package com.daifukuna.testlibrary01.controller;

import com.daifukuna.testlibrary01.model.Book;
import com.daifukuna.testlibrary01.model.User;
import com.daifukuna.testlibrary01.service.BookService;
import com.daifukuna.testlibrary01.service.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Date;
import java.util.Optional;

@Controller
@RequestMapping("/books")
public class BookController {

	private final BookService bookService;
	private final UserService userService;

	public BookController(BookService bookService, UserService userService) {
		this.bookService = bookService;
		this.userService = userService;
	}

	@GetMapping
	public String getAllBooks(@RequestParam(required = false) String search, Model model) {
		try {
			if (search != null && !search.trim().isEmpty()) {
				model.addAttribute("books", bookService.searchBooks(search));
			} else {
				model.addAttribute("books", bookService.findAllBooks());
			}
			return "books";
		} catch (Exception e) {
			model.addAttribute("error", "Unable to load books");
			return "error";
		}
	}

	@GetMapping("/{id}")
	public String getBookById(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
		Book book = findBook(id, redirectAttributes);
		if (book == null) {
			return "redirect:/books";
		}
		model.addAttribute("book", book);
		return "book-detail";
	}

	@PostMapping("/{id}/borrow")
	public String borrowBook(@PathVariable long id,
							 @AuthenticationPrincipal UserDetails userDetails,
							 RedirectAttributes redirectAttributes) {

		// Use the private helper method to get the book and user
		Book foundBook = findBook(id, redirectAttributes);
		if (foundBook == null) {
			return "redirect:/books";
		}
		if (!foundBook.isAvailable()) {
			redirectAttributes.addFlashAttribute("error", "Book is not available for borrowing.");
			return "redirect:/books/" + id;
		}

		User currentUser = findCurrentUser(userDetails, redirectAttributes);
		if (currentUser == null) {
			return "redirect:/login";
		}

		foundBook.setAvailable(false);
		foundBook.setBorrowedBy(currentUser);
		foundBook.setBorrowedDate(new Date());

		bookService.updateBook(foundBook);
		redirectAttributes.addFlashAttribute("success", "Book successfully borrowed.");
		return "redirect:/books/" + id;
	}

	@PostMapping("/{id}/return")
	public String returnBook(@PathVariable long id,
							 @AuthenticationPrincipal UserDetails userDetails,
							 RedirectAttributes redirectAttributes) {

		// Use the private helper method to get the book and user
		Book foundBook = findBook(id, redirectAttributes);
		if (foundBook == null) {
			return "redirect:/books";
		}
		if (foundBook.isAvailable()) {
			redirectAttributes.addFlashAttribute("error", "Book has not been borrowed.");
			return "redirect:/books/" + id;
		}

		User currentUser = findCurrentUser(userDetails, redirectAttributes);
		if (currentUser == null) {
			redirectAttributes.addFlashAttribute("error", "User not found.");
			return "redirect:/books/" + id;
		}
		if (!currentUser.equals(foundBook.getBorrowedBy())) {
			redirectAttributes.addFlashAttribute("error", "You do not have permission to return this book.");
			return "redirect:/books/" + id;
		}

		foundBook.setAvailable(true);
		foundBook.setBorrowedBy(null);
		foundBook.setBorrowedDate(null);

		bookService.updateBook(foundBook);
		redirectAttributes.addFlashAttribute("success", "Book successfully returned.");
		return "redirect:/books/" + id;
	}

	// Private helper method to find the book
	private Book findBook(long id, RedirectAttributes redirectAttributes) {
		try {
			return bookService.findBookById(id);
		} catch (RuntimeException e) {
			redirectAttributes.addFlashAttribute("error", "Book not found.");
			return null;
		}
	}

	// Private helper method to find the current user
	private User findCurrentUser(UserDetails authenticatedUser, RedirectAttributes redirectAttributes) {
		Optional<User> user = userService.findByUsername(authenticatedUser.getUsername());
		if (user.isEmpty()) {
			redirectAttributes.addFlashAttribute("error", "User not found.");
			return null;
		}
		return user.get();
	}
}
