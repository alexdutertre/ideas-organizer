package com.ideasorganizer.backend.service;

import java.time.LocalDateTime;
import java.util.List;

import org.apache.commons.collections4.CollectionUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ideasorganizer.backend.dto.CommentDto;
import com.ideasorganizer.backend.mapper.CommentMapper;
import com.ideasorganizer.backend.model.Comment;
import com.ideasorganizer.backend.repository.CommentRepository;
import com.ideasorganizer.backend.repository.TicketRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;

    private final TicketRepository ticketRepository;

    private final CommentMapper commentMapper;

    @Override
    public List<CommentDto> listByTicketId(final Long ticketId) {
        if (ticketId == null || !ticketRepository.existsById(ticketId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No ticket was found with the ID = " + ticketId);
        }
        return commentMapper.toDtos(commentRepository.listByTicketId(ticketId));
    }

    @Override
    public CommentDto get(final Long id) {
        return commentMapper.toDto(commentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No comment was found with the ID = " + id)));
    }

    @Override
    public CommentDto saveOrUpdate(final CommentDto commentDto) {
        Comment comment = commentMapper.toEntity(commentDto);
        if (comment.getCreatedAt() == null) {
            LocalDateTime now = LocalDateTime.now();
            comment.setCreatedAt(now);
            comment.setUpdatedAt(now);
        } else {
            comment.setUpdatedAt(LocalDateTime.now());
        }
        return commentMapper.toDto(commentRepository.save(comment));
    }

    @Override
    public List<CommentDto> saveOrUpdate(List<CommentDto> commentDtos) {
        if (CollectionUtils.isEmpty(commentDtos)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No comments were passed");
        }
        List<Comment> comments = commentMapper.toEntities(commentDtos);
        LocalDateTime now = LocalDateTime.now();
        for (Comment comment : comments) {
            if (comment.getCreatedAt() == null) {
                comment.setCreatedAt(now);
                comment.setUpdatedAt(now);
            } else {
                comment.setUpdatedAt(LocalDateTime.now());
            }
        }
        return commentMapper.toDtos(commentRepository.saveAll(comments));
    }

    @Override
    public void delete(final CommentDto commentDto) {
        commentRepository.delete(commentMapper.toEntity(commentDto));
    }

    @Override
    public void delete(List<CommentDto> commentDtos) {
        if (CollectionUtils.isEmpty(commentDtos)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No comments were passed");
        }
        commentRepository.deleteAll(commentMapper.toEntities(commentDtos));
    }
}
