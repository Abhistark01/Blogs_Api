package com.abhishek.blog.exceptions;

public class CommentNotFoundException extends RuntimeException {
	
	private String message;

	public CommentNotFoundException(String message) {
		super();
		this.message = message;
	}
	

	

}
