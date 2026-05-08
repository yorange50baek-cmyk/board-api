package com.board.board_api.service;

import com.board.board_api.dto.BoardRequest;
import com.board.board_api.dto.BoardResponse;
import com.board.board_api.entitiy.BoardEntity;
import com.board.board_api.repository.BoardRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BoardService {

    private final BoardRepository boardRepository;

    public BoardService(BoardRepository boardRepository) {
        this.boardRepository = boardRepository;
    }

    @Transactional(readOnly = true)
    public List<BoardResponse> getBoards() {
        return boardRepository.findAll().stream()
                .map(BoardResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public BoardResponse getBoard(Long id) {
        BoardEntity board = findBoardOrThrow(id);
        return BoardResponse.from(board);
    }

    @Transactional
    public BoardResponse createBoard(BoardRequest request) {
        BoardEntity saved = boardRepository.save(request.toEntity());
        return BoardResponse.from(saved);
    }

    @Transactional
    public BoardResponse updateBoard(Long id, BoardRequest request) {
        BoardEntity board = findBoardOrThrow(id);
        board.update(request.title(), request.content(), request.author());
        return BoardResponse.from(board);
    }

    @Transactional
    public void deleteBoard(Long id) {
        boardRepository.deleteById(id);
    }

    private BoardEntity findBoardOrThrow(Long id) {
        return boardRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("게시글이 없습니다. id=" + id));
    }
}
