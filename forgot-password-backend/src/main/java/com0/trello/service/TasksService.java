package com0.trello.service;
import com0.trello.model.Tasks;
import com0.trello.repository.TasksRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TasksService {
    @Autowired
    TasksRepository tasksRepository;
    public String createTasks(Tasks tasks){
         int id;
         String name;
         String description;
         String date_created;
         String date_due;
         String assignee;
         String status;
         int project;
         String completion_date;
         int board_Workspace_id;
         int status_id;
         int user_id;
        tasksRepository.save(tasks);
        return "Data for the tasks has been successfully created!";


    }
}
