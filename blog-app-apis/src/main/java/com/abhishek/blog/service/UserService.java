package com.abhishek.blog.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.abhishek.blog.Dao.UserDao;
import com.abhishek.blog.entities.User;
import com.abhishek.blog.exceptions.UserNotFoundException;
import com.abhishek.blog.payloads.UserDto;
import com.abhishek.blog.utils.ResponseStructure;

@Service
public class UserService {
	
    @Autowired
	private UserDao dao;
    
    @Autowired
    private ModelMapper mapper;
    
    
    public ResponseEntity<ResponseStructure<UserDto>> signupUser(User user){
    	
        
    	User dbUser=dao.saveUser(user);
    	
    	UserDto dto=this.mapper.map(dbUser, UserDto.class);
    	ResponseStructure<UserDto> structure=new ResponseStructure<UserDto>();
    	structure.setMessage("User save successfully");
    	structure.setHttpstatus(HttpStatus.CREATED.value());
    	structure.setData(dto);
    	return new ResponseEntity<ResponseStructure<UserDto>>(structure, HttpStatus.CREATED);
    }


	public ResponseEntity<ResponseStructure<UserDto>> UpdateUser(User user, int userid) {
		        
		        User dbUser=dao.UpdateUserByid(user, userid);
		        if(dbUser!=null) {
		        	  UserDto dto=this.mapper.map(dbUser, UserDto.class);
		        	ResponseStructure<UserDto> structure = new ResponseStructure<UserDto>();
		        	structure.setMessage("User updated Successfully");
		        	structure.setHttpstatus(HttpStatus.OK.value());
		        	structure.setData(dto);
		        	return new ResponseEntity<ResponseStructure<UserDto>>(structure,HttpStatus.OK);
		        }
		        else {
		        	throw new UserNotFoundException("sorry failed to update the data");
		        }
	}


	public ResponseEntity<ResponseStructure<UserDto>> DeleteUser(int userid) {
		
		User dbUser=dao.deleteuserbyid(userid);
		if(dbUser!=null) {
			UserDto dto=this.mapper.map(dbUser, UserDto.class);
			ResponseStructure<UserDto> structure=new ResponseStructure<UserDto>();
			structure.setMessage("User deleted Successfully");
			structure.setHttpstatus(HttpStatus.FORBIDDEN.value());
			structure.setData(dto);
			return new ResponseEntity<ResponseStructure<UserDto>>(structure,HttpStatus.FORBIDDEN);
			
		}
		else {
			throw new UserNotFoundException("sorry failed to delete the data");
		}
		
	}


	public ResponseEntity<ResponseStructure<UserDto>> fetchUser(int userid) {
		
		User dbUser=dao.finduserbyid(userid);
		if(dbUser!=null) {
			UserDto dto=this.mapper.map(dbUser, UserDto.class);
			ResponseStructure<UserDto> structure= new ResponseStructure<UserDto>();
			structure.setMessage("User updated Successfully");
			structure.setHttpstatus(HttpStatus.FOUND.value());
			structure.setData(dto);
			return new ResponseEntity<ResponseStructure<UserDto>>(structure, HttpStatus.FOUND);
		}
		else {
			throw new UserNotFoundException("sorry failed to find the data");
		}
		
	}


	public ResponseEntity<ResponseStructure<List<User>>> fetchall() {
		List<User> list= dao.getallUser();
		ResponseStructure<List<User>> structure=new ResponseStructure<>();
		structure.setMessage("All user data is fetched successfully");
		structure.setHttpstatus(HttpStatus.FOUND.value());
		structure.setData(list);
		
		return new ResponseEntity<ResponseStructure<List<User>>>(structure, HttpStatus.FOUND);
		
	}
	
	
	
	
	
	
    
	
}
