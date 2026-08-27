package com.ideasorganizer.backend.controller;

import com.ideasorganizer.backend.dto.BoardDto;
import com.ideasorganizer.backend.service.BoardService;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/boards")
public class BoardController {

    private final BoardService boardService;

    @GetMapping
    public List<BoardDto> list() {
        return boardService.list();
    }

    @GetMapping("/{id}")
    public BoardDto get(@PathVariable Long id) {
        return boardService.get(id);
    }

    @PutMapping("/save-or-update")
    public BoardDto saveOrUpdate(@RequestBody BoardDto boardDto) {
        return boardService.saveOrUpdate(boardDto);
    }

    @PutMapping("/save-or-update-list")
    public List<BoardDto> saveOrUpdate(@RequestBody List<BoardDto> boardDtos) {
        return boardService.saveOrUpdate(boardDtos);
    }

    @DeleteMapping("/delete")
    public void delete(@RequestBody BoardDto boardDto) {
        boardService.delete(boardDto);
    }

    @DeleteMapping("/delete-list")
    public void delete(@RequestBody List<BoardDto> boardDtos) {
        boardService.delete(boardDtos);
    }
}
