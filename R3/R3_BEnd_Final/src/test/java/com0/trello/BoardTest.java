package com0.trello;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com0.trello.model.Board;
import com0.trello.repository.BoardRepository;
import com0.trello.service.BoardServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class BoardTest {

    @Mock
    private BoardRepository boardRepository;

    @InjectMocks
    private BoardServiceImpl boardService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testCreateBoard_Success() {
        Board board = new Board();
        board.setName("Test Board");
        board.setDescription("This is a test board");
        board.setWorkspace_id(1);

        String result = boardService.createBoard(board);

        verify(boardRepository, times(1)).save(board);
        assertEquals("Data for the Board has been successfully created!", result);
    }

    @Test
    public void testCreateBoard_NullBoard() {
        Board board = null;

        String result = boardService.createBoard(board);

        verify(boardRepository, never()).save(any());
        assertEquals("Board data cannot be null", result);
    }

    @Test
    public void testDeleteBoard_Success() {
        int boardId = 1;

        // When
        String result = boardService.deleteBoard(boardId);

        // Then
        verify(boardRepository, times(1)).deleteById(boardId);
        assertEquals("Board Delete successfully", result);
    }

    @Test
    public void testDeleteBoard_InvalidId() {
        int boardId = -1;

        String result = boardService.deleteBoard(boardId);

        verify(boardRepository, never()).deleteById(boardId);
        assertEquals("Invalid board ID", result);
    }


}
