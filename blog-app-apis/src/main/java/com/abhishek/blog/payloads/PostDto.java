package com.abhishek.blog.payloads;

import java.time.LocalDate;

import java.util.HashSet;
import java.util.Set;

import org.springframework.stereotype.Component;


import lombok.Getter;
import lombok.Setter;

@Component
@Getter
@Setter
public class PostDto {

	
	
	private int postId;
	
	private String title;
	

	private String content;

	private LocalDate created_At;

    private LocalDate updated_At;
    
    
    private UserDto userDto;
    
    private Set<CommentDto> comments=new HashSet<>();

   

	public UserDto getUserDto() {
		return userDto;
	}

	public void setUserDto(UserDto userDto) {
		this.userDto = userDto;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public LocalDate getCreated_At() {
		return created_At;
	}

	public void setCreated_At(LocalDate created_At) {
		this.created_At = created_At;
	}

	public LocalDate getUpdated_At() {
		return updated_At;
	}

	public void setUpdated_At(LocalDate updated_At) {
		this.updated_At = updated_At;
	}
    
	
    
    

}
