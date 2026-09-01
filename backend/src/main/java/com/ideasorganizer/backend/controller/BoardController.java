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

    @Operation(summary = "Get all the boards",
            description = "Retrieves all boards available in the application.")
    @ApiResponse(responseCode = "200", description = "Boards retrieved successfully", content = @Content)
    @GetMapping
    public List<BoardDto> list() {
        return boardService.list();
    }

    @Operation(summary = "Get a specific board by its ID",
            description = "Retrieves a board using its unique identifier.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Board retrieved successfully", content = @Content),
            @ApiResponse(responseCode = "404", description = "Board not found", content = @Content)
    })
    @GetMapping("/{id}")
    public BoardDto get(
            @Parameter(description = "ID of the board to retrieve", required = true)
            @PathVariable Long id) {
        return boardService.get(id);
    }

    @Operation(summary = "Add a new board or update an existing one",
            description = "Creates a board when no creation date is provided, or updates an existing board.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Board saved successfully", content = @Content)
    })
    @PutMapping("/save-or-update")
    public BoardDto saveOrUpdate(@RequestBody BoardDto boardDto) {
        return boardService.saveOrUpdate(boardDto);
    }

    @Operation(summary = "Add new boards or update existing ones",
            description = "Creates or updates several boards in a single request.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Boards saved successfully", content = @Content),
            @ApiResponse(responseCode = "400", description = "The provided list is empty", content = @Content)
    })
    @PutMapping("/save-or-update-list")
    public List<BoardDto> saveOrUpdate(@RequestBody List<BoardDto> boardDtos) {
        return boardService.saveOrUpdate(boardDtos);
    }

    @Operation(summary = "Delete a board",
            description = "Deletes the board represented by the provided DTO.")
    @ApiResponse(responseCode = "200", description = "Board deleted successfully", content = @Content)
    @DeleteMapping("/delete")
    public void delete(@RequestBody BoardDto boardDto) {
        boardService.delete(boardDto);
    }

    @Operation(summary = "Delete several boards",
            description = "Deletes all boards represented by the provided list.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Boards deleted successfully", content = @Content),
            @ApiResponse(responseCode = "400", description = "The provided list is empty", content = @Content)
    })
    @DeleteMapping("/delete-list")
    public void delete(@RequestBody List<BoardDto> boardDtos) {
        boardService.delete(boardDtos);
    }
}
