package com0.trello.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Tasks {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String description;
    private String date_created;
    private String date_due;
    private String assignee;
    private String status;
    private int project;
    private String completion_date;
    private int board_Workspace_id;
    private int status_id;
    private int user_id;

    //getters and setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDate_created() {
        return date_created;
    }

    public void setDate_created(String date_created) {
        this.date_created = date_created;
    }

    public String getDate_due() {
        return date_due;
    }

    public void setDate_due(String date_due) {
        this.date_due = date_due;
    }

    public String getAssignee() {
        return assignee;
    }

    public void setAssignee(String assignee) {
        this.assignee = assignee;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getProject() {
        return project;
    }

    public void setProject(int project) {
        this.project = project;
    }

    public String getCompletion_date() {
        return completion_date;
    }

    public void setCompletion_date(String completion_date) {
        this.completion_date = completion_date;
    }

    public int getBoard_Workspace_id() {
        return board_Workspace_id;
    }

    public void setBoard_Workspace_id(int board_Workspace_id) {
        this.board_Workspace_id = board_Workspace_id;
    }

    public int getStatus_id() {
        return status_id;
    }

    public void setStatus_id(int status_id) {
        this.status_id = status_id;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    //all argument constructor
    public Tasks(int id, String name, String description, String date_created, String date_due, String assignee, String status, int project, String completion_date, int board_Workspace_id, int status_id, int user_id) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.date_created = date_created;
        this.date_due = date_due;
        this.assignee = assignee;
        this.status = status;
        this.project = project;
        this.completion_date = completion_date;
        this.board_Workspace_id = board_Workspace_id;
        this.status_id = status_id;
        this.user_id = user_id;
    }

    //no argument constructor
    public Tasks() {
    }
}
