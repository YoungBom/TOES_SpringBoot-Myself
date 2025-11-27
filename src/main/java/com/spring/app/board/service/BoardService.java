package com.spring.app.board.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.spring.app.board.BoardDTO;
import com.spring.app.board.repository.BoardDAO;

@Service
public class BoardService {

    private final BoardDAO boardDAO;

    // 생성자 주입
    public BoardService(BoardDAO boardDAO) {
        this.boardDAO = boardDAO;
    }

    // 게시판 목록 조회
    public List<BoardDTO> getBoardList() {
        return boardDAO.list();   // DAO에서 목록 가져오기
    }
}
