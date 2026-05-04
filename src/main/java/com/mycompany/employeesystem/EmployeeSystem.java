package com.mycompany.employeesystem;

public class EmployeeSystem {
    public static void main(String[] args) {
        // Start the application
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Login().setVisible(true);
            }
        });
    }
}