package com.mycompany.employeesystem;

public class VacationRequest {
    private int id;
    private String employeeUsername;
    private String startDate;
    private String endDate;
    private String reason;
    private String status;
    
    public VacationRequest(int id, String employeeUsername, String startDate, String endDate, String reason, String status) {
        this.id = id;
        this.employeeUsername = employeeUsername;
        this.startDate = startDate;
        this.endDate = endDate;
        this.reason = reason;
        this.status = status;
    }
    
    public int getId() { return id; }
    public String getEmployeeUsername() { return employeeUsername; }
    public String getStartDate() { return startDate; }
    public String getEndDate() { return endDate; }
    public String getReason() { return reason; }
    public String getStatus() { return status; }
    
    public String toFileString() {
        return id + "|" + employeeUsername + "|" + startDate + "|" + endDate + "|" + reason + "|" + status;
    }
    
    public static VacationRequest fromFileString(String line) {
        String[] parts = line.split("\\|");
        return new VacationRequest(
            Integer.parseInt(parts[0]),
            parts[1],
            parts[2],
            parts[3],
            parts[4],
            parts[5]
        );
    }
}