package com.abhishek.blog.Dao;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.abhishek.blog.entities.Post;
import com.abhishek.blog.entities.User;
import com.abhishek.blog.payloads.PostDto;
import com.abhishek.blog.repositories.PostRepo;

@Repository
public class PostDao {
	
	@Autowired
	private PostRepo repo;
	


	public Post  savepost(Post post) {
		// TODO Auto-generated method stub
		return repo.save(post);
		
	}
	
	public Post findById(int postid) {
		Optional<Post> optional=repo.findById(postid);
		if(optional.isPresent()) {
			return optional.get();
		}
		return null;
	}

	public Post deletePost(int postid) {
		// TODO Auto-generated method stub
		Optional<Post> optional =repo.findById(postid);
		if(optional.isPresent()) {
			repo.deleteById(postid);
			return optional.get();
		}
		
		return null;
	}
	

}
