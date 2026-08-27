package com.ideasorganizer.backend.dto;

import java.time.LocalDateTime;
import com.ideasorganizer.backend.model.TicketStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TicketDto {
    private Long id;
    private String title;
    private String description;
    private TicketStatus status;
    private BoardDto board;
    private UserDto creator;
    private UserDto assignee;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
