package Forms;

import Config.Session;
import Config.config;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.sql.ResultSet;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

public class UserProfilePanel extends javax.swing.JPanel {
    
    private config db = new config();
    private Color primaryColor = new Color(0, 102, 204);
    private Color adminColor = new Color(255, 69, 0);
    private Color staffColor = new Color(0, 128, 0);
    private Color editColor = new Color(255, 140, 0);
    private Color saveColor = new Color(0, 128, 0);
    private int targetUserID;
    private boolean isViewingOtherUser = false;
    private boolean isEditMode = false;
    
    public UserProfilePanel(int userID) {
        this.targetUserID = userID;
        this.isViewingOtherUser = (userID != Session.getUserID());
        initComponents();
        loadUserData();
        styleComponents();
        setEditMode(false);
    }
    
    private void loadUserData() {
        String sql = "SELECT * FROM users WHERE UserID = ?";
        ResultSet rs = null;
        try {
            rs = db.getData(sql, targetUserID);
            if (rs != null && rs.next()) {
                txtUserID.setText("USER-" + rs.getString("UserID"));
                txtFullName.setText(rs.getString("FullName"));
                txtUsername.setText(rs.getString("Username"));
                txtEmail.setText(rs.getString("Email"));
                txtPhone.setText(rs.getString("PhoneNumber"));
                
                String role = rs.getString("Role");
                lblRoleBadge.setText(role);
                if ("Admin".equals(role)) {
                    lblRoleBadge.setBackground(adminColor);
                    lblRoleBadge.setForeground(Color.WHITE);
                } else {
                    lblRoleBadge.setBackground(staffColor);
                    lblRoleBadge.setForeground(Color.WHITE);
                }
                
                String status = rs.getBoolean("IsActive") ? "ACTIVE" : "INACTIVE";
                lblStatus.setText(status);
                lblStatus.setBackground(rs.getBoolean("IsActive") ? new Color(0, 128, 0) : Color.RED);
                lblStatus.setForeground(Color.WHITE);
                
                String imagePath = rs.getString("ProfileImage");
                if (imagePath != null && !imagePath.isEmpty() && new File(imagePath).exists()) {
                    ImageIcon icon = new ImageIcon(imagePath);
                    Image img = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
                    lblProfileImage.setIcon(new ImageIcon(img));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
        }
    }
    
    private void styleComponents() {
        setPreferredSize(new Dimension(900, 500));
        setMaximumSize(new Dimension(900, 500));
        setMinimumSize(new Dimension(900, 500));
        setBackground(new Color(245, 245, 245));
        
        lblRoleBadge.setOpaque(true);
        lblRoleBadge.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        lblRoleBadge.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        lblStatus.setOpaque(true);
        lblStatus.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        lblStatus.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        styleButton(btnUploadPhoto, new Color(70, 130, 180), Color.WHITE);
        styleButton(btnEdit, editColor, Color.WHITE);
        styleButton(btnSave, saveColor, Color.WHITE);
        styleButton(btnCancel, new Color(128, 128, 128), Color.WHITE);
        styleButton(btnClose, new Color(100, 100, 100), Color.WHITE);
        
        styleTextField(txtFullName);
        styleTextField(txtEmail);
        styleTextField(txtPhone);
        txtUserID.setEditable(false);
        txtUsername.setEditable(false);
        
        if (isViewingOtherUser && !Session.isAdmin()) {
            btnEdit.setEnabled(false);
            btnUploadPhoto.setEnabled(false);
        }
    }
    
    private void styleButton(JButton button, Color bgColor, Color fgColor) {
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.brighter());
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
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
    }
    
    private void setEditMode(boolean edit) {
        isEditMode = edit;
        txtFullName.setEnabled(edit);
        txtEmail.setEnabled(edit);
        txtPhone.setEnabled(edit);
        btnUploadPhoto.setEnabled(edit);
        btnSave.setVisible(edit);
        btnCancel.setVisible(edit);
        btnEdit.setVisible(!edit);
        
        if (edit) {
            btnSave.setBackground(saveColor);
            btnCancel.setBackground(new Color(128, 128, 128));
        }
    }
    
    private void cancelEdit() {
        loadUserData();
        setEditMode(false);
    }
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        mainPanel = new javax.swing.JPanel();
        profilePanel = new javax.swing.JPanel();
        photoPanel = new javax.swing.JPanel();
        lblProfileImage = new javax.swing.JLabel();
        btnUploadPhoto = new javax.swing.JButton();
        detailsPanel = new javax.swing.JPanel();
        lblUserID = new javax.swing.JLabel();
        txtUserID = new javax.swing.JTextField();
        lblFullName = new javax.swing.JLabel();
        txtFullName = new javax.swing.JTextField();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblPhone = new javax.swing.JLabel();
        txtPhone = new javax.swing.JTextField();
        rolePanel = new javax.swing.JPanel();
        lblRoleBadge = new javax.swing.JLabel();
        lblStatus = new javax.swing.JLabel();
        buttonPanel = new javax.swing.JPanel();
        btnEdit = new javax.swing.JButton();
        btnSave = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();
        btnClose = new javax.swing.JButton();

        setLayout(new java.awt.BorderLayout());

        mainPanel.setBackground(new java.awt.Color(245, 245, 245));
        mainPanel.setLayout(new java.awt.GridBagLayout());

        profilePanel.setBackground(new java.awt.Color(255, 255, 255));
        profilePanel.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        profilePanel.setPreferredSize(new java.awt.Dimension(850, 450));
        profilePanel.setLayout(new java.awt.BorderLayout(20, 20));

        photoPanel.setBackground(new java.awt.Color(255, 255, 255));
        photoPanel.setPreferredSize(new java.awt.Dimension(200, 250));
        photoPanel.setLayout(new java.awt.BorderLayout(10, 10));

        lblProfileImage.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblProfileImage.setOpaque(true);
        lblProfileImage.setPreferredSize(new java.awt.Dimension(150, 150));
        photoPanel.add(lblProfileImage, java.awt.BorderLayout.CENTER);

        btnUploadPhoto.setText("Upload Photo");
        btnUploadPhoto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUploadPhotoActionPerformed(evt);
            }
        });
        photoPanel.add(btnUploadPhoto, java.awt.BorderLayout.SOUTH);

        profilePanel.add(photoPanel, java.awt.BorderLayout.WEST);

        detailsPanel.setBackground(new java.awt.Color(255, 255, 255));
        detailsPanel.setLayout(new java.awt.GridBagLayout());

        lblUserID.setText("User ID:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        detailsPanel.add(lblUserID, gridBagConstraints);

        txtUserID.setEditable(false);
        txtUserID.setPreferredSize(new java.awt.Dimension(250, 35));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        detailsPanel.add(txtUserID, gridBagConstraints);

        lblFullName.setText("Full Name:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        detailsPanel.add(lblFullName, gridBagConstraints);

        txtFullName.setEnabled(false);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        detailsPanel.add(txtFullName, gridBagConstraints);

        lblUsername.setText("Username:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        detailsPanel.add(lblUsername, gridBagConstraints);

        txtUsername.setEditable(false);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        detailsPanel.add(txtUsername, gridBagConstraints);

        lblEmail.setText("Email:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        detailsPanel.add(lblEmail, gridBagConstraints);

        txtEmail.setEnabled(false);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        detailsPanel.add(txtEmail, gridBagConstraints);

        lblPhone.setText("Phone:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        detailsPanel.add(lblPhone, gridBagConstraints);

        txtPhone.setEnabled(false);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        detailsPanel.add(txtPhone, gridBagConstraints);

        profilePanel.add(detailsPanel, java.awt.BorderLayout.CENTER);

        rolePanel.setBackground(new java.awt.Color(255, 255, 255));
        rolePanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, 0));

        lblRoleBadge.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblRoleBadge.setText("ROLE");
        lblRoleBadge.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 15, 5, 15));
        lblRoleBadge.setOpaque(true);
        rolePanel.add(lblRoleBadge);

        lblStatus.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblStatus.setText("STATUS");
        lblStatus.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 15, 5, 15));
        lblStatus.setOpaque(true);
        rolePanel.add(lblStatus);

        profilePanel.add(rolePanel, java.awt.BorderLayout.NORTH);

        buttonPanel.setBackground(new java.awt.Color(255, 255, 255));
        buttonPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 10));

        btnEdit.setText("EDIT PROFILE");
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditActionPerformed(evt);
            }
        });
        buttonPanel.add(btnEdit);

        btnSave.setText("SAVE CHANGES");
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });
        buttonPanel.add(btnSave);

        btnCancel.setText("CANCEL");
        btnCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelActionPerformed(evt);
            }
        });
        buttonPanel.add(btnCancel);

        btnClose.setText("CLOSE");
        btnClose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCloseActionPerformed(evt);
            }
        });
        buttonPanel.add(btnClose);

        profilePanel.add(buttonPanel, java.awt.BorderLayout.SOUTH);

        mainPanel.add(profilePanel, new java.awt.GridBagConstraints());

        add(mainPanel, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnUploadPhotoActionPerformed(java.awt.event.ActionEvent evt) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter("Image files", "jpg", "jpeg", "png", "gif"));
        
        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            String path = file.getAbsolutePath();
            
            ImageIcon icon = new ImageIcon(path);
            Image img = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
            lblProfileImage.setIcon(new ImageIcon(img));
            
            String sql = "UPDATE users SET ProfileImage = ? WHERE UserID = ?";
            if (db.updateRecord(sql, path, targetUserID)) {
                JOptionPane.showMessageDialog(this, "Profile picture updated!");
            }
        }
    }

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {
        setEditMode(true);
    }

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {
        String fullName = txtFullName.getText().trim();
        String email = txtEmail.getText().trim();
        String phone = txtPhone.getText().trim();
        
        if (fullName.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields");
            return;
        }
        
        String sql = "UPDATE users SET FullName = ?, Email = ?, PhoneNumber = ? WHERE UserID = ?";
        if (db.updateRecord(sql, fullName, email, phone, targetUserID)) {
            JOptionPane.showMessageDialog(this, "Profile updated successfully!");
            setEditMode(false);
        }
    }

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {
        cancelEdit();
    }

    private void btnCloseActionPerformed(java.awt.event.ActionEvent evt) {
        Window window = SwingUtilities.getWindowAncestor(this);
        if (window != null) {
            window.dispose();
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnClose;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnSave;
    private javax.swing.JButton btnUploadPhoto;
    private javax.swing.JPanel buttonPanel;
    private javax.swing.JPanel detailsPanel;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblFullName;
    private javax.swing.JLabel lblPhone;
    private javax.swing.JLabel lblProfileImage;
    private javax.swing.JLabel lblRoleBadge;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblUserID;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel photoPanel;
    private javax.swing.JPanel profilePanel;
    private javax.swing.JPanel rolePanel;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtFullName;
    private javax.swing.JTextField txtPhone;
    private javax.swing.JTextField txtUserID;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}