package com.ideasorganizer.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ideasorganizer.backend.model.Ticket;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    @Query("FROM Ticket ticket WHERE ticket.board.id = :boardId")
    List<Ticket> listByBoardId(@Param("boardId") Long boardId);

    @Query("FROM Ticket ticket WHERE ticket.creator.id = :creatorId")
    List<Ticket> listByCreatorId(@Param("creatorId") Long creatorId);

    @Query("FROM Ticket ticket WHERE ticket.assignee.id = :assigneeId")
    List<Ticket> listByAssigneeId(@Param("assigneeId") Long assigneeId);
}
