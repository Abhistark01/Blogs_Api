package com.abhishek.blog.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abhishek.blog.payloads.PostDto;
import com.abhishek.blog.service.PostService;
import com.abhishek.blog.utils.ResponseStructure;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/posts")
public class PostController {
	
	@Autowired
	private PostService service;
	
	@PostMapping("/user/{userid}/save")
	public ResponseEntity<ResponseStructure<PostDto>> savepost(@RequestBody PostDto postDto, @PathVariable int userid){
		return service.savePost(postDto,userid);
	}
	
	@PutMapping("/update/{postid}")
	public ResponseEntity<ResponseStructure<PostDto>> updatepost(@RequestBody PostDto postDto, @PathVariable int postid){
		return service.updatePost(postDto,postid);
	}
	
	@DeleteMapping("/delete/{postid}")
	public ResponseEntity<ResponseStructure<PostDto>> deletepost(@PathVariable int postid){
		return service.deletepost(postid);
	}

	@GetMapping("/find/{postid}")
	public ResponseEntity<ResponseStructure<PostDto>> fetchPostbyid(@PathVariable int postid){
		return service.findpostbyid(postid);
	}
	
	@GetMapping("/user/{userid}/fetchall")
	public ResponseEntity<ResponseStructure<List<PostDto>>> getPostByUser(@PathVariable int userid){
		return service.getpostbyuser(userid);
	}
}

