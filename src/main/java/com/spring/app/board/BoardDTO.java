package com.spring.app.board;


import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString

public class BoardDTO {
	
	private String writer;		// 작성자
	private String title; 		// 글제목
	private String content; 	// 글내용
	private LocalDateTime date; // 작성일
	private long hit;			// 조회수
	private long num; 			// 글번호
	
	
	
}

