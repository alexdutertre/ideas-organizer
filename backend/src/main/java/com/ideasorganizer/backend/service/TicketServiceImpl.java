package com.ideasorganizer.backend.service;

import com.ideasorganizer.backend.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.List;

import org.apache.commons.collections4.CollectionUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ideasorganizer.backend.dto.TicketDto;
import com.ideasorganizer.backend.mapper.TicketMapper;
import com.ideasorganizer.backend.model.Ticket;
import com.ideasorganizer.backend.repository.BoardRepository;
import com.ideasorganizer.backend.repository.TicketRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;

    private final BoardRepository boardRepository;

    private final UserRepository userRepository;

    private final TicketMapper ticketMapper;

    @Override
    public List<TicketDto> listByBoardId(final Long boardId) {
        if (boardId == null || !boardRepository.existsById(boardId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No board was found with the ID = " + boardId);
        }
        return ticketMapper.toDtos(ticketRepository.listByBoardId(boardId));
    }

    @Override
    public List<TicketDto> listByCreatorId(final Long creatorId) {
        if (creatorId == null || !userRepository.existsById(creatorId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No user was found with the ID = " + creatorId);
        }
        return ticketMapper.toDtos(ticketRepository.listByCreatorId(creatorId));
    }

    @Override
    public List<TicketDto> listByAssigneeId(final Long assigneeId) {
        if (assigneeId == null || !userRepository.existsById(assigneeId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No user was found with the ID = " + assigneeId);
        }
        return ticketMapper.toDtos(ticketRepository.listByAssigneeId(assigneeId));
    }

    @Override
    public TicketDto get(final Long id) {
        return ticketMapper.toDto(ticketRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "No ticket was found with the ID = " + id)));
    }

    @Override
    public TicketDto saveOrUpdate(final TicketDto ticketDto) {
        Ticket ticket = ticketMapper.toEntity(ticketDto);
        if (ticket.getCreatedAt() == null) {
            LocalDateTime now = LocalDateTime.now();
            ticket.setCreatedAt(now);
            ticket.setUpdatedAt(now);
        } else {
            ticket.setUpdatedAt(LocalDateTime.now());
        }
        return ticketMapper.toDto(ticketRepository.save(ticket));
    }

    @Override
    public List<TicketDto> saveOrUpdate(final List<TicketDto> ticketDtos) {
        if (CollectionUtils.isEmpty(ticketDtos)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No tickets were passed");
        }
        List<Ticket> tickets = ticketMapper.toEntities(ticketDtos);
        LocalDateTime now = LocalDateTime.now();
        for (Ticket ticket : tickets) {
            if (ticket.getCreatedAt() == null) {
                ticket.setCreatedAt(now);
                ticket.setUpdatedAt(now);
            } else {
                ticket.setUpdatedAt(LocalDateTime.now());
            }
        }
        return ticketMapper.toDtos(ticketRepository.saveAll(tickets));
    }

    @Override
    public void delete(final TicketDto ticketDto) {
        ticketRepository.delete(ticketMapper.toEntity(ticketDto));
    }

    @Override
    public void delete(final List<TicketDto> ticketDtos) {
        if (CollectionUtils.isEmpty(ticketDtos)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No ticket was passed");
        }
        ticketRepository.deleteAll(ticketMapper.toEntities(ticketDtos));
    }
}
