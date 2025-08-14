package com.boatyhcimguide.model;

import lombok.Data;

@Data
public class Task
{
    private String description;
    private boolean completed;
    private String type; // "quest", "skill", "item", "general"
    private String notes;
    
    public Task(String description)
    {
        this.description = description;
        this.completed = false;
        this.type = "general";
        this.notes = "";
    }
    
    public Task(String description, String type)
    {
        this.description = description;
        this.completed = false;
        this.type = type;
        this.notes = "";
    }
    
    public Task(String description, String type, String notes)
    {
        this.description = description;
        this.completed = false;
        this.type = type;
        this.notes = notes;
    }
    
    public void toggle()
    {
        this.completed = !this.completed;
    }
}
