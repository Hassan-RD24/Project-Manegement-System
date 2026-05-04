package com.mycompany.employeesystem;

public interface LoginInfc {
     String getUsername();
    String getPassword();
    String getRole();
    boolean login(String username, String password);
}
