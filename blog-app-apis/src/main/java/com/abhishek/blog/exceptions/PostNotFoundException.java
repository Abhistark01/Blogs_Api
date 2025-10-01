package com.abhishek.blog.exceptions;

public class PostNotFoundException extends RuntimeException {
	

	private String message;

	public PostNotFoundException(String message) {
		super();
		this.message = message;
	}

}
