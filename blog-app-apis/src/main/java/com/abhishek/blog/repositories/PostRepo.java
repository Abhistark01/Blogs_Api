package com.abhishek.blog.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abhishek.blog.entities.Post;
import com.abhishek.blog.entities.User;

public interface PostRepo extends JpaRepository<Post, Integer> {
	
     
	List<Post> findByUser(User user);
}
