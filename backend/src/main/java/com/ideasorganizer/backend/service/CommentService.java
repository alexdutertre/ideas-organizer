package com.ideasorganizer.backend.service;

import java.util.List;

import com.ideasorganizer.backend.dto.CommentDto;

public interface CommentService {

    List<CommentDto> listByTicketId(Long ticketId);

    CommentDto get(Long id);

    CommentDto saveOrUpdate(CommentDto commentDto);

    List<CommentDto> saveOrUpdate(List<CommentDto> commentDtos);

    void delete(CommentDto commentDto);

    void delete(List<CommentDto> commentDtos);
}
