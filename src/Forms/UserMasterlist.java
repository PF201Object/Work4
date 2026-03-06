package Forms;

import Config.Session;
import Config.config;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class UserMasterlist extends javax.swing.JPanel {
    
    private config db = new config();
    private Color primaryColor = new Color(0, 102, 204);
    
    public UserMasterlist() {
        initComponents();
        styleComponents();
        loadUserData();
    }
    
    private void loadUserData() {
        String sql = "SELECT UserID, Username, FullName, Role, Email, PhoneNumber, " +
                    "CASE WHEN IsActive = 1 THEN 'Active' ELSE 'Inactive' END as Status, " +
                    "LastLogin FROM users ORDER BY UserID";
        db.displayData(sql, tblUsers);
    }
    
    private void styleComponents() {
        setBackground(Color.WHITE);
        
        txtSearch.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        
        styleButton(btnAdd, new Color(0, 128, 0), Color.WHITE);
        styleButton(btnEdit, new Color(255, 140, 0), Color.WHITE);
        styleButton(btnDelete, new Color(153,0,0), Color.WHITE);
        styleButton(btnDeactivate, Color.RED, Color.WHITE);
        styleButton(btnActivate, new Color(0, 100, 0), Color.WHITE);
        styleButton(btnRefresh, new Color(100, 100, 100), Color.WHITE);
        styleButton(btnSearch, primaryColor, Color.WHITE);
        
        tblUsers.setRowHeight(30);
        tblUsers.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblUsers.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tblUsers.getTableHeader().setBackground(primaryColor);
        tblUsers.getTableHeader().setForeground(Color.WHITE);
        
        tblUsers.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int row = tblUsers.getSelectedRow();
                    if (row >= 0) {
                        int userId = Integer.parseInt(tblUsers.getValueAt(row, 0).toString());
                        showUserProfile(userId);
                    }
                }
            }
        });
    }
    
    private void showUserProfile(int userId) {
        JFrame profileFrame = new JFrame("User Profile");
        profileFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        profileFrame.setSize(900, 500);
        profileFrame.setLocationRelativeTo(SwingUtilities.getWindowAncestor(this));
        
        UserProfilePanel profilePanel = new UserProfilePanel(userId);
        profileFrame.add(profilePanel);
        profileFrame.setVisible(true);
    }
    
    private void styleButton(JButton button, Color bgColor, Color fgColor) {
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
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
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        topPanel = new javax.swing.JPanel();
        searchPanel = new javax.swing.JPanel();
        lblSearch = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        buttonPanel = new javax.swing.JPanel();
        btnAdd = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnActivate = new javax.swing.JButton();
        btnDeactivate = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        scrollPane = new javax.swing.JScrollPane();
        tblUsers = new javax.swing.JTable();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setLayout(new java.awt.BorderLayout(10, 10));

        topPanel.setLayout(new java.awt.BorderLayout());

        searchPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 5));

        lblSearch.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblSearch.setText("Search:");
        searchPanel.add(lblSearch);

        txtSearch.setPreferredSize(new java.awt.Dimension(300, 35));
        searchPanel.add(txtSearch);

        btnSearch.setText("Search");
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });
        searchPanel.add(btnSearch);

        topPanel.add(searchPanel, java.awt.BorderLayout.CENTER);

        buttonPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 5));

        btnAdd.setText("ADD");
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });
        buttonPanel.add(btnAdd);

        btnEdit.setText("EDIT");
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditActionPerformed(evt);
            }
        });
        buttonPanel.add(btnEdit);

        btnDelete.setText("DELETE");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });
        buttonPanel.add(btnDelete);

        btnActivate.setText("ACTIVATE");
        btnActivate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActivateActionPerformed(evt);
            }
        });
        buttonPanel.add(btnActivate);

        btnDeactivate.setText("DEACTIVATE");
        btnDeactivate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeactivateActionPerformed(evt);
            }
        });
        buttonPanel.add(btnDeactivate);

        btnRefresh.setText("REFRESH");
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
            }
        });
        buttonPanel.add(btnRefresh);

        topPanel.add(buttonPanel, java.awt.BorderLayout.SOUTH);

        add(topPanel, java.awt.BorderLayout.NORTH);

        tblUsers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "UserID", "Username", "Full Name", "Role", "Email", "Phone", "Status", "Last Login"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollPane.setViewportView(tblUsers);

        add(scrollPane, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
  int row = tblUsers.getSelectedRow();
    if (row >= 0) {
        int userId = Integer.parseInt(tblUsers.getValueAt(row, 0).toString());
        String username = tblUsers.getValueAt(row, 1).toString();
        String fullName = tblUsers.getValueAt(row, 2).toString();
        
        // Check if trying to delete own account
        if (userId == Session.getUserID()) {
            JOptionPane.showMessageDialog(this, 
                "You cannot delete your own account", 
                "Delete Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Check if user has any active (non-completed) reservations
        String checkActiveReservationsSql = "SELECT COUNT(*) as count FROM reservations WHERE UserID = ? AND ReservationStatus IN ('Confirmed', 'CheckedIn')";
        
        try {
            ResultSet rs = db.getData(checkActiveReservationsSql, userId);
            if (rs != null && rs.next()) {
                int activeCount = rs.getInt("count");
                if (activeCount > 0) {
                    JOptionPane.showMessageDialog(this, 
                        "Cannot delete user because they have " + activeCount + " active reservation(s).\n" +
                        "Please complete or cancel these reservations first.",
                        "Delete Error",
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            
            // Check for any reservations (including completed) - for reference
            String checkAllReservationsSql = "SELECT COUNT(*) as count FROM reservations WHERE UserID = ?";
            rs = db.getData(checkAllReservationsSql, userId);
            int totalReservations = 0;
            if (rs != null && rs.next()) {
                totalReservations = rs.getInt("count");
            }
            
            // Check for transactions
            String checkTransactionsSql = "SELECT COUNT(*) as count FROM transactions WHERE UserID = ?";
            rs = db.getData(checkTransactionsSql, userId);
            int transactionCount = 0;
            if (rs != null && rs.next()) {
                transactionCount = rs.getInt("count");
            }
            
            // Build warning message
            String warningMessage = "Are you sure you want to delete this user?\n\n" +
                "Username: " + username + "\n" +
                "Name: " + fullName + "\n\n";
            
            if (totalReservations > 0) {
                warningMessage += "Note: This user has " + totalReservations + " completed reservation(s) in history.\n" +
                                 "These records will remain in the database.\n\n";
            }
            
            if (transactionCount > 0) {
                warningMessage += "Note: This user has processed " + transactionCount + " transaction(s) in history.\n" +
                                 "These records will remain in the database.\n\n";
            }
            
            warningMessage += "This action cannot be undone!";
            
            int confirm = showDeleteConfirmationDialog(username, fullName, warningMessage);
            
            if (confirm == JOptionPane.YES_OPTION) {
                String sql = "DELETE FROM users WHERE UserID = ?";
                if (db.deleteRecord(sql, userId)) {
                    JOptionPane.showMessageDialog(this, 
                        "User '" + username + "' has been deleted successfully!\n" +
                        "All historical records remain in the database.",
                        "Delete Successful", 
                        JOptionPane.INFORMATION_MESSAGE);
                    loadUserData();
                } else {
                    JOptionPane.showMessageDialog(this, 
                        "Failed to delete user. Please try again.", 
                        "Delete Error", 
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Error checking user records.", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    } else {
        JOptionPane.showMessageDialog(this, 
            "Please select a user to delete", 
            "No Selection", 
            JOptionPane.WARNING_MESSAGE);
    }
    }//GEN-LAST:event_btnDeleteActionPerformed
    
    private int showDeleteConfirmationDialog(String username, String fullName, String customMessage) {
    JDialog confirmDialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), 
                                       "Confirm Delete", true);
    confirmDialog.setSize(450, 300);
    confirmDialog.setLocationRelativeTo(this);
    confirmDialog.setLayout(new BorderLayout());
    confirmDialog.setUndecorated(true);
    
    JPanel mainPanel = new JPanel(new BorderLayout());
    mainPanel.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(255, 69, 0), 2),
        BorderFactory.createEmptyBorder(15, 15, 15, 15)
    ));
    mainPanel.setBackground(Color.WHITE);
    
    // Header with red background
    JPanel headerPanel = new JPanel();
    headerPanel.setBackground(new Color(255, 69, 0));
    headerPanel.setPreferredSize(new Dimension(450, 50));
    headerPanel.setLayout(new BorderLayout());
    
    JLabel titleLabel = new JLabel("Delete User");
    titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
    titleLabel.setForeground(Color.WHITE);
    titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
    headerPanel.add(titleLabel, BorderLayout.CENTER);
    
    // Message Panel
    JPanel messagePanel = new JPanel();
    messagePanel.setLayout(new BoxLayout(messagePanel, BoxLayout.Y_AXIS));
    messagePanel.setBackground(Color.WHITE);
    messagePanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));
    
    JTextArea messageArea = new JTextArea(customMessage);
    messageArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    messageArea.setEditable(false);
    messageArea.setBackground(Color.WHITE);
    messageArea.setLineWrap(true);
    messageArea.setWrapStyleWord(true);
    messageArea.setBorder(null);
    
    messagePanel.add(messageArea);
    
    // Button Panel
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
    buttonPanel.setBackground(Color.WHITE);
    buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
    
    JButton btnDelete = new JButton("DELETE");
    JButton btnCancel = new JButton("CANCEL");
    
    // Style Delete button
    btnDelete.setBackground(new Color(255, 69, 0));
    btnDelete.setForeground(Color.WHITE);
    btnDelete.setFont(new Font("Segoe UI", Font.BOLD, 14));
    btnDelete.setFocusPainted(false);
    btnDelete.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
    btnDelete.setCursor(new Cursor(Cursor.HAND_CURSOR));
    
    // Style Cancel button
    btnCancel.setBackground(new Color(128, 128, 128));
    btnCancel.setForeground(Color.WHITE);
    btnCancel.setFont(new Font("Segoe UI", Font.BOLD, 14));
    btnCancel.setFocusPainted(false);
    btnCancel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
    btnCancel.setCursor(new Cursor(Cursor.HAND_CURSOR));
    
    // Hover effects
    btnDelete.addMouseListener(new MouseAdapter() {
        @Override
        public void mouseEntered(MouseEvent e) {
            btnDelete.setBackground(new Color(255, 99, 71));
        }
        @Override
        public void mouseExited(MouseEvent e) {
            btnDelete.setBackground(new Color(255, 69, 0));
        }
    });
    
    btnCancel.addMouseListener(new MouseAdapter() {
        @Override
        public void mouseEntered(MouseEvent e) {
            btnCancel.setBackground(new Color(148, 148, 148));
        }
        @Override
        public void mouseExited(MouseEvent e) {
            btnCancel.setBackground(new Color(128, 128, 128));
        }
    });
    
    final int[] result = new int[]{JOptionPane.NO_OPTION};
    
    btnDelete.addActionListener(e -> {
        result[0] = JOptionPane.YES_OPTION;
        confirmDialog.dispose();
    });
    
    btnCancel.addActionListener(e -> {
        result[0] = JOptionPane.NO_OPTION;
        confirmDialog.dispose();
    });
    
    buttonPanel.add(btnDelete);
    buttonPanel.add(btnCancel);
    
    mainPanel.add(headerPanel, BorderLayout.NORTH);
    mainPanel.add(messagePanel, BorderLayout.CENTER);
    mainPanel.add(buttonPanel, BorderLayout.SOUTH);
    
    confirmDialog.add(mainPanel);
    confirmDialog.setVisible(true);
    
    return result[0];
}
    
    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {
        String keyword = txtSearch.getText().trim();
        String sql = "SELECT UserID, Username, FullName, Role, Email, PhoneNumber, " +
                    "CASE WHEN IsActive = 1 THEN 'Active' ELSE 'Inactive' END as Status, " +
                    "LastLogin FROM users WHERE FullName LIKE ? OR Username LIKE ? ORDER BY UserID";
        db.displayData(sql, tblUsers, "%" + keyword + "%", "%" + keyword + "%");
    }

private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {
    showAddUserDialog();
}

private void showAddUserDialog() {
    JDialog dialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), 
                                 "Add New User", true);
    dialog.setSize(500, 650);
    dialog.setLocationRelativeTo(this);
    dialog.setLayout(new BorderLayout());
    dialog.setResizable(false);
    
    // Header Panel
    JPanel headerPanel = new JPanel();
    headerPanel.setBackground(new Color(0, 102, 204));
    headerPanel.setPreferredSize(new Dimension(500, 70));
    headerPanel.setLayout(new BorderLayout());
    
    JLabel headerLabel = new JLabel("Add New User");
    headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
    headerLabel.setForeground(Color.WHITE);
    headerLabel.setHorizontalAlignment(SwingConstants.CENTER);
    headerPanel.add(headerLabel, BorderLayout.CENTER);
    
    // Form Panel
    JPanel formPanel = new JPanel(new GridBagLayout());
    formPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 20, 30));
    formPanel.setBackground(Color.WHITE);
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(8, 10, 8, 10);
    gbc.fill = GridBagConstraints.HORIZONTAL;
    
    // Username Field
    JLabel lblUsername = new JLabel("Username:*");
    lblUsername.setFont(new Font("Segoe UI", Font.BOLD, 14));
    lblUsername.setForeground(new Color(60, 60, 60));
    gbc.gridx = 0;
    gbc.gridy = 0;
    gbc.gridwidth = 1;
    gbc.weightx = 0.3;
    formPanel.add(lblUsername, gbc);
    
    JTextField txtUsername = new JTextField(20);
    txtUsername.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    txtUsername.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(180, 180, 180)),
        BorderFactory.createEmptyBorder(8, 12, 8, 12)
    ));
    gbc.gridx = 1;
    gbc.gridy = 0;
    gbc.gridwidth = 2;
    gbc.weightx = 0.7;
    formPanel.add(txtUsername, gbc);
    
    // Full Name Field
    JLabel lblFullName = new JLabel("Full Name:*");
    lblFullName.setFont(new Font("Segoe UI", Font.BOLD, 14));
    lblFullName.setForeground(new Color(60, 60, 60));
    gbc.gridx = 0;
    gbc.gridy = 1;
    gbc.gridwidth = 1;
    formPanel.add(lblFullName, gbc);
    
    JTextField txtFullName = new JTextField(20);
    txtFullName.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    txtFullName.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(180, 180, 180)),
        BorderFactory.createEmptyBorder(8, 12, 8, 12)
    ));
    gbc.gridx = 1;
    gbc.gridy = 1;
    gbc.gridwidth = 2;
    formPanel.add(txtFullName, gbc);
    
    // Email Field
    JLabel lblEmail = new JLabel("Email:*");
    lblEmail.setFont(new Font("Segoe UI", Font.BOLD, 14));
    lblEmail.setForeground(new Color(60, 60, 60));
    gbc.gridx = 0;
    gbc.gridy = 2;
    gbc.gridwidth = 1;
    formPanel.add(lblEmail, gbc);
    
    JTextField txtEmail = new JTextField(20);
    txtEmail.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    txtEmail.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(180, 180, 180)),
        BorderFactory.createEmptyBorder(8, 12, 8, 12)
    ));
    gbc.gridx = 1;
    gbc.gridy = 2;
    gbc.gridwidth = 2;
    formPanel.add(txtEmail, gbc);
    
    // Phone Field
    JLabel lblPhone = new JLabel("Phone:*");
    lblPhone.setFont(new Font("Segoe UI", Font.BOLD, 14));
    lblPhone.setForeground(new Color(60, 60, 60));
    gbc.gridx = 0;
    gbc.gridy = 3;
    gbc.gridwidth = 1;
    formPanel.add(lblPhone, gbc);
    
    JTextField txtPhone = new JTextField(20);
    txtPhone.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    txtPhone.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(180, 180, 180)),
        BorderFactory.createEmptyBorder(8, 12, 8, 12)
    ));
    gbc.gridx = 1;
    gbc.gridy = 3;
    gbc.gridwidth = 2;
    formPanel.add(txtPhone, gbc);
    
    // Password Field
    JLabel lblPassword = new JLabel("Password:*");
    lblPassword.setFont(new Font("Segoe UI", Font.BOLD, 14));
    lblPassword.setForeground(new Color(60, 60, 60));
    gbc.gridx = 0;
    gbc.gridy = 4;
    gbc.gridwidth = 1;
    formPanel.add(lblPassword, gbc);
    
    JPasswordField txtPassword = new JPasswordField(20);
    txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    txtPassword.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(180, 180, 180)),
        BorderFactory.createEmptyBorder(8, 12, 8, 12)
    ));
    gbc.gridx = 1;
    gbc.gridy = 4;
    gbc.gridwidth = 2;
    formPanel.add(txtPassword, gbc);
    
    // Confirm Password Field
    JLabel lblConfirmPassword = new JLabel("Confirm Password:*");
    lblConfirmPassword.setFont(new Font("Segoe UI", Font.BOLD, 14));
    lblConfirmPassword.setForeground(new Color(60, 60, 60));
    gbc.gridx = 0;
    gbc.gridy = 5;
    gbc.gridwidth = 1;
    formPanel.add(lblConfirmPassword, gbc);
    
    JPasswordField txtConfirmPassword = new JPasswordField(20);
    txtConfirmPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    txtConfirmPassword.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(180, 180, 180)),
        BorderFactory.createEmptyBorder(8, 12, 8, 12)
    ));
    gbc.gridx = 1;
    gbc.gridy = 5;
    gbc.gridwidth = 2;
    formPanel.add(txtConfirmPassword, gbc);
    
    // Role Field
    JLabel lblRole = new JLabel("Role:*");
    lblRole.setFont(new Font("Segoe UI", Font.BOLD, 14));
    lblRole.setForeground(new Color(60, 60, 60));
    gbc.gridx = 0;
    gbc.gridy = 6;
    gbc.gridwidth = 1;
    formPanel.add(lblRole, gbc);
    
    JComboBox<String> cmbRole = new JComboBox<>(new String[]{"Staff", "Admin"});
    cmbRole.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    cmbRole.setBackground(Color.WHITE);
    cmbRole.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180)));
    cmbRole.setPreferredSize(new Dimension(200, 40));
    gbc.gridx = 1;
    gbc.gridy = 6;
    gbc.gridwidth = 2;
    formPanel.add(cmbRole, gbc);
    
    // Required fields note
    JLabel lblRequired = new JLabel("* Required fields");
    lblRequired.setFont(new Font("Segoe UI", Font.ITALIC, 11));
    lblRequired.setForeground(new Color(150, 150, 150));
    gbc.gridx = 0;
    gbc.gridy = 7;
    gbc.gridwidth = 3;
    gbc.insets = new Insets(15, 10, 5, 10);
    formPanel.add(lblRequired, gbc);
    
    // Button Panel
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
    buttonPanel.setBackground(Color.WHITE);
    buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
    
    JButton btnCreate = new JButton("CREATE USER");
    JButton btnCancel = new JButton("CANCEL");
    
    // Style Create Button
    btnCreate.setBackground(new Color(0, 128, 0));
    btnCreate.setForeground(Color.WHITE);
    btnCreate.setFont(new Font("Segoe UI", Font.BOLD, 14));
    btnCreate.setFocusPainted(false);
    btnCreate.setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30));
    btnCreate.setCursor(new Cursor(Cursor.HAND_CURSOR));
    
    // Style Cancel Button
    btnCancel.setBackground(new Color(128, 128, 128));
    btnCancel.setForeground(Color.WHITE);
    btnCancel.setFont(new Font("Segoe UI", Font.BOLD, 14));
    btnCancel.setFocusPainted(false);
    btnCancel.setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30));
    btnCancel.setCursor(new Cursor(Cursor.HAND_CURSOR));
    
    // Hover Effects
    btnCreate.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent e) {
            btnCreate.setBackground(new Color(0, 148, 0));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent e) {
            btnCreate.setBackground(new Color(0, 128, 0));
        }
    });
    
    btnCancel.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent e) {
            btnCancel.setBackground(new Color(148, 148, 148));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent e) {
            btnCancel.setBackground(new Color(128, 128, 128));
        }
    });
    
    // Action Listeners
    btnCreate.addActionListener(e -> {
        String username = txtUsername.getText().trim();
        String fullName = txtFullName.getText().trim();
        String email = txtEmail.getText().trim();
        String phone = txtPhone.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();
        String confirmPassword = new String(txtConfirmPassword.getPassword()).trim();
        String role = (String) cmbRole.getSelectedItem();
        
        // Validate required fields
        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(dialog, "Username is required", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtUsername.requestFocus();
            return;
        }
        if (fullName.isEmpty()) {
            JOptionPane.showMessageDialog(dialog, "Full name is required", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtFullName.requestFocus();
            return;
        }
        if (email.isEmpty()) {
            JOptionPane.showMessageDialog(dialog, "Email is required", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtEmail.requestFocus();
            return;
        }
        if (phone.isEmpty()) {
            JOptionPane.showMessageDialog(dialog, "Phone number is required", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtPhone.requestFocus();
            return;
        }
        if (password.isEmpty()) {
            JOptionPane.showMessageDialog(dialog, "Password is required", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtPassword.requestFocus();
            return;
        }
        if (confirmPassword.isEmpty()) {
            JOptionPane.showMessageDialog(dialog, "Please confirm your password", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtConfirmPassword.requestFocus();
            return;
        }
        
        // Validate email format
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            JOptionPane.showMessageDialog(dialog, "Please enter a valid email address", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtEmail.requestFocus();
            return;
        }
        
        // Validate phone number (Philippine format)
        if (!phone.matches("^09\\d{9}$")) {
            JOptionPane.showMessageDialog(dialog, 
                "Please enter a valid Philippine mobile number\n(11 digits starting with 09)", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            txtPhone.requestFocus();
            return;
        }
        
        // Validate password length
        if (password.length() < 8) {
            JOptionPane.showMessageDialog(dialog, "Password must be at least 8 characters long", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtPassword.requestFocus();
            return;
        }
        
        // Validate password match
        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(dialog, "Passwords do not match", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtConfirmPassword.requestFocus();
            return;
        }
        
        // Check for duplicate username/email
        String checkSql = "SELECT 1 FROM users WHERE Username = ? OR Email = ?";
        if (db.isDuplicate(checkSql, username, email)) {
            JOptionPane.showMessageDialog(dialog, "Username or Email already exists", "Duplicate Entry", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Hash the password
        String hashedPassword = hashPassword(password);
        
        // Insert user with IsActive = 1
        String sql = "INSERT INTO users (Username, PasswordHash, FullName, Role, Email, PhoneNumber, IsActive) VALUES (?, ?, ?, ?, ?, ?, 1)";
        if (db.addRecord(sql, username, hashedPassword, fullName, role, email, phone)) {
            JOptionPane.showMessageDialog(dialog, 
                "User added successfully!", 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE);
            dialog.dispose();
            loadUserData(); // Refresh the table
        } else {
            JOptionPane.showMessageDialog(dialog, 
                "Failed to add user. Please try again.", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    });
    
    btnCancel.addActionListener(e -> dialog.dispose());
    
    buttonPanel.add(btnCreate);
    buttonPanel.add(btnCancel);
    
    // Add all panels to dialog
    dialog.add(headerPanel, BorderLayout.NORTH);
    dialog.add(formPanel, BorderLayout.CENTER);
    dialog.add(buttonPanel, BorderLayout.SOUTH);
    
    
    dialog.setVisible(true);
}

// Add this helper method for password hashing (if not already present)
private String hashPassword(String password) {
    try {
        java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(password.getBytes());
        StringBuilder hexString = new StringBuilder();
        
        for (byte b : hash) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) hexString.append('0');
            hexString.append(hex);
        }
        
        return hexString.toString();
    } catch (java.security.NoSuchAlgorithmException e) {
        e.printStackTrace();
        return password;
    }
}

private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {
    int row = tblUsers.getSelectedRow();
    if (row >= 0) {
        int userId = Integer.parseInt(tblUsers.getValueAt(row, 0).toString());
        String currentFullName = tblUsers.getValueAt(row, 2).toString();
        String currentEmail = tblUsers.getValueAt(row, 4).toString();
        String currentPhone = tblUsers.getValueAt(row, 5).toString();
        
        showEditUserDialog(userId, currentFullName, currentEmail, currentPhone);
    } else {
        JOptionPane.showMessageDialog(this, "Please select a user to edit");
    }
}

private void showEditUserDialog(int userId, String currentName, String currentEmail, String currentPhone) {
    JDialog dialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), 
                                 "Edit User", true);
    dialog.setSize(450, 350);
    dialog.setLocationRelativeTo(this);
    dialog.setLayout(new BorderLayout());
    dialog.setResizable(false);
    
    // Header Panel
    JPanel headerPanel = new JPanel();
    headerPanel.setBackground(new Color(0, 102, 204));
    headerPanel.setPreferredSize(new Dimension(450, 40));
    headerPanel.setLayout(new BorderLayout());
    
    JLabel headerLabel = new JLabel("Edit User Information");
    headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
    headerLabel.setForeground(Color.WHITE);
    headerLabel.setHorizontalAlignment(SwingConstants.CENTER);
    headerPanel.add(headerLabel, BorderLayout.CENTER);
    
    // Form Panel
    JPanel formPanel = new JPanel(new GridBagLayout());
    formPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 20, 30));
    formPanel.setBackground(Color.WHITE);
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(10, 10, 10, 10);
    gbc.fill = GridBagConstraints.HORIZONTAL;
    
    // Full Name Field
    JLabel lblName = new JLabel("Full Name:");
    lblName.setFont(new Font("Segoe UI", Font.BOLD, 14));
    lblName.setForeground(new Color(60, 60, 60));
    gbc.gridx = 0;
    gbc.gridy = 0;
    gbc.gridwidth = 1;
    gbc.weightx = 0.3;
    formPanel.add(lblName, gbc);
    
    JTextField txtName = new JTextField(currentName, 20);
    txtName.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    txtName.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(180, 180, 180)),
        BorderFactory.createEmptyBorder(8, 12, 8, 12)
    ));
    gbc.gridx = 1;
    gbc.gridy = 0;
    gbc.gridwidth = 2;
    gbc.weightx = 0.7;
    formPanel.add(txtName, gbc);
    
    // Email Field
    JLabel lblEmail = new JLabel("Email:");
    lblEmail.setFont(new Font("Segoe UI", Font.BOLD, 14));
    lblEmail.setForeground(new Color(60, 60, 60));
    gbc.gridx = 0;
    gbc.gridy = 1;
    gbc.gridwidth = 1;
    gbc.weightx = 0.3;
    formPanel.add(lblEmail, gbc);
    
    JTextField txtEmail = new JTextField(currentEmail, 20);
    txtEmail.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    txtEmail.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(180, 180, 180)),
        BorderFactory.createEmptyBorder(8, 12, 8, 12)
    ));
    gbc.gridx = 1;
    gbc.gridy = 1;
    gbc.gridwidth = 2;
    gbc.weightx = 0.7;
    formPanel.add(txtEmail, gbc);
    
    // Phone Field
    JLabel lblPhone = new JLabel("Phone:");
    lblPhone.setFont(new Font("Segoe UI", Font.BOLD, 14));
    lblPhone.setForeground(new Color(60, 60, 60));
    gbc.gridx = 0;
    gbc.gridy = 2;
    gbc.gridwidth = 1;
    gbc.weightx = 0.3;
    formPanel.add(lblPhone, gbc);
    
    JTextField txtPhone = new JTextField(currentPhone, 20);
    txtPhone.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    txtPhone.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(180, 180, 180)),
        BorderFactory.createEmptyBorder(8, 12, 8, 12)
    ));
    gbc.gridx = 1;
    gbc.gridy = 2;
    gbc.gridwidth = 2;
    gbc.weightx = 0.7;
    formPanel.add(txtPhone, gbc);
    
    // User ID (hidden but shown for reference)
    JLabel lblUserId = new JLabel("User ID: " + userId);
    lblUserId.setFont(new Font("Segoe UI", Font.ITALIC, 12));
    lblUserId.setForeground(new Color(150, 150, 150));
    gbc.gridx = 0;
    gbc.gridy = 3;
    gbc.gridwidth = 3;
    gbc.weightx = 1.0;
    gbc.insets = new Insets(20, 10, 5, 10);
    formPanel.add(lblUserId, gbc);
    
    // Button Panel
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
    buttonPanel.setBackground(Color.WHITE);
    buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
    
    JButton btnUpdate = new JButton("UPDATE");
    JButton btnCancel = new JButton("CANCEL");
    
    // Style Update Button
    btnUpdate.setBackground(new Color(0, 102, 204));
    btnUpdate.setForeground(Color.WHITE);
    btnUpdate.setFont(new Font("Segoe UI", Font.BOLD, 14));
    btnUpdate.setFocusPainted(false);
    btnUpdate.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
    btnUpdate.setCursor(new Cursor(Cursor.HAND_CURSOR));
    
    // Style Cancel Button
    btnCancel.setBackground(new Color(128, 128, 128));
    btnCancel.setForeground(Color.WHITE);
    btnCancel.setFont(new Font("Segoe UI", Font.BOLD, 14));
    btnCancel.setFocusPainted(false);
    btnCancel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
    btnCancel.setCursor(new Cursor(Cursor.HAND_CURSOR));
    
    // Hover Effects
    btnUpdate.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent e) {
            btnUpdate.setBackground(new Color(0, 122, 224));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent e) {
            btnUpdate.setBackground(new Color(0, 102, 204));
        }
    });
    
    btnCancel.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent e) {
            btnCancel.setBackground(new Color(148, 148, 148));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent e) {
            btnCancel.setBackground(new Color(128, 128, 128));
        }
    });
    
    // Action Listeners
    btnUpdate.addActionListener(e -> {
        String newName = txtName.getText().trim();
        String newEmail = txtEmail.getText().trim();
        String newPhone = txtPhone.getText().trim();
        
        // Validate inputs
        if (newName.isEmpty()) {
            JOptionPane.showMessageDialog(dialog, "Full name cannot be empty", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtName.requestFocus();
            return;
        }
        
        if (newEmail.isEmpty()) {
            JOptionPane.showMessageDialog(dialog, "Email cannot be empty", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtEmail.requestFocus();
            return;
        }
        
        if (!newEmail.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            JOptionPane.showMessageDialog(dialog, "Please enter a valid email address", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtEmail.requestFocus();
            return;
        }
        
        if (newPhone.isEmpty()) {
            JOptionPane.showMessageDialog(dialog, "Phone number cannot be empty", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtPhone.requestFocus();
            return;
        }
        
        // Update database
        String sql = "UPDATE users SET FullName = ?, Email = ?, PhoneNumber = ? WHERE UserID = ?";
        if (db.updateRecord(sql, newName, newEmail, newPhone, userId)) {
            JOptionPane.showMessageDialog(dialog, 
                "User information updated successfully!", 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE);
            dialog.dispose();
            loadUserData(); // Refresh the table
        } else {
            JOptionPane.showMessageDialog(dialog, 
                "Failed to update user information", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    });
    
    btnCancel.addActionListener(e -> dialog.dispose());
    
    buttonPanel.add(btnUpdate);
    buttonPanel.add(btnCancel);
    
    // Add all panels to dialog
    dialog.add(headerPanel, BorderLayout.NORTH);
    dialog.add(formPanel, BorderLayout.CENTER);
    dialog.add(buttonPanel, BorderLayout.SOUTH);
    
    dialog.setVisible(true);
}

    private void btnActivateActionPerformed(java.awt.event.ActionEvent evt) {
        int row = tblUsers.getSelectedRow();
        if (row >= 0) {
            int userId = Integer.parseInt(tblUsers.getValueAt(row, 0).toString());
            String username = tblUsers.getValueAt(row, 1).toString();
            
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Activate user " + username + "?", "Confirm", JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                String sql = "UPDATE users SET IsActive = 1 WHERE UserID = ?";
                if (db.updateRecord(sql, userId)) {
                    JOptionPane.showMessageDialog(this, "User activated successfully");
                    loadUserData();
                }
            }
        }
    }

    private void btnDeactivateActionPerformed(java.awt.event.ActionEvent evt) {
        int row = tblUsers.getSelectedRow();
        if (row >= 0) {
            int userId = Integer.parseInt(tblUsers.getValueAt(row, 0).toString());
            String username = tblUsers.getValueAt(row, 1).toString();
            
            if (userId == Session.getUserID()) {
                JOptionPane.showMessageDialog(this, "You cannot deactivate your own account");
                return;
            }
            
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Deactivate user " + username + "?", "Confirm", JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                String sql = "UPDATE users SET IsActive = 0 WHERE UserID = ?";
                if (db.updateRecord(sql, userId)) {
                    JOptionPane.showMessageDialog(this, "User deactivated successfully");
                    loadUserData();
                }
            }
        }
    }

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {
        loadUserData();
        txtSearch.setText("");
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActivate;
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnDeactivate;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnSearch;
    private javax.swing.JPanel buttonPanel;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JPanel searchPanel;
    private javax.swing.JTable tblUsers;
    private javax.swing.JPanel topPanel;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}