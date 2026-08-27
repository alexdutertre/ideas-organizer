package com.ideasorganizer.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ideasorganizer.backend.model.Comment;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    @Query("FROM Comment comment WHERE comment.ticket.id = :ticketId")
    List<Comment> listByTicketId(@Param("ticketId") Long ticketId);
}
