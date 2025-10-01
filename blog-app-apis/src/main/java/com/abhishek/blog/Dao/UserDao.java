package com.abhishek.blog.Dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.abhishek.blog.entities.User;
import com.abhishek.blog.repositories.UserRepo;

@Repository
@CrossOrigin(origins = "http://localhost:3000")
public class UserDao {
	
	@Autowired
	private UserRepo repo;
	
	
	public User saveUser(User user) {
		return repo.save(user);
	}
	
	public User UpdateUserByid(User user, int userid) {
		Optional<User> optional=repo.findById(userid);
		if(optional.isPresent()) {
			user.setId(userid);
			return repo.save(user);
			
		}
		return null;
		
	}
	
	
	public User deleteuserbyid(int userid) {
		Optional<User> optional=repo.findById(userid);
		if(optional.isPresent()) {
			repo.deleteById(userid);
			return optional.get();
		}
		return null;
	}
	
	public User finduserbyid(int userid) {
		Optional<User> optional=repo.findById(userid);
		if(optional.isPresent()) {
			return optional.get();
		}
		return null;
	}
	
	public List<User> getallUser() {
		 return repo.findAll();
			
		}
	

}
