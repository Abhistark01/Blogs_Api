package com.abhishek.blog.Dao;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.abhishek.blog.entities.Comments;
import com.abhishek.blog.repositories.CommentRepo;

@Repository
public class CommentDao {
	
	@Autowired
	private CommentRepo repo;
	
	
	public Comments createComments (Comments comments) {
		return repo.save(comments);
	}
	
	public Comments deleteComments(int commentid) {
		Optional<Comments> optional=repo.findById(commentid);
		if(optional!=null) {
			repo.deleteById(commentid);
			return optional.get();
		}
		return null;
	}

}
