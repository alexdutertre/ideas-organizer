package com.ideasorganizer.backend.service;

import java.time.LocalDateTime;
import java.util.List;

import org.apache.commons.collections4.CollectionUtils;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ideasorganizer.backend.dto.BoardDto;
import com.ideasorganizer.backend.mapper.BoardMapper;
import com.ideasorganizer.backend.model.Board;
import com.ideasorganizer.backend.repository.BoardRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BoardServiceImpl implements BoardService {

    private final BoardRepository boardRepository;

    private final BoardMapper boardMapper;

    @Override
    public List<BoardDto> list() {
        return boardMapper.toDtos(boardRepository.findAll());
    }

    @Override
    public BoardDto get(final Long id) {
        return boardMapper.toDto(boardRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "No board was found with the ID = " + id)));
    }

    @Override
    public BoardDto saveOrUpdate(final BoardDto boardDto) {
        Board board = boardMapper.toEntity(boardDto);
        if (board.getCreatedAt() == null) {
            LocalDateTime now = LocalDateTime.now();
            board.setCreatedAt(now);
            board.setUpdatedAt(now);
        } else {
            board.setUpdatedAt(LocalDateTime.now());
        }
        return boardMapper.toDto(boardRepository.save(board));
    }

    @Override
    public List<BoardDto> saveOrUpdate(final List<BoardDto> boardDtos) {
        if (CollectionUtils.isEmpty(boardDtos)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No boards were passed");
        }
        List<Board> boards = boardMapper.toEntities(boardDtos);
        LocalDateTime now = LocalDateTime.now();
        for (Board board : boards) {
            if (board.getCreatedAt() == null) {
                board.setCreatedAt(now);
                board.setUpdatedAt(now);
            } else {
                board.setUpdatedAt(LocalDateTime.now());
            }
        }
        return boardMapper.toDtos(boardRepository.saveAll(boards));
    }

    @Override
    public void delete(final BoardDto boardDto) {
        boardRepository.delete(boardMapper.toEntity(boardDto));
    }

    @Override
    public void delete(List<BoardDto> boardDtos) {
        if (CollectionUtils.isEmpty(boardDtos)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "No boards were passed");
        }
        boardRepository.deleteAll(boardMapper.toEntities(boardDtos));
    }
}
