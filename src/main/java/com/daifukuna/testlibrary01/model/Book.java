package com.daifukuna.testlibrary01.model;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "Books")
public class Book {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	private String title;
	private String author;
	@Temporal(TemporalType.DATE)

	@Column(name = "publication_date")
	private Date publicationDate;

	@Column(name = "is_available")
	private boolean isAvailable;

	@ManyToOne
	@JoinColumn(name = "borrowed_by_user_id")
	private User borrowedBy;

	@Temporal(TemporalType.DATE)
	@Column(name = "borrowed_date")
	private Date borrowedDate;

	@Temporal(TemporalType.DATE)
	@Column(name = "due_date")
	private Date dueDate;

	public Book() {}

	public Book(String title, String author, Date publicationDate, boolean isAvailable) {
		this.title = title;
		this.author = author;
		this.publicationDate = publicationDate;
		this.isAvailable = isAvailable;
	}

	// Getter and Setter methods
	public long getId() { return id; }

	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }

	public String getAuthor() { return author; }
	public void setAuthor(String author) { this.author = author; }

	public Date getPublicationDate() { return publicationDate != null ? new Date(publicationDate.getTime()) : null; }
	public void setPublicationDate(Date publicationDate) { this.publicationDate = publicationDate != null ? new Date(publicationDate.getTime()) : null; }

	public boolean isAvailable() { return isAvailable; }
	public void setAvailable(boolean available) { isAvailable = available; }

	public User getBorrowedBy() { return borrowedBy; }
	public void setBorrowedBy(User borrowedBy) { this.borrowedBy = borrowedBy; }

	public Date getBorrowedDate() { return borrowedDate != null ? new Date(borrowedDate.getTime()) : null; }
	public void setBorrowedDate(Date borrowedDate) { this.borrowedDate = borrowedDate != null ? new Date(borrowedDate.getTime()) : null; }

	public Date getDueDate() { return dueDate != null ? new Date(dueDate.getTime()) : null; }
	public void setDueDate(Date dueDate) { this.dueDate = dueDate != null ? new Date(dueDate.getTime()) : null; }
}
