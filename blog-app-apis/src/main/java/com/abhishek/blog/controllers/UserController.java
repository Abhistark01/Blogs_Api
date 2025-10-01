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

import com.abhishek.blog.entities.User;
import com.abhishek.blog.service.UserService;
import com.abhishek.blog.utils.ResponseStructure;
import com.abhishek.blog.payloads.UserDto;



@RestController
@CrossOrigin(origins="http://localhost:3000")
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	private UserService service;
	
	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<UserDto>> save(@RequestBody User user){
		return service.signupUser(user);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<ResponseStructure<UserDto>> update(@RequestBody User user, @PathVariable int id){
		return service.UpdateUser(user,id);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<ResponseStructure<UserDto>> delete(@PathVariable int id){
		return service.DeleteUser(id);
		
	}
	
	@GetMapping("/fetch/{id}")
	public ResponseEntity<ResponseStructure<UserDto>> find(@PathVariable int id){
		return service.fetchUser(id);
	}
	
	@GetMapping("/fetch")
	public ResponseEntity<ResponseStructure<List<User>>> fetchall(){
		return service.fetchall();
	}
}
