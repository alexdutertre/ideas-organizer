package com.ideasorganizer.backend.service;

import java.util.List;

import com.ideasorganizer.backend.dto.TicketDto;

public interface TicketService {

    List<TicketDto> listByBoardId(Long boardId);

    List<TicketDto> listByCreatorId(Long authorId);

    List<TicketDto> listByAssigneeId(Long assigneeId);

    TicketDto get(Long id);

    TicketDto saveOrUpdate(TicketDto ticketDto);

    List<TicketDto> saveOrUpdate(List<TicketDto> ticketDtos);

    void delete(TicketDto ticketDto);

    void delete(List<TicketDto> ticketDtos);
}
