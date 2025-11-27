package com0.trello.model;


import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Workspace {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "workspaceId")
    private int id;
    @Column(name = "workspaceName")
    private String name;
    @Column(name = "workspaceDesc")
    private String description;
    @Column(name = "workspaceDate")
    private String date_created;
    private String expected_length;
    @OneToMany(mappedBy = "workspace", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Board> boards = new ArrayList<>();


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
        this.boards = new ArrayList<>();
    }

    //no argument constructor
    public Workspace() {
    }

    public List<Board> getBoards() {return boards;}
    public void addBoard(Board board) {boards.add(board);}


    public void removeBoard(Board board) { boards.remove(board);}
}
