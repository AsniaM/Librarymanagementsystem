package com.example.library.modal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name= "library")

public class UserModal {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long bookid;
	public UserModal() {
		super();
	}
	private String title;
	private String author;
	private Long yearpublished;
	private String category;
	private Long copiesavailable;
	public UserModal(Long bookid, String title, String author, Long yearpublished, String category,
			Long copiesavailable) {
		super();
		this.bookid = bookid;
		this.title = title;
		this.author = author;
		this.yearpublished = yearpublished;
		this.category = category;
		this.copiesavailable = copiesavailable;
	}
	
	public Long getBookid() {
		return bookid;
	}
	public void setBookid(Long bookid) {
		this.bookid = bookid;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public Long getYearpublished() {
		return yearpublished;
	}
	public void setYearpublished(Long yearpublished) {
		this.yearpublished = yearpublished;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public Long getCopiesavailable() {
		return copiesavailable;
	}
	public void setCopiesavailable(Long copiesavailable) {
		this.copiesavailable = copiesavailable;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}	