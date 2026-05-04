package com.mycompany.employeesystem;

public class Task {
    private int id;
    private String title;
    private String description;
    private String assignedTo;
    private String projectName;
    private boolean completed;
    
    public Task(int id, String title, String description, String assignedTo, String projectName, boolean completed) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.assignedTo = assignedTo;
        this.projectName = projectName;
        this.completed = completed;
    }
    
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getAssignedTo() { return assignedTo; }
    public String getProjectName() { return projectName; }
    public boolean isCompleted() { return completed; }
    
    public void setCompleted(boolean completed) { this.completed = completed; }
    
    public String toFileString() {
        return id + "|" + title + "|" + description + "|" + assignedTo + "|" + projectName + "|" + completed;
    }
    
    public static Task fromFileString(String line) {
        String[] parts = line.split("\\|");
        return new Task(
            Integer.parseInt(parts[0]),
            parts[1],
            parts[2],
            parts[3],
            parts[4],
            Boolean.parseBoolean(parts[5])
        );
    }}