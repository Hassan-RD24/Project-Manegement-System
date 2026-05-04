package com.mycompany.employeesystem;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private static final String USERS_FILE = "users.txt";
    private static final String TASKS_FILE = "tasks.txt";
    private static final String PROJECTS_FILE = "projects.txt";
    private static final String PENALTIES_FILE = "penalties.txt";
    private static final String VACATIONS_FILE = "vacations.txt";
    private static final String ATTENDANCE_FILE = "attendance.txt";
    
    private static User currentUser = null;
    
    // Initialize files with sample data
    public static void initializeFiles() {
        try {
            // Users file
            if (!new File(USERS_FILE).exists()) {
                PrintWriter writer = new PrintWriter(new FileWriter(USERS_FILE));
                writer.println("admin|admin123|ADMIN");
                writer.println("leader|leader123|TEAM_LEADER");
                writer.println("pm|pm123|PROJECT_MANAGER");
                writer.println("karim|1234|EMPLOYEE");
                writer.println("youssef|5678|EMPLOYEE");
                writer.close();
            }
            
            // Projects file
            if (!new File(PROJECTS_FILE).exists()) {
                PrintWriter writer = new PrintWriter(new FileWriter(PROJECTS_FILE));
                writer.println("1|Website Redesign|Redesign company website|0|0");
                writer.println("2|Mobile App|Develop mobile application|0|0");
                writer.close();
            }
            
            // Tasks file
            if (!new File(TASKS_FILE).exists()) {
                PrintWriter writer = new PrintWriter(new FileWriter(TASKS_FILE));
                writer.println("1|Design Homepage|Create new homepage design|karim|Website Redesign|false");
                writer.println("2|Setup Database|Configure MySQL database|youssef|Website Redesign|false");
                writer.println("3|Create API|Build REST API|karim|Mobile App|false");
                writer.close();
            }
            
            // Penalties file
            if (!new File(PENALTIES_FILE).exists()) {
                PrintWriter writer = new PrintWriter(new FileWriter(PENALTIES_FILE));
                writer.println("1|karim|Late arrival|50.0|2024-12-01");
                writer.close();
            }
            
            // Vacations file
            if (!new File(VACATIONS_FILE).exists()) {
                PrintWriter writer = new PrintWriter(new FileWriter(VACATIONS_FILE));
                writer.println("1|youssef|2024-12-20|2024-12-25|Family vacation|PENDING");
                writer.close();
            }
            
            // Attendance file
            if (!new File(ATTENDANCE_FILE).exists()) {
                PrintWriter writer = new PrintWriter(new FileWriter(ATTENDANCE_FILE));
                writer.println("1|karim|2024-12-15|09:00|17:00|8.0");
                writer.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    // ========== USER MANAGEMENT ==========
    public static User authenticate(String username, String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader(USERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts[0].equals(username) && parts[1].equals(password)) {
                    User user = null;
                    switch (parts[2]) {
                        case "ADMIN":
                            user = new Admin(username, password);
                            break;
                        case "TEAM_LEADER":
                            user = new TeamLeader(username, password);
                            break;
                        case "PROJECT_MANAGER":
                            user = new ProjectManager(username, password);
                            break;
                        case "EMPLOYEE":
                            user = new Employee(username, password);
                            break;
                    }
                    currentUser = user;
                    return user;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public static User getCurrentUser() { return currentUser; }
    public static void logout() { currentUser = null; }
    
    public static List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(USERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                User user = null;
                switch (parts[2]) {
                    case "ADMIN":
                        user = new Admin(parts[0], parts[1]);
                        break;
                    case "TEAM_LEADER":
                        user = new TeamLeader(parts[0], parts[1]);
                        break;
                    case "PROJECT_MANAGER":
                        user = new ProjectManager(parts[0], parts[1]);
                        break;
                    case "EMPLOYEE":
                        user = new Employee(parts[0], parts[1]);
                        break;
                }
                if (user != null) users.add(user);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return users;
    }
    
    public static User getUser(String username) {
        try (BufferedReader reader = new BufferedReader(new FileReader(USERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts[0].equals(username)) {
                    switch (parts[2]) {
                        case "ADMIN": return new Admin(parts[0], parts[1]);
                        case "TEAM_LEADER": return new TeamLeader(parts[0], parts[1]);
                        case "PROJECT_MANAGER": return new ProjectManager(parts[0], parts[1]);
                        case "EMPLOYEE": return new Employee(parts[0], parts[1]);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public static void addUser(String username, String password, String role) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(USERS_FILE, true))) {
            writer.println(username + "|" + password + "|" + role);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void updateUserPassword(String username, String newPassword) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(USERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts[0].equals(username)) {
                    lines.add(username + "|" + newPassword + "|" + parts[2]);
                } else {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        try (PrintWriter writer = new PrintWriter(new FileWriter(USERS_FILE))) {
            for (String line : lines) {
                writer.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void deleteUser(String username) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(USERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (!parts[0].equals(username)) {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        try (PrintWriter writer = new PrintWriter(new FileWriter(USERS_FILE))) {
            for (String line : lines) {
                writer.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    // ========== TASK MANAGEMENT ==========
    public static List<Task> getAllTasks() {
        List<Task> tasks = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(TASKS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                tasks.add(Task.fromFileString(line));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return tasks;
    }
    
    public static List<Task> getTasksForEmployee(String username) {
        List<Task> tasks = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(TASKS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Task task = Task.fromFileString(line);
                if (task.getAssignedTo().equals(username)) {
                    tasks.add(task);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return tasks;
    }
    
    public static List<Task> getCompletedTasks() {
        List<Task> tasks = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(TASKS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Task task = Task.fromFileString(line);
                if (task.isCompleted()) {
                    tasks.add(task);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return tasks;
    }
    
    public static void addTask(Task task) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(TASKS_FILE, true))) {
            writer.println(task.toFileString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public static int getNextTaskId() {
        int maxId = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(TASKS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Task task = Task.fromFileString(line);
                if (task.getId() > maxId) maxId = task.getId();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return maxId + 1;
    }
    
    public static void updateTaskStatus(int taskId, boolean completed) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(TASKS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Task task = Task.fromFileString(line);
                if (task.getId() == taskId) {
                    task.setCompleted(completed);
                    lines.add(task.toFileString());
                } else {
                    lines.add(line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        try (PrintWriter writer = new PrintWriter(new FileWriter(TASKS_FILE))) {
            for (String line : lines) {
                writer.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    // ========== PROJECT MANAGEMENT ==========
    public static List<Project> getAllProjects() {
        List<Project> projects = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(PROJECTS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                projects.add(Project.fromFileString(line));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return projects;
    }
    
    // ========== PENALTY MANAGEMENT ==========
    public static List<Penalty> getPenaltiesForEmployee(String username) {
        List<Penalty> penalties = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(PENALTIES_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Penalty penalty = Penalty.fromFileString(line);
                if (penalty.getEmployeeUsername().equals(username)) {
                    penalties.add(penalty);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return penalties;
    }
    
    // ========== VACATION MANAGEMENT ==========
    public static List<VacationRequest> getVacationRequestsForEmployee(String username) {
        List<VacationRequest> requests = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(VACATIONS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                VacationRequest vr = VacationRequest.fromFileString(line);
                if (vr.getEmployeeUsername().equals(username)) {
                    requests.add(vr);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return requests;
    }
    
    public static void addVacationRequest(VacationRequest vr) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(VACATIONS_FILE, true))) {
            writer.println(vr.toFileString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public static int getNextVacationId() {
        int maxId = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(VACATIONS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                VacationRequest vr = VacationRequest.fromFileString(line);
                if (vr.getId() > maxId) maxId = vr.getId();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return maxId + 1;
    }
    
    // ========== ATTENDANCE MANAGEMENT ==========
    public static List<Attendance> getAttendanceForEmployee(String username) {
        List<Attendance> records = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(ATTENDANCE_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Attendance att = Attendance.fromFileString(line);
                if (att.getEmployeeUsername().equals(username)) {
                    records.add(att);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return records;
    }
    
    public static void addAttendance(Attendance att) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ATTENDANCE_FILE, true))) {
            writer.println(att.toFileString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public static int getNextAttendanceId() {
        int maxId = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(ATTENDANCE_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Attendance att = Attendance.fromFileString(line);
                if (att.getId() > maxId) maxId = att.getId();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return maxId + 1;
    }
    
    public static double getMonthlyHours(String username, String month) {
        double total = 0.0;
        try (BufferedReader reader = new BufferedReader(new FileReader(ATTENDANCE_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Attendance att = Attendance.fromFileString(line);
                if (att.getEmployeeUsername().equals(username) && att.getDate().startsWith(month)) {
                    total += att.getTotalHours();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return total;
    }
}