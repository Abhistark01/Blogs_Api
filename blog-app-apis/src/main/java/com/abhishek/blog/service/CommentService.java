package com.abhishek.blog.service;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.abhishek.blog.Dao.CommentDao;
import com.abhishek.blog.Dao.PostDao;
import com.abhishek.blog.Dao.UserDao;
import com.abhishek.blog.entities.Comments;
import com.abhishek.blog.entities.Post;
import com.abhishek.blog.entities.User;
import com.abhishek.blog.exceptions.CommentNotFoundException;
import com.abhishek.blog.exceptions.PostNotFoundException;
import com.abhishek.blog.exceptions.UserNotFoundException;
import com.abhishek.blog.payloads.CommentDto;
import com.abhishek.blog.utils.ResponseStructure;

@Service
public class CommentService {

    @Autowired
	private ModelMapper mapper;

	
	@Autowired
	private CommentDao dao;
	
	@Autowired
	private UserDao userdao;
	
	@Autowired
	private PostDao postDao;

  

	public ResponseEntity<ResponseStructure<CommentDto>> createComment(Comments comments, int userId, int postId) {
		User dbUser=userdao.finduserbyid(userId);
		if(dbUser!=null) {
			 Post dbpost=postDao.findById(postId);
			 if(dbpost!=null) {
				 comments.setUser(dbUser);
				 comments.setPost(dbpost);
				 Comments dbComments=dao.createComments(comments);
				 CommentDto dto=this.mapper.map(dbComments, CommentDto.class);
				 ResponseStructure<CommentDto> structure=new ResponseStructure<CommentDto>();
				 structure.setMessage("Comment created successfully");
				 structure.setHttpstatus(HttpStatus.CREATED.value());
				 structure.setData(dto);
				 return new ResponseEntity<ResponseStructure<CommentDto>>(structure,HttpStatus.CREATED);
			 }
			 else {
				throw new PostNotFoundException("Post is not found");
			}
			 
		}else {
			throw new UserNotFoundException("User is not found");
		}
		
		
	}



	public ResponseEntity<ResponseStructure<CommentDto>> deleteComment(int commentid) {
		Comments dbcomments=dao.deleteComments(commentid);
		if(dbcomments!=null) {
			CommentDto dto=this.mapper.map(dbcomments, CommentDto.class);
			
			 ResponseStructure<CommentDto> structure=new ResponseStructure<CommentDto>();
			 structure.setMessage("Comment deleted successfully");
			 structure.setHttpstatus(HttpStatus.FORBIDDEN.value());
			 structure.setData(dto);
			 return new ResponseEntity<ResponseStructure<CommentDto>>(structure,HttpStatus.FORBIDDEN);
			
		}
		else {
			throw new CommentNotFoundException("Sorry failed to delete the comment");
		}
		
	}
}
