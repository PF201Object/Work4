package Forms;

import Config.config;
import java.awt.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.regex.Pattern;
import javax.swing.*;

public class RegisterForm extends javax.swing.JFrame {
    
    private config db = new config();
    private Color primaryColor = new Color(0, 102, 204);
    private Color errorColor = new Color(255, 69, 0);
    
    public RegisterForm() {
        initComponents();
        setLocationRelativeTo(null);
        setTitle("CozyStay - Register");
        setResizable(false);
        styleComponents();
    }
    
    private void styleComponents() {
        leftPanel.setBackground(primaryColor);
        rightPanel.setBackground(Color.WHITE);
        
        lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 36));
        lblWelcome.setForeground(Color.WHITE);
        lblLeftDesc.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblLeftDesc.setForeground(Color.WHITE);
        
        lblRegister.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblRegister.setForeground(primaryColor);
        
        styleButton(btnRegister, primaryColor, Color.WHITE);
        styleButton(btnBack, new Color(100, 100, 100), Color.WHITE);
        
        styleTextField(txtFullName);
        styleTextField(txtUsername);
        styleTextField(txtEmail);
        styleTextField(txtPhone);
        styleTextField(txtPassword);
        styleTextField(txtConfirmPassword);
        
    }
    
    private void styleButton(JButton button, Color bgColor, Color fgColor) {
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setContentAreaFilled(true);
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor.brighter());
            }
            
            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
    }
    
    private void styleTextField(JTextField field) {
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        field.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(primaryColor),
                    BorderFactory.createEmptyBorder(8, 10, 8, 10)
                ));
            }
            
            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(200, 200, 200)),
                    BorderFactory.createEmptyBorder(8, 10, 8, 10)
                ));
            }
        });
    }
    
    private void showErrorDialog(String title, String message) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.ERROR_MESSAGE);
    }
    
    private void lightShake(JComponent field, String errorMessage) {
        // Light shake animation
        Point originalLocation = this.getLocation();
        Timer timer = new Timer(20, null);
        final int[] step = {0};
        final int totalShakes = 6; // Fewer shakes
        final int intensity = 5; // Smaller movement
        
        timer.addActionListener(e -> {
            if (step[0] < totalShakes) {
                int dx = (step[0] % 2 == 0) ? intensity : -intensity;
                this.setLocation(originalLocation.x + dx, originalLocation.y);
                step[0]++;
            } else {
                this.setLocation(originalLocation);
                timer.stop();
            }
        });
        
        timer.start();
        
        // Show error dialog
        showErrorDialog("Validation Error", errorMessage);
    }
    
    private boolean validateEmail(String email, JTextField field) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        Pattern pattern = Pattern.compile(emailRegex);
        if (!pattern.matcher(email).matches()) {
            lightShake(field, "Please enter a valid email address");
            return false;
        }
        return true;
    }
    
    private boolean validatePhone(String phone, JTextField field) {
        if (!phone.matches("^09\\d{9}$")) {
            lightShake(field, "Please enter a valid Philippine mobile number\n(11 digits starting with 09)");
            return false;
        }
        return true;
    }
    
    private boolean validatePassword(String password, String confirmPassword, 
                                      JPasswordField passField, JPasswordField confirmField) {
        if (password.length() < 8) {
            lightShake(passField, "Password must be at least 8 characters long");
            return false;
        }
        if (!password.equals(confirmPassword)) {
            lightShake(confirmField, "Passwords do not match");
            return false;
        }
        return true;
    }
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        leftPanel = new javax.swing.JPanel();
        lblWelcome = new javax.swing.JLabel();
        lblLeftDesc = new javax.swing.JLabel();
        rightPanel = new javax.swing.JPanel();
        lblRegister = new javax.swing.JLabel();
        lblFullName = new javax.swing.JLabel();
        txtFullName = new javax.swing.JTextField();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblPhone = new javax.swing.JLabel();
        txtPhone = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        lblConfirmPassword = new javax.swing.JLabel();
        txtConfirmPassword = new javax.swing.JPasswordField();
        btnRegister = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setSize(new java.awt.Dimension(900, 600));

        mainPanel.setLayout(new java.awt.GridLayout(1, 2));

        leftPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblWelcome.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        lblWelcome.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblWelcome.setText("CozyStay");
        leftPanel.add(lblWelcome, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 200, 450, 50));

        lblLeftDesc.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLeftDesc.setText("Join our family today!");
        leftPanel.add(lblLeftDesc, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 260, 450, 30));

        mainPanel.add(leftPanel);

        rightPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblRegister.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        lblRegister.setText("Create Account");
        rightPanel.add(lblRegister, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 20, 300, 40));

        lblFullName.setText("Full Name:");
        rightPanel.add(lblFullName, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 70, 100, 25));
        rightPanel.add(txtFullName, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 100, 320, 35));

        lblUsername.setText("Username:");
        rightPanel.add(lblUsername, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 140, 100, 25));
        rightPanel.add(txtUsername, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 170, 320, 35));

        lblEmail.setText("Email:");
        rightPanel.add(lblEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 210, 100, 25));
        rightPanel.add(txtEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 240, 320, 35));

        lblPhone.setText("Phone Number:");
        rightPanel.add(lblPhone, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 280, 100, 25));
        rightPanel.add(txtPhone, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 310, 320, 35));

        lblPassword.setText("Password:");
        rightPanel.add(lblPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 350, 100, 25));
        rightPanel.add(txtPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 380, 320, 35));

        lblConfirmPassword.setText("Confirm Password:");
        rightPanel.add(lblConfirmPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 420, 120, 25));
        rightPanel.add(txtConfirmPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 450, 320, 35));

        btnRegister.setText("REGISTER");
        btnRegister.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegisterActionPerformed(evt);
            }
        });
        rightPanel.add(btnRegister, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 520, 150, 40));

        btnBack.setText("BACK");
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });
        rightPanel.add(btnBack, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 520, 150, 40));

        mainPanel.add(rightPanel);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

private void btnRegisterActionPerformed(java.awt.event.ActionEvent evt) {
    String fullName = txtFullName.getText().trim();
    String username = txtUsername.getText().trim();
    String email = txtEmail.getText().trim();
    String phone = txtPhone.getText().trim();
    String password = new String(txtPassword.getPassword()).trim();
    String confirmPassword = new String(txtConfirmPassword.getPassword()).trim();
    
    // Validate required fields
    if (fullName.isEmpty()) {
        lightShake(txtFullName, "Full name is required");
        return;
    }
    if (username.isEmpty()) {
        lightShake(txtUsername, "Username is required");
        return;
    }
    if (email.isEmpty()) {
        lightShake(txtEmail, "Email address is required");
        return;
    }
    if (phone.isEmpty()) {
        lightShake(txtPhone, "Phone number is required");
        return;
    }
    if (password.isEmpty()) {
        lightShake(txtPassword, "Password is required");
        return;
    }
    if (confirmPassword.isEmpty()) {
        lightShake(txtConfirmPassword, "Please confirm your password");
        return;
    }
    
    // Validate email format
    if (!validateEmail(email, txtEmail)) {
        return;
    }
    
    // Validate Philippine phone number
    if (!validatePhone(phone, txtPhone)) {
        return;
    }
    
    // Validate password
    if (!validatePassword(password, confirmPassword, txtPassword, txtConfirmPassword)) {
        return;
    }
    
    // Check for duplicate username/email
    String checkSql = "SELECT 1 FROM users WHERE Username = ? OR Email = ?";
    if (db.isDuplicate(checkSql, username, email)) {
        lightShake(txtUsername, "Username or Email already exists");
        lightShake(txtEmail, "Username or Email already exists");
        return;
    }
    
    // Hash the password
    String hashedPassword = hashPassword(password);
    
    // Default role is Staff
    String role = "Staff";
    
    // IsActive = 1 (true) - pass as int
    int isActive = 1;
    
    String sql = "INSERT INTO users (Username, PasswordHash, FullName, Role, Email, PhoneNumber, IsActive) VALUES (?, ?, ?, ?, ?, ?, ?)";
    
    if (db.addRecord(sql, username, hashedPassword, fullName, role, email, phone, isActive)) {
        JOptionPane.showMessageDialog(this, 
            "Registration successful! You can now login with your credentials.", 
            "Success", 
            JOptionPane.INFORMATION_MESSAGE);
        new LoginForm().setVisible(true);
        this.dispose();
    } else {
        JOptionPane.showMessageDialog(this, 
            "Registration failed. Please try again.", 
            "Error", 
            JOptionPane.ERROR_MESSAGE);
    }
}

    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes());
            StringBuilder hexString = new StringBuilder();
            
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return password;
        }
    }

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {
        new LandingPage().setVisible(true);
        this.dispose();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnRegister;
    private javax.swing.JLabel lblConfirmPassword;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblFullName;
    private javax.swing.JLabel lblLeftDesc;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblPhone;
    private javax.swing.JLabel lblRegister;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JPanel leftPanel;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel rightPanel;
    private javax.swing.JPasswordField txtConfirmPassword;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtFullName;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtPhone;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}