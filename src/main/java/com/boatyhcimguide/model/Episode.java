package com.boatyhcimguide.model;

import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Data
public class Episode
{
    private String name;
    private String description;
    private List<Bank> banks;
    private boolean expanded;
    
    public Episode(String name)
    {
        this.name = name;
        this.description = "";
        this.banks = new ArrayList<>();
        this.expanded = false;
    }
    
    public Episode(String name, String description)
    {
        this.name = name;
        this.description = description;
        this.banks = new ArrayList<>();
        this.expanded = false;
    }
    
    public void addBank(Bank bank)
    {
        this.banks.add(bank);
    }
    
    public void addBank(String name)
    {
        this.banks.add(new Bank(name));
    }
    
    public void addBank(String name, String description)
    {
        this.banks.add(new Bank(name, description));
    }
    
    public int getCompletedTaskCount()
    {
        return banks.stream().mapToInt(Bank::getCompletedTaskCount).sum();
    }
    
    public int getTotalTaskCount()
    {
        return banks.stream().mapToInt(Bank::getTotalTaskCount).sum();
    }
    
    public double getCompletionPercentage()
    {
        int total = getTotalTaskCount();
        if (total == 0) return 0.0;
        return (double) getCompletedTaskCount() / total * 100.0;
    }
    
    public boolean isCompleted()
    {
        return !banks.isEmpty() && banks.stream().allMatch(Bank::isCompleted);
    }
    
    public void toggleExpanded()
    {
        this.expanded = !this.expanded;
    }
}
