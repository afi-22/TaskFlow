package com0.trello.service;
import com0.trello.model.Workspace;
import com0.trello.repository.WorkspaceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WorkspaceService {

    @Autowired
    WorkspaceRepository workspaceRepository;
    public String createWorkspace(Workspace workspace){
        String name;
        String description;
        String date_created;
        String expected_length;
        workspaceRepository.save(workspace);
        return "Workspace data has been successfully created!";


    }
}
