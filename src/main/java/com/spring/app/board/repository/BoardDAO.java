package com.spring.app.board.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;



import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.spring.app.board.BoardDTO;

@Repository
public class BoardDAO {

    
	private final JdbcTemplate jdbcTemplate;
	
	// 생성자 주입
	public BoardDAO(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate=jdbcTemplate;
		
	}
	
	
	// 게시판 목록 조회
	public List<BoardDTO> list(){
		 String sql = "SELECT num, writer, title, content, date, hit " + 
	             	  "FROM Board ORDER BY num DESC";

		
		return jdbcTemplate.query(sql, new org.springframework.jdbc.core.RowMapper<BoardDTO>() {
			@Override
			public BoardDTO mapRow(ResultSet rs, int rowNum) throws SQLException{
				BoardDTO dto = new BoardDTO();
				dto.setNum(rs.getLong("num"));
				dto.setWriter(rs.getString("writer"));
				dto.setTitle(rs.getString("title"));
				dto.setContent(rs.getString("content"));
				
				// date 컬럼은 NULL일 수도 있으니 방어코드를 쓴다
				if(rs.getTimestamp("date") !=null) {
					dto.setDate(rs.getTimestamp("date").toLocalDateTime());
				}
				
				dto.setHit(rs.getLong("hit"));
				return dto;
			}
				
				
			});
			
		
	}
}
