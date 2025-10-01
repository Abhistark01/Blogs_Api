package com.abhishek.blog.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abhishek.blog.entities.Comments;
import com.abhishek.blog.payloads.CommentDto;
import com.abhishek.blog.service.CommentService;
import com.abhishek.blog.utils.ResponseStructure;

@RestController
@RequestMapping("/comment")
public class CommentController {
	
	
	@Autowired
	private CommentService service;
	
	@PostMapping("/user/{userId}/post/{postId}/create")
	public ResponseEntity<ResponseStructure<CommentDto>> creatComment(@RequestBody Comments comments, @PathVariable int userId, @PathVariable int postId){
		return service.createComment(comments,userId,postId);
	}
	
	
	@DeleteMapping("/delete/{commentid}")
	public ResponseEntity<ResponseStructure<CommentDto>> deleteComment(@PathVariable int commentid){
		return service.deleteComment(commentid);
	}
	
	
	

}
