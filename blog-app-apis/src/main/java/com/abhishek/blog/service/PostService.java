package com.abhishek.blog.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.abhishek.blog.Dao.PostDao;
import com.abhishek.blog.Dao.UserDao;
import com.abhishek.blog.entities.Post;
import com.abhishek.blog.entities.User;
import com.abhishek.blog.exceptions.PostNotFoundException;
import com.abhishek.blog.payloads.PostDto;
import com.abhishek.blog.repositories.PostRepo;
import com.abhishek.blog.repositories.UserRepo;
import com.abhishek.blog.utils.ResponseStructure;

@Service
public class PostService {


	
	@Autowired
	private PostDao dao;
	
	
	@Autowired
	private UserDao userDao;
	
	@Autowired
	private ModelMapper mapper;
	
	@Autowired
	private PostRepo repo;
	
	@Autowired
	private UserRepo repo1;


  
	

	public ResponseEntity<ResponseStructure<PostDto>> savePost(PostDto postDto, int userid) {
		
		
	   User dbUser=userDao.finduserbyid(userid);
	   if(dbUser!=null) {
		   Post post= this.mapper.map(postDto, Post.class);
		   post.setUser(dbUser);
		   
		   Post dbPost=dao.savepost(post);
		   
		  PostDto Dto =this.mapper.map(dbPost, PostDto.class);
		  
		  ResponseStructure<PostDto> structure =new ResponseStructure<PostDto>();
		   structure.setMessage("post is saved successfully");
		   structure.setHttpstatus(HttpStatus.CREATED.value());
		   structure.setData(Dto);
		   
		   return new ResponseEntity<ResponseStructure<PostDto>>(structure, HttpStatus.CREATED);
		   
	 }
	   else {
		   
		throw new PostNotFoundException("Failed to save the post");
	}
		
	}


	public ResponseEntity<ResponseStructure<PostDto>> updatePost(PostDto postDto, int postid) {
		
		 Post post= this.repo.findById(postid).orElseThrow(()->new PostNotFoundException("Failed to update the post"));
		 
		 post.setTitle(postDto.getTitle());
		 post.setContent(postDto.getContent());
		 post.setCreated_At(postDto.getCreated_At());
		 post.setUpdated_At(postDto.getUpdated_At());
		 
		 Post updatePost=this.repo.save(post);
         PostDto dto=this.mapper.map(updatePost, PostDto.class); 	
         
         ResponseStructure<PostDto> structure =new ResponseStructure<PostDto>();
		   structure.setMessage("Post is updated successfully");
		   structure.setHttpstatus(HttpStatus.OK.value());
		   structure.setData(dto);
		   
		   return new ResponseEntity<ResponseStructure<PostDto>>(structure, HttpStatus.OK);
	}


	public ResponseEntity<ResponseStructure<PostDto>> deletepost(int postid) {
		  Post dbpost=dao.deletePost(postid);
		  if(dbpost!=null) {
			  PostDto dto=this.mapper.map(dbpost,PostDto.class);
			  ResponseStructure<PostDto> structure =new ResponseStructure<PostDto>();
			   structure.setMessage("customer is signed up successfully");
			   structure.setHttpstatus(HttpStatus.FORBIDDEN.value());
			   structure.setData(dto);
			   
			   return new ResponseEntity<ResponseStructure<PostDto>>(structure, HttpStatus.FORBIDDEN);
			  
		  }else {
			throw new PostNotFoundException("Failed to delete the post");
		}
		
	}


	public ResponseEntity<ResponseStructure<PostDto>> findpostbyid(int postid) {
	     Post post=this.repo.findById(postid).orElseThrow(()-> new PostNotFoundException("failed to find the post"));
	     PostDto dto=this.mapper.map(post, PostDto.class);
	     ResponseStructure<PostDto> structure =new ResponseStructure<PostDto>();
		   structure.setMessage("Post is found successfully");
		   structure.setHttpstatus(HttpStatus.FOUND.value());
		   structure.setData(dto);
		   
		   return new ResponseEntity<ResponseStructure<PostDto>>(structure, HttpStatus.FOUND);
		   
	}


	public ResponseEntity<ResponseStructure<List<PostDto>>> getpostbyuser(int userid) {
		 User user=this.repo1.findById(userid).orElseThrow(()-> new PostNotFoundException("Failed to find the post through user"));
		 
		 List<Post> posts=this.repo.findByUser(user);
		 List<PostDto> postDtos=posts.stream().map((post)->this.mapper.map(post, PostDto.class)).collect(Collectors.toList());
		 ResponseStructure  <List<PostDto>> structure =new ResponseStructure <List<PostDto>>();
		   structure.setMessage("Post is found successfully");
		   structure.setHttpstatus(HttpStatus.FOUND.value());
		   structure.setData(postDtos);
		   
		   return new ResponseEntity<ResponseStructure<List<PostDto>>>(structure, HttpStatus.FOUND);
	}
	
	
	
	
	
}
