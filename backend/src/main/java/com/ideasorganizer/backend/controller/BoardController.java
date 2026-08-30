package com.ideasorganizer.backend.controller;

import com.ideasorganizer.backend.dto.BoardDto;
import com.ideasorganizer.backend.service.BoardService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Boards", description = "Manage all the boards in the application")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/boards")
public class BoardController {

    private final BoardService boardService;

    @Operation(summary = "Get all the boards")
    @GetMapping
    public List<BoardDto> list() {
        return boardService.list();
    }

    @Operation(summary = "Get a specific board by its id")
    @ApiResponse(responseCode = "404", description = "Board not found", content = @Content)
    @GetMapping("/{id}")
    public BoardDto get(@Parameter(description = "id of the board to get") @PathVariable Long id) {
        return boardService.get(id);
    }

    @Operation(summary = "Add a new board or update it")
    @PutMapping("/save-or-update")
    public BoardDto saveOrUpdate(@RequestBody BoardDto boardDto) {
        return boardService.saveOrUpdate(boardDto);
    }

    @Operation(summary = "Add new boards or update them")
    @ApiResponse(responseCode = "400", description = "Empty list", content = @Content)
    @PutMapping("/save-or-update-list")
    public List<BoardDto> saveOrUpdate(@RequestBody List<BoardDto> boardDtos) {
        return boardService.saveOrUpdate(boardDtos);
    }

    @Operation(summary = "Delete a board")
    @DeleteMapping("/delete")
    public void delete(@RequestBody BoardDto boardDto) {
        boardService.delete(boardDto);
    }

    @Operation(summary = "Delete several boards")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Deletion successful", content = @Content),
            @ApiResponse(responseCode = "400", description = "Empty list", content = @Content)
    })
    @DeleteMapping("/delete-list")
    public void delete(@RequestBody List<BoardDto> boardDtos) {
        boardService.delete(boardDtos);
    }
}
