package com.mycompany.employeesystem;
import javax.swing.*;
import java.util.List;
import javax.swing.table.DefaultTableModel;


public class EmployeeDashboard extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(EmployeeDashboard.class.getName());
    
    public EmployeeDashboard() {
        initComponents();
        User user = FileManager.getCurrentUser();
        jLabel1.setText("Welcome, " + user.getUsername());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Employee Dashboard");

        jButton1.setText("Enter Entry");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setText("Welcome To your Account");

        jButton2.setText("Logout");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setText("viewPenalties");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setText("viewTasks");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton5.setText("requestVacation");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(67, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(95, 95, 95)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(122, 122, 122))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                            .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                            .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                            .addComponent(jButton5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(75, 75, 75))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 47, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, 36, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(jButton5, javax.swing.GroupLayout.DEFAULT_SIZE, 36, Short.MAX_VALUE)
                        .addGap(15, 15, 15))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, 43, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, 36, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, 36, Short.MAX_VALUE)
                .addGap(138, 138, 138))
        );

        jButton2.getAccessibleContext().setAccessibleName("logoutButton");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
      String startDate = JOptionPane.showInputDialog(this, "Start date (YYYY-MM-DD):");
        if (startDate == null || startDate.trim().isEmpty()) return;
        
        String endDate = JOptionPane.showInputDialog(this, "End date (YYYY-MM-DD):");
        if (endDate == null || endDate.trim().isEmpty()) return;
        
        String reason = JOptionPane.showInputDialog(this, "Reason:");
        if (reason == null || reason.trim().isEmpty()) return;
        
        User user = FileManager.getCurrentUser();
        int id = FileManager.getNextVacationId();
        VacationRequest vr = new VacationRequest(id, user.getUsername(), startDate, endDate, reason, "PENDING");
        FileManager.addVacationRequest(vr);
        
        JOptionPane.showMessageDialog(this, "Vacation request submitted!");
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
          FileManager.logout();
        new Login().setVisible(true);
        dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
         User user = FileManager.getCurrentUser();
        List<Task> tasks = FileManager.getTasksForEmployee(user.getUsername());
        
        if (tasks.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No tasks assigned");
            return;
        }
        
        JDialog dialog = new JDialog(this, "My Tasks", true);
        dialog.setSize(600, 400);
        dialog.setLocationRelativeTo(this);
        
        String[] columns = {"ID", "Title", "Project", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        
        for (Task task : tasks) {
            model.addRow(new Object[]{
                task.getId(),
                task.getTitle(),
                task.getProjectName(),
                task.isCompleted() ? "Completed" : "Pending"
            });
        }
        
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        
        JButton completeButton = new JButton("Mark Selected as Complete");
        completeButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int taskId = (int) model.getValueAt(selectedRow, 0);
                FileManager.updateTaskStatus(taskId, true);
                model.setValueAt("Completed", selectedRow, 3);
                JOptionPane.showMessageDialog(dialog, "Task marked as complete!");
            }
        });
        
        JPanel panel = new JPanel();
        panel.setLayout(new java.awt.BorderLayout());
        panel.add(scrollPane, java.awt.BorderLayout.CENTER);
        panel.add(completeButton, java.awt.BorderLayout.SOUTH);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String date = JOptionPane.showInputDialog(this, "Enter date (YYYY-MM-DD):");
        if (date == null || date.trim().isEmpty()) return;
        
        String entryTime = JOptionPane.showInputDialog(this, "Enter entry time (HH:MM):");
        if (entryTime == null || entryTime.trim().isEmpty()) return;
        
        String exitTime = JOptionPane.showInputDialog(this, "Enter exit time (HH:MM):");
        if (exitTime == null || exitTime.trim().isEmpty()) return;
        
        User user = FileManager.getCurrentUser();
        
        double hours = 8.0;
        try {
            String[] entryParts = entryTime.split(":");
            String[] exitParts = exitTime.split(":");
            double entryHour = Double.parseDouble(entryParts[0]) + Double.parseDouble(entryParts[1])/60.0;
            double exitHour = Double.parseDouble(exitParts[0]) + Double.parseDouble(exitParts[1])/60.0;
            hours = exitHour - entryHour;
        } catch (Exception e) {}
        
        int id = FileManager.getNextAttendanceId();
        Attendance att = new Attendance(id, user.getUsername(), date, entryTime, exitTime, hours);
        FileManager.addAttendance(att);
        
        JOptionPane.showMessageDialog(this, "Attendance recorded! Hours: " + String.format("%.1f", hours));
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
         User user = FileManager.getCurrentUser();
        List<Penalty> penalties = FileManager.getPenaltiesForEmployee(user.getUsername());
        
        if (penalties.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No penalties found");
            return;
        }
        
        StringBuilder message = new StringBuilder("Your Penalties:\n\n");
        for (Penalty penalty : penalties) {
            message.append("ID: ").append(penalty.getId())
                   .append(" | Reason: ").append(penalty.getReason())
                   .append(" | Amount: $").append(penalty.getAmount())
                   .append(" | Date: ").append(penalty.getDate())
                   .append("\n");
        }
        
        JOptionPane.showMessageDialog(this, message.toString());
    }//GEN-LAST:event_jButton3ActionPerformed

   
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new EmployeeDashboard().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
