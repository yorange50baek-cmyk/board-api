package com.board.board_api.dto;

import com.board.board_api.entitiy.BoardEntity;

public record BoardRequest(String title, String content, String author) {

    public BoardEntity toEntity() {
        return new BoardEntity(title, content, author);
    }
}
