package com0.trello.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com0.trello.dto.TaskRequestPayload;
import com0.trello.model.Tasks;
import com0.trello.service.TasksService;

@RestController
@RequestMapping("/tasks")
public class TasksController {
    @Autowired
    TasksService tasksService;

    @PostMapping("/save")
    public Tasks createTasks(@RequestBody TaskRequestPayload requestBody){
        return tasksService.createTasks(requestBody);
    }
    //Below method for change the status, by passing taskId and status
    @PutMapping("/status/{taskId}/{status}")
    public Tasks changeTaskStatus(@PathVariable("taskId") int taskId, @PathVariable("status") String status ){
        return tasksService.changeTaskStatus(taskId, status);
    }
    
    
    //Below method for change the assignee, by passing taskId and assigneeId(userId)
    @PutMapping("/assignTo/{taskId}/{assigneeId}")
    public Tasks taskAssignTo(@PathVariable("taskId") int taskId, @PathVariable("assigneeId") int assigneeId ){
        return tasksService.taskAssignTo(taskId, assigneeId);
    }
}
