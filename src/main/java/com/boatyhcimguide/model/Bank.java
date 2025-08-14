package com.boatyhcimguide.model;

import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Data
public class Bank
{
    private String name;
    private String description;
    private List<Task> tasks;
    private boolean expanded;
    
    public Bank(String name)
    {
        this.name = name;
        this.description = "";
        this.tasks = new ArrayList<>();
        this.expanded = false;
    }
    
    public Bank(String name, String description)
    {
        this.name = name;
        this.description = description;
        this.tasks = new ArrayList<>();
        this.expanded = false;
    }
    
    public void addTask(Task task)
    {
        this.tasks.add(task);
    }
    
    public void addTask(String description)
    {
        this.tasks.add(new Task(description));
    }
    
    public void addTask(String description, String type)
    {
        this.tasks.add(new Task(description, type));
    }
    
    public int getCompletedTaskCount()
    {
        return (int) tasks.stream().mapToInt(task -> task.isCompleted() ? 1 : 0).sum();
    }
    
    public int getTotalTaskCount()
    {
        return tasks.size();
    }
    
    public double getCompletionPercentage()
    {
        if (tasks.isEmpty()) return 0.0;
        return (double) getCompletedTaskCount() / getTotalTaskCount() * 100.0;
    }
    
    public boolean isCompleted()
    {
        return !tasks.isEmpty() && tasks.stream().allMatch(Task::isCompleted);
    }
    
    public void toggleExpanded()
    {
        this.expanded = !this.expanded;
    }
}
