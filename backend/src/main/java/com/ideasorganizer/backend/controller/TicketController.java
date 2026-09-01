package com.ideasorganizer.backend.controller;

import com.ideasorganizer.backend.dto.TicketDto;
import com.ideasorganizer.backend.service.TicketService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@Tag(name = "Tickets", description = "Manage tickets and their assignments")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;

    @Operation(summary = "Get tickets by board",
            description = "Retrieves all tickets belonging to the specified board.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tickets retrieved successfully", content = @Content),
            @ApiResponse(responseCode = "404", description = "Board not found", content = @Content)
    })
    @GetMapping("/list-by-board/{boardId}")
    public List<TicketDto> listByBoardId(
            @Parameter(description = "ID of the board", required = true)
            @PathVariable Long boardId) {
        return ticketService.listByBoardId(boardId);
    }

    @Operation(summary = "Get tickets created by a user",
            description = "Retrieves all tickets whose creator matches the specified user.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tickets retrieved successfully", content = @Content),
            @ApiResponse(responseCode = "404", description = "User not found", content = @Content)
    })
    @GetMapping("/list-by-creator/{creatorId}")
    public List<TicketDto> listByCreatorId(
            @Parameter(description = "ID of the ticket creator", required = true)
            @PathVariable Long creatorId) {
        return ticketService.listByCreatorId(creatorId);
    }

    @Operation(summary = "Get tickets assigned to a user",
            description = "Retrieves all tickets assigned to the specified user.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tickets retrieved successfully", content = @Content),
            @ApiResponse(responseCode = "404", description = "User not found", content = @Content)
    })
    @GetMapping("/list-by-assignee/{assigneeId}")
    public List<TicketDto> listByAssigneeId(
            @Parameter(description = "ID of the assignee", required = true)
            @PathVariable Long assigneeId) {
        return ticketService.listByAssigneeId(assigneeId);
    }

    @Operation(summary = "Get a ticket by its ID",
            description = "Retrieves a specific ticket using its unique identifier.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ticket retrieved successfully", content = @Content),
            @ApiResponse(responseCode = "404", description = "Ticket not found", content = @Content)
    })
    @GetMapping("/{id}")
    public TicketDto get(
            @Parameter(description = "ID of the ticket", required = true)
            @PathVariable Long id) {
        return ticketService.get(id);
    }

    @Operation(summary = "Add a new ticket or update an existing one",
            description = "Creates or updates a ticket from the provided DTO.")
    @ApiResponse(responseCode = "200", description = "Ticket saved successfully", content = @Content)
    @PutMapping("/save-or-update")
    public TicketDto saveOrUpdate(@RequestBody TicketDto ticketDto) {
        return ticketService.saveOrUpdate(ticketDto);
    }

    @Operation(summary = "Add new tickets or update existing ones",
            description = "Creates or updates several tickets in a single request.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tickets saved successfully", content = @Content),
            @ApiResponse(responseCode = "400", description = "The provided list is empty", content = @Content)
    })
    @PutMapping("/save-or-update-list")
    public List<TicketDto> saveOrUpdate(@RequestBody List<TicketDto> ticketDtos) {
        return ticketService.saveOrUpdate(ticketDtos);
    }

    @Operation(summary = "Delete a ticket",
            description = "Deletes the ticket represented by the provided DTO.")
    @ApiResponse(responseCode = "200", description = "Ticket deleted successfully", content = @Content)
    @DeleteMapping("/delete")
    public void delete(@RequestBody TicketDto ticketDto) {
        ticketService.delete(ticketDto);
    }

    @Operation(summary = "Delete several tickets",
            description = "Deletes all tickets represented by the provided list.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tickets deleted successfully", content = @Content),
            @ApiResponse(responseCode = "400", description = "The provided list is empty", content = @Content)
    })
    @DeleteMapping("/delete-list")
    public void delete(@RequestBody List<TicketDto> ticketDtos) {
        ticketService.delete(ticketDtos);
    }
}
