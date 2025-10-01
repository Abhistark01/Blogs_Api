package com.abhishek.blog.payloads;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.Setter;



@Component
@Getter
@Setter
public class CommentDto {

	
	private int commentId;
	
    private String content;
	
	private LocalDate created_At;
	

}
