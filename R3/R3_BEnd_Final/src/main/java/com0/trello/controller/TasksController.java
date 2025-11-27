package com0.trello.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com0.trello.dto.TaskRequestPayload;
import com0.trello.model.Tasks;
import com0.trello.service.TasksService;

@RestController
@CrossOrigin(origins = "*")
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
    
  //Below method for change the assignee, by passing taskId and date
    @PutMapping("/updateDate/{taskId}/{date}")
    public Tasks UpdateDate(@PathVariable("taskId") int taskId, @PathVariable("date") LocalDate date ){
        return tasksService.taskUpdateDate(taskId, date);
    }
}
