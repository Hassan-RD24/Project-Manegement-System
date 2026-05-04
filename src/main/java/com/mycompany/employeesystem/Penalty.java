package com.mycompany.employeesystem;

public class Penalty {
    private int id;
    private String employeeUsername;
    private String reason;
    private double amount;
    private String date;
    
    public Penalty(int id, String employeeUsername, String reason, double amount, String date) {
        this.id = id;
        this.employeeUsername = employeeUsername;
        this.reason = reason;
        this.amount = amount;
        this.date = date;
    }
    
    public int getId() { return id; }
    public String getEmployeeUsername() { return employeeUsername; }
    public String getReason() { return reason; }
    public double getAmount() { return amount; }
    public String getDate() { return date; }
    
    public String toFileString() {
        return id + "|" + employeeUsername + "|" + reason + "|" + amount + "|" + date;
    }
    
    public static Penalty fromFileString(String line) {
        String[] parts = line.split("\\|");
        return new Penalty(
            Integer.parseInt(parts[0]),
            parts[1],
            parts[2],
            Double.parseDouble(parts[3]),
            parts[4]
        );
    }
}