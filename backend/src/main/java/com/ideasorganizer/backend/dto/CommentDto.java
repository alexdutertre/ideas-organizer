package com.ideasorganizer.backend.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CommentDto {
    private Long id;
    private String content;
    private TicketDto ticket;
    private UserDto author;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
