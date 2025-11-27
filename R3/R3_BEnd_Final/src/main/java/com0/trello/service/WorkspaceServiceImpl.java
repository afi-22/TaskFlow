package com0.trello.service;
import com0.trello.model.Board;
import com0.trello.model.Workspace;
import com0.trello.repository.BoardRepository;
import com0.trello.repository.WorkspaceRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class WorkspaceServiceImpl implements WorkspaceService{

    @Autowired
    WorkspaceRepository workspaceRepository;
    @Autowired
    BoardRepository boardRepository;

    @Override
    public String createWorkspace(Workspace workspace){

        String name;
        String description;
        String date_created;
        String expected_length;
        workspaceRepository.save(workspace);
        return "Workspace data has been successfully created!";

    }

    @Override
    public String deleteWorkspace(Workspace workspace) {
        if (workspace == null) {
            return "Workspace is null, cannot delete.";
        }
        int workspaceId = workspace.getId();

        Optional<Workspace> workspaceOptional = workspaceRepository.findById(workspaceId);

        Workspace existingWorkspace = workspaceOptional.orElseThrow(() -> new EntityNotFoundException("Workspace with ID " + workspaceId + " not found"));
        workspaceRepository.delete(existingWorkspace);

        for (Board board : existingWorkspace.getBoards()) {
            boardRepository.delete(board);
        }

        return "Workspace delete successfully.";
    }


    @Override
    public Workspace addBoardToWorkspace(int workspaceId, int boardId) {
        Workspace workspace = workspaceRepository.getReferenceById(workspaceId);
        Board board = boardRepository.findBoardById(boardId);
        workspace.addBoard(board);
        return workspaceRepository.save(workspace);
    }

    @Override
    public String deleteBoardToWorkspace(int workspaceId, int boardId) {

        Optional<Workspace> workspaceOptional = workspaceRepository.findById(workspaceId);
        Workspace workspace = workspaceOptional.orElseThrow(() -> new EntityNotFoundException("Workspace with ID " + workspaceId + " not found"));


        Optional<Board> boardOptional = boardRepository.findById(boardId);
        Board board = boardOptional.orElseThrow(() -> new EntityNotFoundException("Board with ID " + boardId + " not found"));


        if (!workspace.getBoards().contains(board)) {
            return "The board is not associated with the workspace.";
        }

        workspace.removeBoard(board);
        workspaceRepository.save(workspace);
        return "The board has been successfully removed from the workspace.";

    }


}
