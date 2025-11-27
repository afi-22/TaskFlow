package com0.trello.controller;

import com0.trello.model.Board;
import com0.trello.model.Tasks;
import com0.trello.service.TasksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tasks")
public class TasksController {
    @Autowired
    TasksService tasksService;

    @PostMapping("/save")
    public String createTasks(@RequestBody Tasks tasks){
        return tasksService.createTasks(tasks);
    }
}
