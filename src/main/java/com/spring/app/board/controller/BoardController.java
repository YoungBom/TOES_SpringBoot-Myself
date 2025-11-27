package com.spring.app.board.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.spring.app.board.BoardDTO;
import com.spring.app.board.service.BoardService;

@Controller // 이 클래스는 Controller라는 것을 스프링에 전달
@RequestMapping("/board") // 이 클래스 안의 모든 메소드는 /board로 시작하는 URL처리

public class BoardController {

	// 서비스 의존성 선언
	private final BoardService boardService;

	//
	public BoardController(BoardService boardService) {
		this.boardService = boardService;
	}
    
	
	// 1. 서비스에서 데이터를 가져온다
	@GetMapping("/list")
	public String list(Model model) {
		
	List<BoardDTO> list = boardService.getBoardList();
	
	
	// 2. JSP에서 사용할 이름 "list"로 모델을 담는다.
	model.addAttribute("list",list);
	
	// 3. /WEB-INF/views/board/list.jsp 로 이동
	// application.properties에
	// prefix=/WEB-INF/views/
	// suffix=.jsp
	// 가 설정되어 있으므로
	// "board/list -> /WEB-INF/views/board/list.jsp
	return "board/list";
	}
}

