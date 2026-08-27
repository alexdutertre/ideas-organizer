package com.ideasorganizer.backend.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import com.ideasorganizer.backend.dto.TicketDto;
import com.ideasorganizer.backend.model.Ticket;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = { UserMapper.class })
public interface TicketMapper {

    Ticket toEntity(TicketDto ticketDto);

    List<Ticket> toEntities(List<TicketDto> ticketDtos);

    TicketDto toDto(Ticket ticket);

    List<TicketDto> toDtos(List<Ticket> ticketDtos);
}
