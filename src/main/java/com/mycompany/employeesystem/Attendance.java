package com.mycompany.employeesystem;

public class Attendance {
    private int id;
    private String employeeUsername;
    private String date;
    private String entryTime;
    private String exitTime;
    private double totalHours;
    
    public Attendance(int id, String employeeUsername, String date, String entryTime, String exitTime, double totalHours) {
        this.id = id;
        this.employeeUsername = employeeUsername;
        this.date = date;
        this.entryTime = entryTime;
        this.exitTime = exitTime;
        this.totalHours = totalHours;
    }
    
    public int getId() { return id; }
    public String getEmployeeUsername() { return employeeUsername; }
    public String getDate() { return date; }
    public String getEntryTime() { return entryTime; }
    public String getExitTime() { return exitTime; }
    public double getTotalHours() { return totalHours; }
    
    public String toFileString() {
        return id + "|" + employeeUsername + "|" + date + "|" + entryTime + "|" + exitTime + "|" + totalHours;
    }
    
    public static Attendance fromFileString(String line) {
        String[] parts = line.split("\\|");
        return new Attendance(
            Integer.parseInt(parts[0]),
            parts[1],
            parts[2],
            parts[3],
            parts[4],
            Double.parseDouble(parts[5])
        );
    }
}
