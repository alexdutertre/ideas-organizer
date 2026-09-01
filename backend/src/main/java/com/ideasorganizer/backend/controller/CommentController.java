package com.ideasorganizer.backend.controller;

import com.ideasorganizer.backend.dto.CommentDto;
import com.ideasorganizer.backend.service.CommentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@Tag(name = "Comments", description = "Manage all comments written under a ticket")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/comments")
public class CommentController {

    private final CommentService commentService;

    @Operation(summary = "Get comments for a ticket",
            description = "Retrieves all comments associated with the specified ticket.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Comments retrieved successfully", content = @Content),
            @ApiResponse(responseCode = "404", description = "Ticket not found", content = @Content)
    })
    @GetMapping("/list-by-ticket/{ticketId}")
    public List<CommentDto> listByTicketId(
            @Parameter(description = "ID of the ticket", required = true)
            @PathVariable Long ticketId) {
        return commentService.listByTicketId(ticketId);
    }

    @Operation(summary = "Get a comment by its ID",
            description = "Retrieves a specific comment using its unique identifier.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Comment retrieved successfully", content = @Content),
            @ApiResponse(responseCode = "404", description = "Comment not found", content = @Content)
    })
    @GetMapping("/{id}")
    public CommentDto getById(
            @Parameter(description = "ID of the comment", required = true)
            @PathVariable Long id) {
        return commentService.get(id);
    }

    @Operation(summary = "Add a new comment or update an existing one",
            description = "Creates or updates a comment from the provided DTO.")
    @ApiResponse(responseCode = "200", description = "Comment saved successfully", content = @Content)
    @PutMapping("/save-or-update")
    public CommentDto saveOrUpdate(@RequestBody CommentDto commentDto) {
        return commentService.saveOrUpdate(commentDto);
    }

    @Operation(summary = "Add new comments or update existing ones",
            description = "Creates or updates several comments in a single request.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Comments saved successfully", content = @Content),
            @ApiResponse(responseCode = "400", description = "The provided list is empty", content = @Content)
    })
    @PutMapping("/save-or-update-list")
    public List<CommentDto> saveOrUpdate(@RequestBody List<CommentDto> commentDtos) {
        return commentService.saveOrUpdate(commentDtos);
    }

    @Operation(summary = "Delete a comment",
            description = "Deletes the comment represented by the provided DTO.")
    @ApiResponse(responseCode = "200", description = "Comment deleted successfully", content = @Content)
    @DeleteMapping("/delete")
    public void delete(@RequestBody CommentDto commentDto) {
        commentService.delete(commentDto);
    }

    @Operation(summary = "Delete several comments",
            description = "Deletes all comments represented by the provided list.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Comments deleted successfully", content = @Content),
            @ApiResponse(responseCode = "400", description = "The provided list is empty", content = @Content)
    })
    @DeleteMapping("/delete-list")
    public void delete(@RequestBody List<CommentDto> commentDtos) {
        commentService.delete(commentDtos);
    }
}
