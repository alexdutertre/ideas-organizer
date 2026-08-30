package com.ideasorganizer.backend.controller;

import com.ideasorganizer.backend.dto.CommentDto;
import com.ideasorganizer.backend.service.CommentService;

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

    
    @GetMapping("/list-by-ticket/{ticketId}")
    public List<CommentDto> listByTicketId(@PathVariable Long ticketId) {
        return commentService.listByTicketId(ticketId);
    }

    @GetMapping("/{id}")
    public CommentDto getById(@PathVariable Long id) {
        return commentService.get(id);
    }

    @PutMapping("/save-or-update")
    public CommentDto saveOrUpdate(@RequestBody CommentDto commentDto) {
        return commentService.saveOrUpdate(commentDto);
    }

    @PutMapping("/save-or-update-list")
    public List<CommentDto> saveOrUpdate(@RequestBody List<CommentDto> commentDtos) {
        return commentService.saveOrUpdate(commentDtos);
    }

    @DeleteMapping("delete")
    public void delete(@RequestBody CommentDto commentDto) {
        commentService.delete(commentDto);
    }

    @DeleteMapping("delete-list")
    public void delete(@RequestBody List<CommentDto> commentDtos) {
        commentService.delete(commentDtos);
    }
}
