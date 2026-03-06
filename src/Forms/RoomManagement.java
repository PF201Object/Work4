package Forms;

import Config.config;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;
import javax.swing.*;

public class RoomManagement extends javax.swing.JPanel {
    
    private config db = new config();
    private Color primaryColor = new Color(0, 102, 204);
    private Color successColor = new Color(0, 128, 0);
    private Color warningColor = new Color(255, 140, 0);
    private Color dangerColor = new Color(255, 69, 0);
    private Color infoColor = new Color(0, 153, 204);
    
    public RoomManagement() {
        initComponents();
        styleComponents();
        loadRoomData();
    }
    
    private void loadRoomData() {
        String sql = "SELECT RoomID, RoomNumber, Category, Price, Description, Status FROM rooms ORDER BY RoomNumber";
        db.displayData(sql, tblRooms);
    }
    
    private void styleComponents() {
        setBackground(Color.WHITE);
        
        txtSearch.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        
        styleButton(btnAdd, successColor, Color.WHITE);
        styleButton(btnEdit, warningColor, Color.WHITE);
        styleButton(btnDelete, dangerColor, Color.WHITE);
        styleButton(btnRefresh, new Color(100, 100, 100), Color.WHITE);
        styleButton(btnSearch, primaryColor, Color.WHITE);
        
        tblRooms.setRowHeight(30);
        tblRooms.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblRooms.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tblRooms.getTableHeader().setBackground(primaryColor);
        tblRooms.getTableHeader().setForeground(Color.WHITE);
        
        tblRooms.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int row = tblRooms.getSelectedRow();
                    if (row >= 0) {
                        showRoomDetails(row);
                    }
                }
            }
        });
    }
    
    private void showRoomDetails(int row) {
        int roomId = Integer.parseInt(tblRooms.getValueAt(row, 0).toString());
        String roomNumber = tblRooms.getValueAt(row, 1).toString();
        String category = tblRooms.getValueAt(row, 2).toString();
        String price = tblRooms.getValueAt(row, 3).toString();
        String description = tblRooms.getValueAt(row, 4).toString();
        String status = tblRooms.getValueAt(row, 5).toString();
        
        String amenities = "";
        switch(category) {
            case "Budget / Essential":
                amenities = "• 1 Queen Bed or 2 Twin Beds\n• Basic Air-Conditioning\n• Hot/Cold Shower\n• 32-inch LED TV\n• Work Desk & Chair";
                break;
            case "Mid-Range / Comfort":
                amenities = "• 1 King Bed or 2 Double Beds\n• Mini-Fridge\n• Safety Deposit Vault\n• 43-inch Smart TV\n• City or Garden View";
                break;
            case "Business / Premium":
                amenities = "• King Bed + Sofa Lounge\n• Nespresso Machine\n• Bathrobe & Slippers\n• Executive Desk";
                break;
            case "Luxury / Executive":
                amenities = "• Separate Bedroom/Living Room\n• Full Kitchenette\n• Luxury Bathtub\n• Dining Table for 4";
                break;
        }
        
        JDialog detailDialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), 
                                          "Room Details", true);
        detailDialog.setSize(450, 450);
        detailDialog.setLocationRelativeTo(this);
        detailDialog.setLayout(new BorderLayout());
        
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(primaryColor);
        headerPanel.setPreferredSize(new Dimension(450, 50));
        JLabel headerLabel = new JLabel("Room " + roomNumber + " Details");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);
        
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        contentPanel.setBackground(Color.WHITE);
        
        JLabel lblCategory = new JLabel("Category: " + category);
        lblCategory.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblCategory.setForeground(primaryColor);
        lblCategory.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel lblPrice = new JLabel("₱" + price + " per night");
        lblPrice.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblPrice.setForeground(successColor);
        lblPrice.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel lblStatus = new JLabel("Status: " + status);
        lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblStatus.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JTextArea txtAmenities = new JTextArea(amenities);
        txtAmenities.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtAmenities.setEditable(false);
        txtAmenities.setBackground(new Color(245, 245, 245));
        txtAmenities.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        txtAmenities.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JTextArea txtDescription = new JTextArea(description);
        txtDescription.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtDescription.setEditable(false);
        txtDescription.setBackground(Color.WHITE);
        txtDescription.setLineWrap(true);
        txtDescription.setWrapStyleWord(true);
        txtDescription.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JButton btnClose = new JButton("CLOSE");
        btnClose.setBackground(primaryColor);
        btnClose.setForeground(Color.WHITE);
        btnClose.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnClose.setFocusPainted(false);
        btnClose.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        btnClose.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnClose.addActionListener(e -> detailDialog.dispose());
        
        btnClose.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btnClose.setBackground(primaryColor.brighter());
            }
            @Override
            public void mouseExited(MouseEvent e) {
                btnClose.setBackground(primaryColor);
            }
        });
        
        contentPanel.add(Box.createVerticalStrut(10));
        contentPanel.add(lblCategory);
        contentPanel.add(Box.createVerticalStrut(10));
        contentPanel.add(lblPrice);
        contentPanel.add(Box.createVerticalStrut(10));
        contentPanel.add(lblStatus);
        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(Box.createVerticalStrut(5));
        contentPanel.add(txtAmenities);
        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(Box.createVerticalStrut(5));
        contentPanel.add(txtDescription);
        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(btnClose);
        
        detailDialog.add(headerPanel, BorderLayout.NORTH);
        detailDialog.add(new JScrollPane(contentPanel), BorderLayout.CENTER);
        detailDialog.setVisible(true);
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
    
    private void styleDialogButton(JButton button, Color bgColor, Color fgColor) {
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
        tblRooms = new javax.swing.JTable();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setLayout(new java.awt.BorderLayout(10, 10));

        topPanel.setLayout(new java.awt.BorderLayout());

        searchPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 5));

        lblSearch.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblSearch.setText("Search Room:");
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

        add(topPanel, java.awt.BorderLayout.NORTH);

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

        add(buttonPanel, java.awt.BorderLayout.SOUTH);

        tblRooms.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Room ID", "Room Number", "Category", "Price (₱)", "Description", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollPane.setViewportView(tblRooms);

        add(scrollPane, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {
        String keyword = txtSearch.getText().trim();
        String sql = "SELECT RoomID, RoomNumber, Category, Price, Description, Status FROM rooms WHERE RoomNumber LIKE ? OR Category LIKE ? ORDER BY RoomNumber";
        db.displayData(sql, tblRooms, "%" + keyword + "%", "%" + keyword + "%");
    }

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {
        JTextField txtRoomNumber = new JTextField();
        JComboBox<String> cmbCategory = new JComboBox<>(new String[]{
            "Budget / Essential", "Mid-Range / Comfort", "Business / Premium", "Luxury / Executive"
        });
        JTextField txtPrice = new JTextField();
        JTextArea txtDescription = new JTextArea(5, 20);
        txtDescription.setLineWrap(true);
        
        Object[] message = {
            "Room Number:", txtRoomNumber,
            "Category:", cmbCategory,
            "Price (₱):", txtPrice,
            "Description:", new JScrollPane(txtDescription)
        };
        
        int option = JOptionPane.showConfirmDialog(this, message, "Add New Room", 
                                                   JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String roomNumber = txtRoomNumber.getText().trim();
            String category = (String) cmbCategory.getSelectedItem();
            String price = txtPrice.getText().trim();
            String description = txtDescription.getText().trim();
            
            if (roomNumber.isEmpty() || price.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Room Number and Price are required");
                return;
            }
            
            String sql = "INSERT INTO rooms (RoomNumber, Category, Price, Description, Status) VALUES (?, ?, ?, ?, 'Available')";
            if (db.addRecord(sql, roomNumber, category, Double.parseDouble(price), description)) {
                JOptionPane.showMessageDialog(this, "Room added successfully!");
                loadRoomData();
            }
        }
    }

       private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {
        int row = tblRooms.getSelectedRow();
        if (row >= 0) {
            int roomId = Integer.parseInt(tblRooms.getValueAt(row, 0).toString());
            String roomNumber = tblRooms.getValueAt(row, 1).toString();
            String currentCategory = tblRooms.getValueAt(row, 2).toString();
            String currentPrice = tblRooms.getValueAt(row, 3).toString();
            String currentDescription = tblRooms.getValueAt(row, 4).toString();
            String currentStatus = tblRooms.getValueAt(row, 5).toString();
            
            showEditRoomDialog(roomId, roomNumber, currentCategory, currentPrice, currentDescription, currentStatus);
        } else {
            JOptionPane.showMessageDialog(this, "Please select a room to edit");
        }
    }
    
    private void showEditRoomDialog(int roomId, String roomNumber, String currentCategory, 
                                    String currentPrice, String currentDescription, String currentStatus) {
        JDialog dialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), 
                                     "Edit Room", true);
        dialog.setSize(500, 600);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        dialog.setResizable(false);
        
        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(warningColor);
        headerPanel.setPreferredSize(new Dimension(500, 60));
        headerPanel.setLayout(new BorderLayout());
        
        JLabel headerLabel = new JLabel("Edit Room - " + roomNumber);
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        headerLabel.setForeground(Color.WHITE);
        headerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(headerLabel, BorderLayout.CENTER);
        
        // Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        formPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Room Number (Read-only)
        JLabel lblRoomNumber = new JLabel("Room Number:");
        lblRoomNumber.setFont(new Font("Segoe UI", Font.BOLD, 14));
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(lblRoomNumber, gbc);
        
        JTextField txtRoomNumber = new JTextField(roomNumber);
        txtRoomNumber.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtRoomNumber.setEditable(false);
        txtRoomNumber.setBackground(new Color(240, 240, 240));
        txtRoomNumber.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180)),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        gbc.gridx = 1; gbc.gridy = 0;
        gbc.gridwidth = 2;
        formPanel.add(txtRoomNumber, gbc);
        
        // Category
        JLabel lblCategory = new JLabel("Category:*");
        lblCategory.setFont(new Font("Segoe UI", Font.BOLD, 14));
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.gridwidth = 1;
        formPanel.add(lblCategory, gbc);
        
        JComboBox<String> cmbCategory = new JComboBox<>(new String[]{
            "Budget / Essential", "Mid-Range / Comfort", "Business / Premium", "Luxury / Executive"
        });
        cmbCategory.setSelectedItem(currentCategory);
        cmbCategory.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cmbCategory.setBackground(Color.WHITE);
        cmbCategory.setBorder(BorderFactory.createLineBorder(new Color(180, 180, 180)));
        gbc.gridx = 1; gbc.gridy = 1;
        gbc.gridwidth = 2;
        formPanel.add(cmbCategory, gbc);
        
        // Price
        JLabel lblPrice = new JLabel("Price (₱):*");
        lblPrice.setFont(new Font("Segoe UI", Font.BOLD, 14));
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.gridwidth = 1;
        formPanel.add(lblPrice, gbc);
        
        JTextField txtPrice = new JTextField(currentPrice);
        txtPrice.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtPrice.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180)),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        gbc.gridx = 1; gbc.gridy = 2;
        gbc.gridwidth = 2;
        formPanel.add(txtPrice, gbc);
        
        // Description
        JLabel lblDescription = new JLabel("Description:");
        lblDescription.setFont(new Font("Segoe UI", Font.BOLD, 14));
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 1;
        formPanel.add(lblDescription, gbc);
        
        JTextArea txtDescription = new JTextArea(currentDescription, 5, 20);
        txtDescription.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtDescription.setLineWrap(true);
        txtDescription.setWrapStyleWord(true);
        txtDescription.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180)),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        JScrollPane descScroll = new JScrollPane(txtDescription);
        descScroll.setPreferredSize(new Dimension(250, 100));
        gbc.gridx = 1; gbc.gridy = 3;
        gbc.gridwidth = 2;
        formPanel.add(descScroll, gbc);
        
        // Current Status Display
        JLabel lblCurrentStatus = new JLabel("Current Status:");
        lblCurrentStatus.setFont(new Font("Segoe UI", Font.BOLD, 14));
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.gridwidth = 1;
        formPanel.add(lblCurrentStatus, gbc);
        
        JLabel lblStatusValue = new JLabel(currentStatus);
        lblStatusValue.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblStatusValue.setForeground(getStatusColor(currentStatus));
        gbc.gridx = 1; gbc.gridy = 4;
        gbc.gridwidth = 2;
        formPanel.add(lblStatusValue, gbc);
        
        // Separator
        JSeparator separator = new JSeparator();
        gbc.gridx = 0; gbc.gridy = 5;
        gbc.gridwidth = 3;
        gbc.insets = new Insets(15, 10, 15, 10);
        formPanel.add(separator, gbc);
        
        // Status Management Section
        JLabel lblStatusManagement = new JLabel("Change Room Status:");
        lblStatusManagement.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblStatusManagement.setForeground(primaryColor);
        gbc.gridx = 0; gbc.gridy = 6;
        gbc.gridwidth = 3;
        gbc.insets = new Insets(5, 10, 10, 10);
        formPanel.add(lblStatusManagement, gbc);
        
        // Status Buttons Panel
        JPanel statusButtonPanel = new JPanel(new GridLayout(1, 3, 10, 0));
        statusButtonPanel.setBackground(Color.WHITE);
        
        JButton btnAvailable = new JButton("AVAILABLE");
        JButton btnCleaning = new JButton("CLEANING");
        JButton btnMaintenance = new JButton("MAINTENANCE");
        
        // Style status buttons
        styleStatusButton(btnAvailable, successColor, Color.WHITE);
        styleStatusButton(btnCleaning, infoColor, Color.WHITE);
        styleStatusButton(btnMaintenance, Color.GRAY, Color.WHITE);
        
        // Disable buttons based on current status
        if ("Occupied".equals(currentStatus)) {
            btnAvailable.setEnabled(false);
            btnCleaning.setEnabled(false);
            btnMaintenance.setEnabled(false);
        }
        
        btnAvailable.addActionListener(e -> {
            if (confirmStatusChange("Available", roomNumber)) {
                updateRoomStatus(roomId, "Available");
                dialog.dispose();
            }
        });
        
        btnCleaning.addActionListener(e -> {
            if ("Occupied".equals(currentStatus)) {
                JOptionPane.showMessageDialog(dialog,
                    "Cannot set room to Cleaning while it is Occupied.\n" +
                    "Please check out the guest first.",
                    "Invalid Status Change",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (confirmStatusChange("Cleaning", roomNumber)) {
                updateRoomStatus(roomId, "Cleaning");
                dialog.dispose();
            }
        });
        
        btnMaintenance.addActionListener(e -> {
            if ("Occupied".equals(currentStatus)) {
                JOptionPane.showMessageDialog(dialog,
                    "Cannot set room to Maintenance while it is Occupied.\n" +
                    "Please check out the guest first.",
                    "Invalid Status Change",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (confirmStatusChange("Maintenance", roomNumber)) {
                updateRoomStatus(roomId, "Maintenance");
                dialog.dispose();
            }
        });
        
        statusButtonPanel.add(btnAvailable);
        statusButtonPanel.add(btnCleaning);
        statusButtonPanel.add(btnMaintenance);
        
        gbc.gridx = 0; gbc.gridy = 7;
        gbc.gridwidth = 3;
        gbc.insets = new Insets(5, 10, 15, 10);
        formPanel.add(statusButtonPanel, gbc);
        
        // Note about status changes
        JLabel lblStatusNote = new JLabel("Note: Occupied rooms cannot change status until checked out.");
        lblStatusNote.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        lblStatusNote.setForeground(dangerColor);
        gbc.gridx = 0; gbc.gridy = 8;
        gbc.gridwidth = 3;
        gbc.insets = new Insets(0, 10, 15, 10);
        formPanel.add(lblStatusNote, gbc);
        
        // Button Panel for Update/Cancel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        
        JButton btnUpdate = new JButton("UPDATE DETAILS");
        JButton btnClose = new JButton("CLOSE");
        
        styleDialogButton(btnUpdate, warningColor, Color.WHITE);
        styleDialogButton(btnClose, Color.GRAY, Color.WHITE);
        
        btnUpdate.addActionListener(e -> {
            String newCategory = (String) cmbCategory.getSelectedItem();
            String newPrice = txtPrice.getText().trim();
            String newDescription = txtDescription.getText().trim();
            
            if (newPrice.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Price is required");
                return;
            }
            
            try {
                Double.parseDouble(newPrice);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Price must be a valid number");
                return;
            }
            
            String sql = "UPDATE rooms SET Category = ?, Price = ?, Description = ? WHERE RoomID = ?";
            if (db.updateRecord(sql, newCategory, Double.parseDouble(newPrice), newDescription, roomId)) {
                JOptionPane.showMessageDialog(dialog, 
                    "Room details updated successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
                dialog.dispose();
                loadRoomData();
            }
        });
        
        btnClose.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnClose);
        
        gbc.gridx = 0; gbc.gridy = 9;
        gbc.gridwidth = 3;
        formPanel.add(buttonPanel, gbc);
        
        dialog.add(headerPanel, BorderLayout.NORTH);
        dialog.add(new JScrollPane(formPanel), BorderLayout.CENTER);
        dialog.setVisible(true);
    }
    
    private void styleStatusButton(JButton button, Color bgColor, Color fgColor) {
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (button.isEnabled()) {
                    button.setBackground(bgColor.brighter());
                }
            }
            @Override
            public void mouseExited(MouseEvent e) {
                if (button.isEnabled()) {
                    button.setBackground(bgColor);
                }
            }
        });
    }
    
    private Color getStatusColor(String status) {
        switch(status) {
            case "Available": return successColor;
            case "Occupied": return dangerColor;
            case "Cleaning": return infoColor;
            case "Maintenance": return Color.GRAY;
            default: return Color.BLACK;
        }
    }
    
    private boolean confirmStatusChange(String newStatus, String roomNumber) {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Change room " + roomNumber + " status to " + newStatus + "?",
            "Confirm Status Change",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        return confirm == JOptionPane.YES_OPTION;
    }
    
    private void updateRoomStatus(int roomId, String status) {
        String sql = "UPDATE rooms SET Status = ? WHERE RoomID = ?";
        if (db.updateRecord(sql, status, roomId)) {
            JOptionPane.showMessageDialog(this,
                "Room status updated to " + status + " successfully!",
                "Status Updated",
                JOptionPane.INFORMATION_MESSAGE);
            loadRoomData();
        }
    }

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {
        int row = tblRooms.getSelectedRow();
        if (row >= 0) {
            int roomId = Integer.parseInt(tblRooms.getValueAt(row, 0).toString());
            String roomNumber = tblRooms.getValueAt(row, 1).toString();
            String status = tblRooms.getValueAt(row, 5).toString();
            
            // Check if room can be deleted
            if ("Occupied".equals(status)) {
                JOptionPane.showMessageDialog(this, 
                    "Cannot delete an occupied room.\nPlease wait until the room is available.",
                    "Delete Error",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Delete room " + roomNumber + "?\n\n" +
                "Status: " + status + "\n" +
                "This action cannot be undone!",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
            
            if (confirm == JOptionPane.YES_OPTION) {
                String sql = "DELETE FROM rooms WHERE RoomID = ?";
                if (db.deleteRecord(sql, roomId)) {
                    JOptionPane.showMessageDialog(this, 
                        "Room " + roomNumber + " deleted successfully!",
                        "Delete Successful",
                        JOptionPane.INFORMATION_MESSAGE);
                    loadRoomData();
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, 
                "Please select a room to delete",
                "No Selection",
                JOptionPane.WARNING_MESSAGE);
        }
    }


    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {
        loadRoomData();
        txtSearch.setText("");
    }
    
    private void updateRoomStatus(String status) {
        int row = tblRooms.getSelectedRow();
        if (row >= 0) {
            int roomId = Integer.parseInt(tblRooms.getValueAt(row, 0).toString());
            String sql = "UPDATE rooms SET Status = ? WHERE RoomID = ?";
            if (db.updateRecord(sql, status, roomId)) {
                JOptionPane.showMessageDialog(this, "Status updated to " + status);
                loadRoomData();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a room");
        }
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
    private javax.swing.JTable tblRooms;
    private javax.swing.JPanel topPanel;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}