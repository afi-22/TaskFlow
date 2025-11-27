package com0.trello.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Workspace {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String description;
    private String date_created;
    private String expected_length;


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

    public String getExpected_length() {
        return expected_length;
    }

    public void setExpected_length(String expected_length) {
        this.expected_length = expected_length;
    }

    //all argument constructor
    public Workspace(int id, String name, String description, String date_created, String expected_length) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.date_created = date_created;
        this.expected_length = expected_length;
    }

    //no argument constructor
    public Workspace() {
    }
}
