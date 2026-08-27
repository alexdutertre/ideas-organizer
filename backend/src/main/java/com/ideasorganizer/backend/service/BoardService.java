package com.ideasorganizer.backend.service;

import java.util.List;

import com.ideasorganizer.backend.dto.BoardDto;

public interface BoardService {
    
    List<BoardDto> list();

    BoardDto get(Long id);

    BoardDto saveOrUpdate(BoardDto boardDto);

    List<BoardDto> saveOrUpdate(List<BoardDto> boardDtos);

    void delete(BoardDto boardDto);

    void delete(List<BoardDto> boardDtos);
}
