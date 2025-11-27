package com0.trello.controller;
import com0.trello.model.Workspace;
import com0.trello.service.WorkspaceServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/workspace")
public class WorkspaceController {
    @Autowired
    WorkspaceServiceImpl workspaceService;

    @PostMapping("/save")
    public String createWorkspace(@RequestBody Workspace workspace){
        return workspaceService.createWorkspace(workspace);
    }
}
