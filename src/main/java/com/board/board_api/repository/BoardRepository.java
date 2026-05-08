package com.board.board_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.board.board_api.entitiy.BoardEntity;

public interface BoardRepository extends JpaRepository<BoardEntity, Long> {
}