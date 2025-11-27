package com0.trello.model;


import jakarta.persistence.*;

@Entity
public class Board {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "boardId")
    private int id;
    @Column(name = "boardName")
    private String name;
    @Column(name = "boardDesc")
    private String description;
 //   @Column(name = "workspaceId")
  //  private int workspace_id;

    @ManyToOne
    @JoinColumn(name = "workspace_id", insertable = false, updatable = false)
    private Workspace workspace;
    private int workspace_id;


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



    //all argument constructor
    public Board(int id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    //no argument constructor
    public Board() {
    }

    public void setWorkspace(Workspace workspace) {
        this.workspace = workspace;
    }

    public void setWorkspace_id(int workspace_id) {
        this.workspace_id = workspace_id;
    }


}
