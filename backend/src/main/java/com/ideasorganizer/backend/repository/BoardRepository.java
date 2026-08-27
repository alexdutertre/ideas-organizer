package com.ideasorganizer.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ideasorganizer.backend.model.Board;

public interface BoardRepository extends JpaRepository<Board, Long> {
}
