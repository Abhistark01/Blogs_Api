package com.abhishek.blog.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhishek.blog.entities.Comments;

public interface CommentRepo extends JpaRepository<Comments, Integer> {
	

}
