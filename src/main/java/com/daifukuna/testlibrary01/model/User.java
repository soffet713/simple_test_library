package com.daifukuna.testlibrary01.model;

import jakarta.persistence.*;

import java.util.Collections;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "Users")
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String firstName;
	private String lastName;

	@Column(unique = true)
	private String username;

	@Column(name = "password_hash", nullable = false)
	private String passwordHash;

	@Temporal(TemporalType.DATE)
	private Date birthdate;
	private String gender;
	private String email;

	@OneToMany(mappedBy = "borrowedBy")
	private List<Book> borrowedBooks;

	public User(String firstName, String lastName, String username, String hashedPassword, Date birthdate, String gender, String email) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.username = username;
		this.passwordHash = hashedPassword;
		this.birthdate = birthdate;
		this.gender = gender;
		this.email = email;
	}

	public User() {}

	public Long getId() {
		return id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public void setPassword(String password) {
		this.passwordHash = password;
	}

	public String getPasswordHash() {
		return this.passwordHash;
	}

	public Date getBirthdate() {
		return birthdate != null ? new Date(birthdate.getTime()) : null;
	}

	public void setBirthdate(Date birthdate) {
		this.birthdate = birthdate != null ? new Date(birthdate.getTime()) : null;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		if (email != null && !email.contains("@")) {
			throw new IllegalArgumentException("Invalid email format");
		}
		this.email = email;
	}

	public List<Book> getBorrowedBooks() {
		return borrowedBooks != null ? Collections.unmodifiableList(borrowedBooks) : null;
	}

	public void setBorrowedBooks(List<Book> borrowedBooks) {
		this.borrowedBooks = borrowedBooks;
	}
}
