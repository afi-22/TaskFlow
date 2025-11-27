package com0.trello.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int user_id;
    private int project_id;
    private String title;
    private int userid;
    private int Workspace_id;

    //getters and setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public int getProject_id() {
        return project_id;
    }

    public void setProject_id(int project_id) {
        this.project_id = project_id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getUserid() {
        return userid;
    }

    public void setUserid(int userid) {
        this.userid = userid;
    }

    public int getWorkspace_id() {
        return Workspace_id;
    }

    public void setWorkspace_id(int workspace_id) {
        Workspace_id = workspace_id;
    }

    //all argument constructor
    public Member(int id, int user_id, int project_id, String title, int userid, int workspace_id) {
        this.id = id;
        this.user_id = user_id;
        this.project_id = project_id;
        this.title = title;
        this.userid = userid;
        Workspace_id = workspace_id;
    }

    //no argument constructor
    public Member() {
    }
}
