package Forms;

import Config.Session;
import Config.config;
import java.awt.*;
import javax.swing.*;

public class LoginForm extends javax.swing.JFrame {
    
    private config db = new config();
    private Color primaryColor = new Color(0, 102, 204);
    
    public LoginForm() {
        initComponents();
        setLocationRelativeTo(null);
        setTitle("CozyStay - Login");
        styleComponents();
    }
    
    private void styleComponents() {
        leftPanel.setBackground(primaryColor);
        rightPanel.setBackground(Color.WHITE);
        
        lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 36));
        lblWelcome.setForeground(Color.WHITE);
        lblLeftDesc.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblLeftDesc.setForeground(Color.WHITE);
        
        lblLogin.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblLogin.setForeground(primaryColor);
        
        styleButton(btnLogin, primaryColor, Color.WHITE);
        styleButton(btnBack, new Color(100, 100, 100), Color.WHITE);
        
        styleTextField(txtUsername);
        styleTextField(txtPassword);
    }
    
    private void styleButton(JButton button, Color bgColor, Color fgColor) {
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
    
    private void styleTextField(JTextField field) {
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    }
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        leftPanel = new javax.swing.JPanel();
        lblWelcome = new javax.swing.JLabel();
        lblLeftDesc = new javax.swing.JLabel();
        rightPanel = new javax.swing.JPanel();
        lblLogin = new javax.swing.JLabel();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        btnLogin = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(900, 600));
        setPreferredSize(new java.awt.Dimension(900, 600));
        getContentPane().setLayout(new java.awt.CardLayout());

        mainPanel.setLayout(new java.awt.GridLayout(1, 2));

        leftPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblWelcome.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        lblWelcome.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblWelcome.setText("CozyStay");
        leftPanel.add(lblWelcome, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 200, 450, 50));

        lblLeftDesc.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLeftDesc.setText("Your trusted hotel management partner");
        leftPanel.add(lblLeftDesc, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 260, 450, 30));

        mainPanel.add(leftPanel);

        rightPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblLogin.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        lblLogin.setText("Login to Account");
        rightPanel.add(lblLogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 120, 300, 40));

        lblUsername.setText("Username:");
        rightPanel.add(lblUsername, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 200, 100, 25));

        txtUsername.setPreferredSize(new java.awt.Dimension(250, 35));
        rightPanel.add(txtUsername, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 230, 290, 35));

        lblPassword.setText("Password:");
        rightPanel.add(lblPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 280, 100, 25));

        txtPassword.setPreferredSize(new java.awt.Dimension(250, 35));
        rightPanel.add(txtPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 310, 290, 35));

        btnLogin.setText("LOGIN");
        btnLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoginActionPerformed(evt);
            }
        });
        rightPanel.add(btnLogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 380, 140, 40));

        btnBack.setText("BACK");
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });
        rightPanel.add(btnBack, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 380, 140, 40));

        mainPanel.add(rightPanel);

        getContentPane().add(mainPanel);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter username and password");
            return;
        }
        
        if (db.loginUser(username, password)) {
            JOptionPane.showMessageDialog(this, "Login successful!");
            
            if (Session.isAdmin()) {
                new AdminDashboard().setVisible(true);
            } else {
                new StaffDashboard().setVisible(true);
            }
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password or account not activated");
        }
    }

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {
        new LandingPage().setVisible(true);
        this.dispose();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnLogin;
    private javax.swing.JLabel lblLeftDesc;
    private javax.swing.JLabel lblLogin;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JPanel leftPanel;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel rightPanel;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}