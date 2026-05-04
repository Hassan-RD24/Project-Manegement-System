package com.mycompany.employeesystem;

public abstract class User implements LoginInfc {
    protected String username;
    protected String password;
    protected String role;
 
    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }
    
    @Override
    public String getUsername() { return username; }
    
    @Override
    public String getPassword() { return password; }
    
    @Override
    public String getRole() { return role; }
    
    @Override
    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }
    
    public void setPassword(String password) { this.password = password; }
}





