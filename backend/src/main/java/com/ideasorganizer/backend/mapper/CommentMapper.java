package com.ideasorganizer.backend.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import com.ideasorganizer.backend.dto.CommentDto;
import com.ideasorganizer.backend.model.Comment;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = { TicketMapper.class, UserMapper.class})
public interface CommentMapper {
    
    Comment toEntity(CommentDto commentDto);

    List<Comment> toEntities(List<CommentDto> commentDtos);

    CommentDto toDto(Comment comment);

    List<CommentDto> toDtos(List<Comment> comments);
}
