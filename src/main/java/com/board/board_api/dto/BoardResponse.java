package com.board.board_api.dto;

import com.board.board_api.entitiy.BoardEntity;

public record BoardResponse(Long id, String title, String content, String author) {

    public static BoardResponse from(BoardEntity board) {
        return new BoardResponse(
                board.getId(),
                board.getTitle(),
                board.getContent(),
                board.getAuthor()
        );
    }
}
