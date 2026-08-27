package com.ideasorganizer.backend.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import com.ideasorganizer.backend.dto.BoardDto;
import com.ideasorganizer.backend.model.Board;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = { TicketMapper.class })
public interface BoardMapper {

    Board toEntity(BoardDto boardDto);

    List<Board> toEntities(List<BoardDto> boardDtos);

    BoardDto toDto(Board board);

    List<BoardDto> toDtos(List<Board> boards);
}
