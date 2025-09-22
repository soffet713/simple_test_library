package com.daifukuna.testlibrary01.service;

import com.daifukuna.testlibrary01.model.Book;
import com.daifukuna.testlibrary01.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

	private final BookRepository bookRepository;

	public BookService(BookRepository bookRepository) {
		this.bookRepository = bookRepository;
	}

	public Book findBookById(long id) {
		return bookRepository.findById(id).orElseThrow(() -> 
			new RuntimeException("Book not found with id: " + id));
	}

	public Book updateBook(Book book) {
		return bookRepository.save(book);
	}

	public List<Book> findAllBooks() {
		return bookRepository.findAll();
	}

	public List<Book> searchBooks(String searchTerm) {
		return bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(searchTerm, searchTerm);
	}
}
