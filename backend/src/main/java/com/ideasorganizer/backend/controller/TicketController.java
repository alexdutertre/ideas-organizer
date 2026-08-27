package com.ideasorganizer.backend.controller;

import com.ideasorganizer.backend.dto.TicketDto;
import com.ideasorganizer.backend.service.TicketService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;

    @GetMapping("/list-by-board/{boardId}")
    public List<TicketDto> listByBoardId(@PathVariable Long boardId) {
        return ticketService.listByBoardId(boardId);
    }

    @GetMapping("/list-by-creator/{creatorId}")
    public List<TicketDto> listByCreatorId(@PathVariable Long creatorId) {
        return ticketService.listByCreatorId(creatorId);
    }

    @GetMapping("/list-by-assignee/{assigneeId}")
    public List<TicketDto> listByAssigneeId(@PathVariable Long assigneeId) {
        return ticketService.listByAssigneeId(assigneeId);
    }

    @GetMapping("/{id}")
    public TicketDto get(@PathVariable Long id) {
        return ticketService.get(id);
    }

    @PutMapping("/save-or-update")
    public TicketDto saveOrUpdate(@RequestBody TicketDto ticketDto) {
        return ticketService.saveOrUpdate(ticketDto);
    }

    @PutMapping("/save-or-update-list")
    public List<TicketDto> saveOrUpdate(@RequestBody List<TicketDto> ticketDtos) {
        return ticketService.saveOrUpdate(ticketDtos);
    }

    @DeleteMapping("delete")
    public void delete(@RequestBody TicketDto ticketDto) {
        ticketService.delete(ticketDto);
    }

    @DeleteMapping("delete-list")
    public void delete(@RequestBody List<TicketDto> ticketDtos) {
        ticketService.delete(ticketDtos);
    }
}
