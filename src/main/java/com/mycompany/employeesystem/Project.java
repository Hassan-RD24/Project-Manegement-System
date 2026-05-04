package com.mycompany.employeesystem;

public class Project {
    private int id;
    private String name;
    private String description;
    private int totalTasks;
    private int completedTasks;
    
    public Project(int id, String name, String description, int totalTasks, int completedTasks) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.totalTasks = totalTasks;
        this.completedTasks = completedTasks;
    }
    
    public int getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getTotalTasks() { return totalTasks; }
    public int getCompletedTasks() { return completedTasks; }
    
    public void setTotalTasks(int totalTasks) { this.totalTasks = totalTasks; }
    public void setCompletedTasks(int completedTasks) { this.completedTasks = completedTasks; }
    
    public double getCompletionPercentage() {
        if (totalTasks == 0) return 0.0;
        return (completedTasks * 100.0) / totalTasks;
    }
    
    public String toFileString() {
        return id + "|" + name + "|" + description + "|" + totalTasks + "|" + completedTasks;
    }
    
    public static Project fromFileString(String line) {
        String[] parts = line.split("\\|");
        return new Project(
            Integer.parseInt(parts[0]),
            parts[1],
            parts[2],
            Integer.parseInt(parts[3]),
            Integer.parseInt(parts[4])
        );
    }
}