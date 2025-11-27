package com0.trello.service;

import com0.trello.model.Workspace;

public interface WorkspaceService {
    String createWorkspace(Workspace workspace);

    String deleteWorkspace(Workspace workspace);

    Workspace addBoardToWorkspace(int workspaceId, int boardId) throws Exception;

    String deleteBoardToWorkspace(int workspaceId, int boardId);
}
