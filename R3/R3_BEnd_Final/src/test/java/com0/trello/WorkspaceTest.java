package com0.trello;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com0.trello.model.Board;
import com0.trello.model.Workspace;
import com0.trello.repository.BoardRepository;
import com0.trello.repository.WorkspaceRepository;
import com0.trello.service.BoardServiceImpl;
import com0.trello.service.WorkspaceServiceImpl;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

public class WorkspaceTest {
    @Mock
    private WorkspaceRepository workspaceRepository;

    @Mock
    private BoardRepository boardRepository;

    @InjectMocks
    private WorkspaceServiceImpl workspaceService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testCreateWorkspace() {
        Workspace workspace = new Workspace();
        workspace.setName("Test Workspace");
        workspace.setDescription("Test description");
        workspace.setDate_created("2023-07-26");
        workspace.setExpected_length("3 months");

        String result = workspaceService.createWorkspace(workspace);

        assertEquals("Workspace data has been successfully created!", result);
    }

    @Test
    public void testDeleteWorkspace_ExistingWorkspace() {
        int workspaceId = 1;
        Workspace workspace = new Workspace();
        workspace.setId(workspaceId);
        workspace.setName("Test Workspace");

        when(workspaceRepository.findById(workspaceId)).thenReturn(Optional.of(workspace));

        String result = workspaceService.deleteWorkspace(workspace);

        assertEquals("Workspace delete successfully.", result);
        verify(workspaceRepository, times(1)).delete(workspace);
    }

    @Test
    public void testDeleteWorkspace_NullWorkspace() {
        String result = workspaceService.deleteWorkspace(null);

        assertEquals("Workspace is null, cannot delete.", result);
        verify(workspaceRepository, never()).delete(any());
    }

    @Test
    public void testDeleteWorkspace_NonExistingWorkspace() {
        int workspaceId = 1;

        when(workspaceRepository.findById(workspaceId)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> {
            workspaceService.deleteWorkspace(new Workspace());
        });

        verify(workspaceRepository, never()).delete(any());
    }

    @Test
    public void testAddBoardToWorkspace() {
        int workspaceId = 1;
        int boardId = 2;

        Workspace workspace = new Workspace();
        workspace.setId(workspaceId);

        Board board = new Board();
        board.setId(boardId);

        when(workspaceRepository.getReferenceById(workspaceId)).thenReturn(workspace);
        when(boardRepository.findBoardById(boardId)).thenReturn(board);

        when(workspaceRepository.save(workspace)).thenReturn(workspace);

        Workspace result = workspaceService.addBoardToWorkspace(workspaceId, boardId);

        verify(workspaceRepository).getReferenceById(workspaceId);
        verify(boardRepository).findBoardById(boardId);
        verify(workspaceRepository).save(workspace);

        assertEquals(workspace, result);
        assertTrue(workspace.getBoards().contains(board));
    }

    @Test
    public void testDeleteBoardToWorkspace_BoardNotAssociated() {
        int workspaceId = 1;
        int boardId = 10;

        Workspace workspace = new Workspace();
        workspace.setId(workspaceId);

        Board board = new Board();
        board.setId(boardId);

        when(workspaceRepository.findById(workspaceId)).thenReturn(Optional.of(workspace));
        when(boardRepository.findById(boardId)).thenReturn(Optional.of(board));

        String result = workspaceService.deleteBoardToWorkspace(workspaceId, boardId);

        assertEquals("The board is not associated with the workspace.", result);
        verify(workspaceRepository, never()).save(any());
    }

    @Test
    public void testDeleteBoardToWorkspace_BoardAssociated() {
        int workspaceId = 1;
        int boardId = 10;

        Workspace workspace = new Workspace();
        workspace.setId(workspaceId);

        Board board = new Board();
        board.setId(boardId);
        workspace.addBoard(board);

        when(workspaceRepository.findById(workspaceId)).thenReturn(Optional.of(workspace));
        when(boardRepository.findById(boardId)).thenReturn(Optional.of(board));

        String result = workspaceService.deleteBoardToWorkspace(workspaceId, boardId);

        assertEquals("The board has been successfully removed from the workspace.", result);
        assertFalse(workspace.getBoards().contains(board));
        verify(workspaceRepository, times(1)).save(workspace);
    }

}
