package Forms;

import Utils.DatabaseInitializer;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class LandingPage extends javax.swing.JFrame {
    
    private Color primaryColor = new Color(0, 102, 204);
    private Color secondaryColor = new Color(255, 128, 0);
    private Color hoverColor = new Color(0, 122, 224);
    
    public LandingPage() {
        initComponents();
        setLocationRelativeTo(null);
        setTitle("CozyStay Hotel Management System");
        setResizable(false);
        DatabaseInitializer.initializeDatabase();
        styleComponents();
    }
    
    private void styleComponents() {
        mainPanel.setBackground(new Color(240, 248, 255));
        
        lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 48));
        lblWelcome.setForeground(primaryColor);
        
        lblTagline.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        lblTagline.setForeground(Color.DARK_GRAY);
        
        styleButton(btnLogin, primaryColor, Color.WHITE);
        styleButton(btnRegister, secondaryColor, Color.WHITE);
        
        addButtonHoverEffect(btnLogin, primaryColor, hoverColor);
        addButtonHoverEffect(btnRegister, secondaryColor, new Color(255, 140, 0));
        
        footerLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        footerLabel.setForeground(Color.GRAY);
    }
    
    private void styleButton(JButton button, Color bgColor, Color fgColor) {
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(12, 35, 12, 35));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
    
    private void addButtonHoverEffect(JButton button, Color baseColor, Color hoverColor) {
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(hoverColor);
                button.setBorder(BorderFactory.createLineBorder(hoverColor.darker(), 2));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(baseColor);
                button.setBorder(BorderFactory.createEmptyBorder(12, 35, 12, 35));
            }
        });
    }
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        heroPanel = new javax.swing.JPanel();
        lblWelcome = new javax.swing.JLabel();
        lblTagline = new javax.swing.JLabel();
        btnLogin = new javax.swing.JButton();
        btnRegister = new javax.swing.JButton();
        footerLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(900, 600));
        setResizable(false);
        setSize(new java.awt.Dimension(900, 600));

        mainPanel.setLayout(new java.awt.BorderLayout());

        heroPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblWelcome.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblWelcome.setText("Welcome to CozyStay");
        heroPanel.add(lblWelcome, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 150, 900, 60));

        lblTagline.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTagline.setText("Your Home Away From Home");
        heroPanel.add(lblTagline, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 220, 900, 30));

        btnLogin.setText("LOGIN");
        btnLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoginActionPerformed(evt);
            }
        });
        heroPanel.add(btnLogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 300, 160, 50));

        btnRegister.setText("REGISTER");
        btnRegister.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegisterActionPerformed(evt);
            }
        });
        heroPanel.add(btnRegister, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 300, 160, 50));

        mainPanel.add(heroPanel, java.awt.BorderLayout.CENTER);

        footerLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        footerLabel.setText("© 2024 CozyStay Hotel Management System. All rights reserved.");
        footerLabel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 10, 0));
        mainPanel.add(footerLabel, java.awt.BorderLayout.SOUTH);

        getContentPane().add(mainPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {
        new LoginForm().setVisible(true);
        this.dispose();
    }

    private void btnRegisterActionPerformed(java.awt.event.ActionEvent evt) {
        new RegisterForm().setVisible(true);
        this.dispose();
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LandingPage().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogin;
    private javax.swing.JButton btnRegister;
    private javax.swing.JLabel footerLabel;
    private javax.swing.JPanel heroPanel;
    private javax.swing.JLabel lblTagline;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JPanel mainPanel;
    // End of variables declaration//GEN-END:variables
}