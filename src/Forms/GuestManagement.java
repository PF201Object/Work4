package Forms;

import Config.config;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;
import javax.swing.*;

public class GuestManagement extends javax.swing.JPanel {
    
    private config db = new config();
    private Color primaryColor = new Color(0, 102, 204);
    
    public GuestManagement() {
        initComponents();
        styleComponents();
        loadGuestData();
    }
    
    private void loadGuestData() {
        String sql = "SELECT GuestID, FirstName, LastName, Email, PhoneNumber, IdentityType, IdentityNumber FROM guests ORDER BY GuestID DESC";
        db.displayData(sql, tblGuests);
    }
    
    private void styleComponents() {
        setBackground(Color.WHITE);
        
        txtSearch.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        
        styleButton(btnAdd, new Color(0, 128, 0), Color.WHITE);
        styleButton(btnEdit, new Color(255, 140, 0), Color.WHITE);
        styleButton(btnDelete, Color.RED, Color.WHITE);
        styleButton(btnRefresh, new Color(100, 100, 100), Color.WHITE);
        styleButton(btnSearch, primaryColor, Color.WHITE);
        
        tblGuests.setRowHeight(30);
        tblGuests.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblGuests.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tblGuests.getTableHeader().setBackground(primaryColor);
        tblGuests.getTableHeader().setForeground(Color.WHITE);
        
        tblGuests.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int row = tblGuests.getSelectedRow();
                    if (row >= 0) {
                        showGuestDetails(row);
                    }
                }
            }
        });
    }
    
    private void showGuestDetails(int row) {
        int guestId = Integer.parseInt(tblGuests.getValueAt(row, 0).toString());
        String firstName = tblGuests.getValueAt(row, 1).toString();
        String lastName = tblGuests.getValueAt(row, 2).toString();
        String email = tblGuests.getValueAt(row, 3) != null ? tblGuests.getValueAt(row, 3).toString() : "N/A";
        String phone = tblGuests.getValueAt(row, 4) != null ? tblGuests.getValueAt(row, 4).toString() : "N/A";
        String idType = tblGuests.getValueAt(row, 5) != null ? tblGuests.getValueAt(row, 5).toString() : "N/A";
        String idNum = tblGuests.getValueAt(row, 6) != null ? tblGuests.getValueAt(row, 6).toString() : "N/A";
        
        JOptionPane.showMessageDialog(this,
            "╔════════════════════════════════╗\n" +
            "       GUEST DETAILS\n" +
            "╚════════════════════════════════╝\n\n" +
            "Guest ID: " + guestId + "\n" +
            "Name: " + firstName + " " + lastName + "\n" +
            "Email: " + email + "\n" +
            "Phone: " + phone + "\n" +
            "ID Type: " + idType + "\n" +
            "ID Number: " + idNum,
            "Guest Information",
            JOptionPane.INFORMATION_MESSAGE
        );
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
        btnRefresh = new javax.swing.JButton();
        scrollPane = new javax.swing.JScrollPane();
        tblGuests = new javax.swing.JTable();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setLayout(new java.awt.BorderLayout(10, 10));

        topPanel.setLayout(new java.awt.BorderLayout());

        searchPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 5));

        lblSearch.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblSearch.setText("Search Guest:");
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

        btnRefresh.setText("REFRESH");
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
            }
        });
        buttonPanel.add(btnRefresh);

        topPanel.add(buttonPanel, java.awt.BorderLayout.SOUTH);

        add(topPanel, java.awt.BorderLayout.NORTH);

        tblGuests.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Guest ID", "First Name", "Last Name", "Email", "Phone", "ID Type", "ID Number"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollPane.setViewportView(tblGuests);

        add(scrollPane, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {
        String keyword = txtSearch.getText().trim();
        String sql = "SELECT GuestID, FirstName, LastName, Email, PhoneNumber, IdentityType, IdentityNumber FROM guests WHERE FirstName LIKE ? OR LastName LIKE ? OR Email LIKE ? OR PhoneNumber LIKE ? ORDER BY GuestID DESC";
        db.displayData(sql, tblGuests, "%" + keyword + "%", "%" + keyword + "%", "%" + keyword + "%", "%" + keyword + "%");
    }

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {
        JDialog dialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), 
                                     "Add New Guest", true);
        dialog.setSize(400, 400);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JTextField txtFirstName = new JTextField(20);
        JTextField txtLastName = new JTextField(20);
        JTextField txtEmail = new JTextField(20);
        JTextField txtPhone = new JTextField(20);
        JComboBox<String> cmbIdType = new JComboBox<>(new String[]{"Passport", "Driver's License", "National ID", "Other"});
        JTextField txtIdNumber = new JTextField(20);
        
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("First Name:*"), gbc);
        gbc.gridx = 1;
        panel.add(txtFirstName, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Last Name:*"), gbc);
        gbc.gridx = 1;
        panel.add(txtLastName, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        panel.add(txtEmail, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        panel.add(txtPhone, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(new JLabel("ID Type:"), gbc);
        gbc.gridx = 1;
        panel.add(cmbIdType, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5;
        panel.add(new JLabel("ID Number:"), gbc);
        gbc.gridx = 1;
        panel.add(txtIdNumber, gbc);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton btnSave = new JButton("Save");
        JButton btnCancel = new JButton("Cancel");
        
        btnSave.setBackground(primaryColor);
        btnSave.setForeground(Color.WHITE);
        btnCancel.setBackground(Color.GRAY);
        btnCancel.setForeground(Color.WHITE);
        
        btnSave.addActionListener(e -> {
            String firstName = txtFirstName.getText().trim();
            String lastName = txtLastName.getText().trim();
            
            if (firstName.isEmpty() || lastName.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "First name and last name are required");
                return;
            }
            
            String sql = "INSERT INTO guests (FirstName, LastName, Email, PhoneNumber, IdentityType, IdentityNumber) VALUES (?, ?, ?, ?, ?, ?)";
            
            if (db.addRecord(sql, firstName, lastName, txtEmail.getText().trim(), txtPhone.getText().trim(), 
                            cmbIdType.getSelectedItem(), txtIdNumber.getText().trim())) {
                JOptionPane.showMessageDialog(dialog, "Guest added successfully!");
                dialog.dispose();
                loadGuestData();
            }
        });
        
        btnCancel.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(btnSave);
        buttonPanel.add(btnCancel);
        
        gbc.gridx = 0; gbc.gridy = 6;
        gbc.gridwidth = 2;
        panel.add(buttonPanel, gbc);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {
        int row = tblGuests.getSelectedRow();
        if (row >= 0) {
            int guestId = Integer.parseInt(tblGuests.getValueAt(row, 0).toString());
            String currentEmail = tblGuests.getValueAt(row, 3) != null ? tblGuests.getValueAt(row, 3).toString() : "";
            String currentPhone = tblGuests.getValueAt(row, 4) != null ? tblGuests.getValueAt(row, 4).toString() : "";
            
            String newEmail = JOptionPane.showInputDialog(this, "Enter new email:", currentEmail);
            if (newEmail != null) {
                String newPhone = JOptionPane.showInputDialog(this, "Enter new phone:", currentPhone);
                if (newPhone != null) {
                    String sql = "UPDATE guests SET Email = ?, PhoneNumber = ? WHERE GuestID = ?";
                    if (db.updateRecord(sql, newEmail, newPhone, guestId)) {
                        JOptionPane.showMessageDialog(this, "Guest updated successfully!");
                        loadGuestData();
                    }
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a guest to edit");
        }
    }

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {
    int row = tblGuests.getSelectedRow();
    if (row >= 0) {
        int guestId = Integer.parseInt(tblGuests.getValueAt(row, 0).toString());
        String name = tblGuests.getValueAt(row, 1) + " " + tblGuests.getValueAt(row, 2);
        
        // Check if guest has any active reservations (CheckedIn or Confirmed)
        String checkActiveSql = "SELECT COUNT(*) as count FROM reservations WHERE GuestID = ? AND ReservationStatus IN ('CheckedIn', 'Confirmed')";
        ResultSet rs = null;
        try {
            rs = db.getData(checkActiveSql, guestId);
            if (rs != null && rs.next()) {
                int activeCount = rs.getInt("count");
                if (activeCount > 0) {
                    JOptionPane.showMessageDialog(this, 
                        "Cannot delete guest with active reservations.\n" +
                        "Please complete or cancel reservations first.",
                        "Delete Error",
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Delete guest " + name + "?\n\n" +
            "Note: Their name will remain in transaction history.",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            String sql = "DELETE FROM guests WHERE GuestID = ?";
            if (db.deleteRecord(sql, guestId)) {
                JOptionPane.showMessageDialog(this, 
                    "Guest deleted successfully!\n" +
                    "Their information is archived and will still appear in transaction history.",
                    "Delete Successful",
                    JOptionPane.INFORMATION_MESSAGE);
                loadGuestData();
            }
        }
    }
}

private int showDeleteConfirmationDialog(String guestName, int completedCount) {
    JDialog confirmDialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), 
                                       "Confirm Delete", true);
    confirmDialog.setSize(400, 250);
    confirmDialog.setLocationRelativeTo(this);
    confirmDialog.setLayout(new BorderLayout());
    confirmDialog.setUndecorated(true);
    
    JPanel mainPanel = new JPanel(new BorderLayout());
    mainPanel.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(255, 69, 0), 2),
        BorderFactory.createEmptyBorder(15, 15, 15, 15)
    ));
    mainPanel.setBackground(Color.WHITE);
    
    // Header
    JPanel headerPanel = new JPanel();
    headerPanel.setBackground(new Color(255, 69, 0));
    headerPanel.setPreferredSize(new Dimension(400, 50));
    headerPanel.setLayout(new BorderLayout());
    
    JLabel titleLabel = new JLabel("Delete Guest");
    titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
    titleLabel.setForeground(Color.WHITE);
    titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
    headerPanel.add(titleLabel, BorderLayout.CENTER);
    
    // Message
    JPanel messagePanel = new JPanel();
    messagePanel.setLayout(new BoxLayout(messagePanel, BoxLayout.Y_AXIS));
    messagePanel.setBackground(Color.WHITE);
    messagePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
    
    JLabel messageLabel1 = new JLabel("Are you sure you want to delete this guest?");
    messageLabel1.setFont(new Font("Segoe UI", Font.BOLD, 14));
    messageLabel1.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    JLabel messageLabel2 = new JLabel("Guest: " + guestName);
    messageLabel2.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    messageLabel2.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    JLabel messageLabel3 = new JLabel(" ");
    messageLabel3.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    JLabel warningLabel = new JLabel("This action cannot be undone!");
    warningLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
    warningLabel.setForeground(new Color(255, 69, 0));
    warningLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    messagePanel.add(messageLabel1);
    messagePanel.add(Box.createRigidArea(new Dimension(0, 10)));
    messagePanel.add(messageLabel2);
    
    if (completedCount > 0) {
        JLabel historyLabel = new JLabel("This guest has " + completedCount + " completed reservation(s) in history.");
        historyLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        historyLabel.setForeground(new Color(100, 100, 100));
        historyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        messagePanel.add(Box.createRigidArea(new Dimension(0, 5)));
        messagePanel.add(historyLabel);
    }
    
    messagePanel.add(Box.createRigidArea(new Dimension(0, 10)));
    messagePanel.add(warningLabel);
    
    // Buttons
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
      
    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {
        loadGuestData();
        txtSearch.setText("");
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnSearch;
    private javax.swing.JPanel buttonPanel;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JPanel searchPanel;
    private javax.swing.JTable tblGuests;
    private javax.swing.JPanel topPanel;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}