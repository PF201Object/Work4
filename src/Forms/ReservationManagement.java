package Forms;

import Config.Session;
import Config.config;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ReservationManagement extends javax.swing.JPanel {
    
    private config db = new config();
    private Color primaryColor = new Color(0, 102, 204);
    private Color successColor = new Color(0, 128, 0);

    public ReservationManagement() {
        initComponents();
        styleComponents();
        loadReservationData();
    }
    
    private void styleDialogButton(JButton button, Color bgColor, Color fgColor) {
    button.setBackground(bgColor);
    button.setForeground(fgColor);
    button.setFont(new Font("Segoe UI", Font.BOLD, 14));
    button.setFocusPainted(false);
    button.setBorder(BorderFactory.createEmptyBorder(12, 25, 12, 25));
    button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    
    button.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent e) {
            button.setBackground(bgColor.brighter());
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent e) {
            button.setBackground(bgColor);
        }
    });
}
    
    private void loadReservationData() {
        String sql = "SELECT r.ReservationID, g.FirstName || ' ' || g.LastName as GuestName, " +
                    "rm.RoomNumber, r.CheckInDate, r.CheckOutDate, " +
                    "r.TotalAmount, r.ReservationStatus, u.FullName as CreatedBy " +
                    "FROM reservations r " +
                    "LEFT JOIN guests g ON r.GuestID = g.GuestID " +
                    "LEFT JOIN rooms rm ON r.RoomID = rm.RoomID " +
                    "LEFT JOIN users u ON r.UserID = u.UserID " +
                    "ORDER BY r.ReservationID DESC";
        db.displayData(sql, tblReservations);
    }
    
    private void styleComponents() {
        setBackground(Color.WHITE);
        
        txtSearch.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        
        styleButton(btnNewBooking, new Color(0, 128, 0), Color.WHITE);
        styleButton(btnCheckIn, new Color(0, 153, 204), Color.WHITE);
        styleButton(btnCheckOut, new Color(255, 140, 0), Color.WHITE);
        styleButton(btnCancel, Color.RED, Color.WHITE);
        styleButton(btnSearch, primaryColor, Color.WHITE);
        
        tblReservations.setRowHeight(30);
        tblReservations.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblReservations.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tblReservations.getTableHeader().setBackground(primaryColor);
        tblReservations.getTableHeader().setForeground(Color.WHITE);
        
        tblReservations.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int row = tblReservations.getSelectedRow();
                    if (row >= 0) {
                        showReservationDetails(row);
                    }
                }
            }
        });
    }
    
    private void showReservationDetails(int row) {
        int resId = Integer.parseInt(tblReservations.getValueAt(row, 0).toString());
        String guest = tblReservations.getValueAt(row, 1).toString();
        String room = tblReservations.getValueAt(row, 2).toString();
        String checkIn = tblReservations.getValueAt(row, 3).toString();
        String checkOut = tblReservations.getValueAt(row, 4).toString();
        String amount = tblReservations.getValueAt(row, 5).toString();
        String status = tblReservations.getValueAt(row, 6).toString();
        String createdBy = tblReservations.getValueAt(row, 7).toString();
        
        JOptionPane.showMessageDialog(this,
            "╔════════════════════════════════╗\n" +
            "     RESERVATION #" + resId + "\n" +
            "╚════════════════════════════════╝\n\n" +
            "Guest: " + guest + "\n" +
            "Room: " + room + "\n" +
            "Check-In: " + checkIn + "\n" +
            "Check-Out: " + checkOut + "\n" +
            "Total Amount: ₱" + amount + "\n" +
            "Status: " + status + "\n" +
            "Created By: " + createdBy,
            "Reservation Details",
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
        buttonPanel1 = new javax.swing.JPanel();
        btnNewBooking = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnRefresh1 = new javax.swing.JButton();
        scrollPane = new javax.swing.JScrollPane();
        tblReservations = new javax.swing.JTable();
        buttonPanel = new javax.swing.JPanel();
        btnCheckIn = new javax.swing.JButton();
        btnCheckOut = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setLayout(new java.awt.BorderLayout(10, 10));

        topPanel.setLayout(new java.awt.BorderLayout());

        searchPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 5));

        lblSearch.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblSearch.setText("Search Reservation:");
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

        buttonPanel1.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 5));

        btnNewBooking.setText("ADD RESERVATION");
        btnNewBooking.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNewBookingActionPerformed(evt);
            }
        });
        buttonPanel1.add(btnNewBooking);

        btnEdit.setText("EDIT");
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditActionPerformed(evt);
            }
        });
        buttonPanel1.add(btnEdit);

        btnDelete.setText("DELETE");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });
        buttonPanel1.add(btnDelete);

        btnRefresh1.setText("REFRESH");
        btnRefresh1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefresh1ActionPerformed(evt);
            }
        });
        buttonPanel1.add(btnRefresh1);

        topPanel.add(buttonPanel1, java.awt.BorderLayout.SOUTH);

        add(topPanel, java.awt.BorderLayout.NORTH);

        tblReservations.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Res ID", "Guest", "Room", "Check-In", "Check-Out", "Amount (₱)", "Status", "Created By"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollPane.setViewportView(tblReservations);

        add(scrollPane, java.awt.BorderLayout.CENTER);

        buttonPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 5));

        btnCheckIn.setText("CHECK IN");
        btnCheckIn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCheckInActionPerformed(evt);
            }
        });
        buttonPanel.add(btnCheckIn);

        btnCheckOut.setText("CHECK OUT");
        btnCheckOut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCheckOutActionPerformed(evt);
            }
        });
        buttonPanel.add(btnCheckOut);

        btnCancel.setText("CANCEL");
        btnCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelActionPerformed(evt);
            }
        });
        buttonPanel.add(btnCancel);

        add(buttonPanel, java.awt.BorderLayout.PAGE_END);
    }// </editor-fold>//GEN-END:initComponents

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
    int row = tblReservations.getSelectedRow();
    if (row >= 0) {
        int resId = Integer.parseInt(tblReservations.getValueAt(row, 0).toString());
        String currentGuest = tblReservations.getValueAt(row, 1).toString();
        String currentRoom = tblReservations.getValueAt(row, 2).toString();
        String currentCheckIn = tblReservations.getValueAt(row, 3).toString();
        String currentCheckOut = tblReservations.getValueAt(row, 4).toString();
        String currentAmount = tblReservations.getValueAt(row, 5).toString();
        String currentStatus = tblReservations.getValueAt(row, 6).toString();
        
        // Check if reservation can be edited
        if ("CheckedIn".equals(currentStatus)) {
            JOptionPane.showMessageDialog(this, 
                "Cannot edit a reservation that is already checked in.", 
                "Edit Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if ("Completed".equals(currentStatus)) {
            JOptionPane.showMessageDialog(this, 
                "Cannot edit a completed reservation.", 
                "Edit Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if ("Cancelled".equals(currentStatus)) {
            JOptionPane.showMessageDialog(this, 
                "Cannot edit a cancelled reservation.", 
                "Edit Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        showEditReservationDialog(resId, currentGuest, currentRoom, currentCheckIn, currentCheckOut);
    } else {
        JOptionPane.showMessageDialog(this, 
            "Please select a reservation to edit", 
            "No Selection", 
            JOptionPane.WARNING_MESSAGE);
    }    
    }//GEN-LAST:event_btnEditActionPerformed
    
private void showEditReservationDialog(int resId, String currentGuest, String currentRoom, 
                                       String currentCheckIn, String currentCheckOut) {
    JDialog dialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), 
                                 "Edit Reservation", true);
    dialog.setSize(500, 650);
    dialog.setLocationRelativeTo(this);
    dialog.setLayout(new BorderLayout());
    dialog.setResizable(false);
    
    // Header Panel
    JPanel headerPanel = new JPanel();
    headerPanel.setBackground(new Color(255, 140, 0)); // Orange for edit
    headerPanel.setPreferredSize(new Dimension(500, 60));
    headerPanel.setLayout(new BorderLayout());
    
    JLabel headerLabel = new JLabel("Edit Reservation");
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
    
    // Reservation ID (hidden but shown for reference)
    JLabel lblResId = new JLabel("Reservation ID: " + resId);
    lblResId.setFont(new Font("Segoe UI", Font.ITALIC, 12));
    lblResId.setForeground(new Color(150, 150, 150));
    gbc.gridx = 0; gbc.gridy = 0;
    gbc.gridwidth = 3;
    formPanel.add(lblResId, gbc);
    
    // Guest Selection
    JLabel lblGuest = new JLabel("Select Guest:*");
    lblGuest.setFont(new Font("Segoe UI", Font.BOLD, 14));
    gbc.gridx = 0; gbc.gridy = 1;
    gbc.gridwidth = 1;
    formPanel.add(lblGuest, gbc);
    
    JComboBox<String> cmbGuest = new JComboBox<>();
    loadGuests(cmbGuest);
    
    // Select the current guest
    String currentGuestId = currentGuest.split(" - ")[0];
    for (int i = 0; i < cmbGuest.getItemCount(); i++) {
        String item = cmbGuest.getItemAt(i);
        if (item.startsWith(currentGuestId)) {
            cmbGuest.setSelectedIndex(i);
            break;
        }
    }
    
    styleComboBox(cmbGuest);
    gbc.gridx = 1; gbc.gridy = 1;
    gbc.gridwidth = 2;
    formPanel.add(cmbGuest, gbc);
    
    // Room Selection
    JLabel lblRoom = new JLabel("Select Room:*");
    lblRoom.setFont(new Font("Segoe UI", Font.BOLD, 14));
    gbc.gridx = 0; gbc.gridy = 2;
    gbc.gridwidth = 1;
    formPanel.add(lblRoom, gbc);
    
    JComboBox<String> cmbRoom = new JComboBox<>();
    loadAllRooms(cmbRoom); // Use a method that loads all rooms, not just available
    
    // Try to select current room
    String currentRoomNum = currentRoom;
    for (int i = 0; i < cmbRoom.getItemCount(); i++) {
        String item = cmbRoom.getItemAt(i);
        if (item.startsWith(currentRoomNum)) {
            cmbRoom.setSelectedIndex(i);
            break;
        }
    }
    
    styleComboBox(cmbRoom);
    gbc.gridx = 1; gbc.gridy = 2;
    gbc.gridwidth = 2;
    formPanel.add(cmbRoom, gbc);
    
    // Number of Days
    JLabel lblDays = new JLabel("Number of Nights:*");
    lblDays.setFont(new Font("Segoe UI", Font.BOLD, 14));
    gbc.gridx = 0; gbc.gridy = 3;
    gbc.gridwidth = 1;
    formPanel.add(lblDays, gbc);
    
    // Calculate current nights
    LocalDate checkInDate = LocalDate.parse(currentCheckIn);
    LocalDate checkOutDate = LocalDate.parse(currentCheckOut);
    long currentNights = java.time.temporal.ChronoUnit.DAYS.between(checkInDate, checkOutDate);
    
    SpinnerNumberModel daysModel = new SpinnerNumberModel((int) currentNights, 1, 30, 1);
    JSpinner spinnerDays = new JSpinner(daysModel);
    spinnerDays.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    spinnerDays.setPreferredSize(new Dimension(100, 35));
    gbc.gridx = 1; gbc.gridy = 3;
    gbc.gridwidth = 1;
    formPanel.add(spinnerDays, gbc);
    
    // Check-In Date (Fixed - Original)
    JLabel lblCheckIn = new JLabel("Check-In Date:");
    lblCheckIn.setFont(new Font("Segoe UI", Font.BOLD, 14));
    gbc.gridx = 0; gbc.gridy = 4;
    gbc.gridwidth = 1;
    formPanel.add(lblCheckIn, gbc);
    
    DateTimeFormatter displayFormatter = DateTimeFormatter.ofPattern("MM-dd-yyyy");
    DateTimeFormatter dbFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    JTextField txtCheckIn = new JTextField(checkInDate.format(displayFormatter));
    txtCheckIn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    txtCheckIn.setEditable(false);
    txtCheckIn.setBackground(new Color(240, 240, 240));
    txtCheckIn.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(180, 180, 180)),
        BorderFactory.createEmptyBorder(8, 12, 8, 12)
    ));
    gbc.gridx = 1; gbc.gridy = 4;
    gbc.gridwidth = 2;
    formPanel.add(txtCheckIn, gbc);
    
    // Check-Out Date (Calculated)
    JLabel lblCheckOut = new JLabel("Check-Out Date:");
    lblCheckOut.setFont(new Font("Segoe UI", Font.BOLD, 14));
    gbc.gridx = 0; gbc.gridy = 5;
    gbc.gridwidth = 1;
    formPanel.add(lblCheckOut, gbc);
    
    JTextField txtCheckOut = new JTextField();
    txtCheckOut.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    txtCheckOut.setEditable(false);
    txtCheckOut.setBackground(new Color(240, 240, 240));
    txtCheckOut.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(180, 180, 180)),
        BorderFactory.createEmptyBorder(8, 12, 8, 12)
    ));
    gbc.gridx = 1; gbc.gridy = 5;
    gbc.gridwidth = 2;
    formPanel.add(txtCheckOut, gbc);
    
    // Price per Night
    JLabel lblPricePerNight = new JLabel("Price per Night:");
    lblPricePerNight.setFont(new Font("Segoe UI", Font.BOLD, 14));
    gbc.gridx = 0; gbc.gridy = 6;
    gbc.gridwidth = 1;
    formPanel.add(lblPricePerNight, gbc);
    
    JTextField txtPricePerNight = new JTextField();
    txtPricePerNight.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    txtPricePerNight.setEditable(false);
    txtPricePerNight.setBackground(new Color(240, 240, 240));
    txtPricePerNight.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(180, 180, 180)),
        BorderFactory.createEmptyBorder(8, 12, 8, 12)
    ));
    gbc.gridx = 1; gbc.gridy = 6;
    gbc.gridwidth = 2;
    formPanel.add(txtPricePerNight, gbc);
    
    // Total Amount
    JLabel lblTotal = new JLabel("Total Amount:");
    lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 14));
    lblTotal.setForeground(new Color(255, 140, 0));
    gbc.gridx = 0; gbc.gridy = 7;
    gbc.gridwidth = 1;
    formPanel.add(lblTotal, gbc);
    
    JTextField txtTotal = new JTextField();
    txtTotal.setFont(new Font("Segoe UI", Font.BOLD, 16));
    txtTotal.setForeground(new Color(255, 140, 0));
    txtTotal.setEditable(false);
    txtTotal.setBackground(new Color(240, 240, 240));
    txtTotal.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(255, 140, 0), 1),
        BorderFactory.createEmptyBorder(8, 12, 8, 12)
    ));
    gbc.gridx = 1; gbc.gridy = 7;
    gbc.gridwidth = 2;
    formPanel.add(txtTotal, gbc);
    
    // Required fields note
    JLabel lblRequired = new JLabel("* Required fields");
    lblRequired.setFont(new Font("Segoe UI", Font.ITALIC, 11));
    lblRequired.setForeground(new Color(150, 150, 150));
    gbc.gridx = 0; gbc.gridy = 8;
    gbc.gridwidth = 3;
    gbc.insets = new Insets(15, 10, 5, 10);
    formPanel.add(lblRequired, gbc);
    
    // Button Panel
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
    buttonPanel.setBackground(Color.WHITE);
    buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
    
    JButton btnUpdate = new JButton("UPDATE RESERVATION");
    JButton btnCancel = new JButton("CANCEL");
    
    styleDialogButton(btnUpdate, new Color(255, 140, 0), Color.WHITE);
    styleDialogButton(btnCancel, Color.GRAY, Color.WHITE);
    
    // Update calculations when room or days change
    Runnable updateCalculations = () -> {
        String selectedRoom = (String) cmbRoom.getSelectedItem();
        if (selectedRoom != null && !selectedRoom.isEmpty()) {
            int days = (Integer) spinnerDays.getValue();
            String[] parts = selectedRoom.split(" - ");
            String roomNum = parts[0];
            
            String sql = "SELECT Price FROM rooms WHERE RoomNumber = ?";
            try (ResultSet rs = db.getData(sql, roomNum)) {
                if (rs != null && rs.next()) {
                    double price = rs.getDouble("Price");
                    txtPricePerNight.setText("₱" + String.format("%,.2f", price));
                    
                    double total = price * days;
                    txtTotal.setText("₱" + String.format("%,.2f", total));
                    
                    // Calculate checkout date
                    LocalDate newCheckOut = checkInDate.plusDays(days);
                    txtCheckOut.setText(newCheckOut.format(displayFormatter));
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    };
    
    cmbRoom.addActionListener(e -> updateCalculations.run());
    spinnerDays.addChangeListener(e -> updateCalculations.run());
    
    // Initial calculation
    updateCalculations.run();
    
    btnUpdate.addActionListener(e -> {
        String guest = (String) cmbGuest.getSelectedItem();
        String room = (String) cmbRoom.getSelectedItem();
        int days = (Integer) spinnerDays.getValue();
        
        if (guest == null || room == null) {
            JOptionPane.showMessageDialog(dialog, "Please select guest and room");
            return;
        }
        
        int guestId = Integer.parseInt(guest.split(" - ")[0]);
        String roomNum = room.split(" - ")[0];
        
        // Get check-out date
        LocalDate newCheckOut = checkInDate.plusDays(days);
        String newCheckOutDate = newCheckOut.format(dbFormatter);
        
        // Get room details
        String roomSql = "SELECT RoomID, Price FROM rooms WHERE RoomNumber = ?";
        ResultSet rs = null;
        int roomId = -1;
        double price = 0;
        try {
            rs = db.getData(roomSql, roomNum);
            if (rs != null && rs.next()) {
                roomId = rs.getInt("RoomID");
                price = rs.getDouble("Price");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception ex) {}
        }
        
        double totalAmount = price * days;
        
        // Update reservation
        String sql = "UPDATE reservations SET GuestID = ?, RoomID = ?, CheckOutDate = ?, TotalAmount = ? WHERE ReservationID = ?";
        if (db.updateRecord(sql, guestId, roomId, newCheckOutDate, totalAmount, resId)) {
            // If room changed, update old room status and new room status
            if (!roomNum.equals(currentRoom)) {
                // Set old room back to Available
                String oldRoomSql = "UPDATE rooms SET Status = 'Available' WHERE RoomNumber = ?";
                db.updateRecord(oldRoomSql, currentRoom);
                
                // Set new room to Occupied
                String newRoomSql = "UPDATE rooms SET Status = 'Occupied' WHERE RoomNumber = ?";
                db.updateRecord(newRoomSql, roomNum);
            }
            
            JOptionPane.showMessageDialog(dialog, 
                "Reservation updated successfully!\n\n" +
                "Guest: " + guest.split(" - ")[1] + "\n" +
                "Room: " + roomNum + "\n" +
                "Check-In: " + currentCheckIn + "\n" +
                "Check-Out: " + newCheckOutDate + "\n" +
                "Nights: " + days + "\n" +
                "Total Amount: ₱" + String.format("%,.2f", totalAmount),
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
            dialog.dispose();
            loadReservationData();
        }
    });
    
    btnCancel.addActionListener(e -> dialog.dispose());
    
    buttonPanel.add(btnUpdate);
    buttonPanel.add(btnCancel);
    
    gbc.gridx = 0; gbc.gridy = 9;
    gbc.gridwidth = 3;
    formPanel.add(buttonPanel, gbc);
    
    dialog.add(headerPanel, BorderLayout.NORTH);
    dialog.add(formPanel, BorderLayout.CENTER);
    dialog.setVisible(true);
}

private void loadAllRooms(JComboBox<String> cmb) {
    String sql = "SELECT RoomNumber, Category, Price FROM rooms ORDER BY RoomNumber";
    ResultSet rs = null;
    try {
        rs = db.getData(sql);
        while (rs != null && rs.next()) {
            cmb.addItem(rs.getString("RoomNumber") + " - " + rs.getString("Category") + 
                       " (₱" + rs.getString("Price") + "/night)");
        }
    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        try { if (rs != null) rs.close(); } catch (Exception e) {}
    }
}

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
       int row = tblReservations.getSelectedRow();
    if (row >= 0) {
        try {
            // Safely get values with null checks
            Object resIdObj = tblReservations.getValueAt(row, 0);
            Object guestNameObj = tblReservations.getValueAt(row, 1);
            Object roomNumObj = tblReservations.getValueAt(row, 2);
            Object statusObj = tblReservations.getValueAt(row, 6);
            
            // Check for null values
            if (resIdObj == null) {
                JOptionPane.showMessageDialog(this, "Error: Reservation ID is missing", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            int resId = Integer.parseInt(resIdObj.toString());
            String guestName = (guestNameObj != null) ? guestNameObj.toString() : "Unknown Guest";
            String roomNum = (roomNumObj != null) ? roomNumObj.toString() : "Unknown Room";
            String status = (statusObj != null) ? statusObj.toString() : "";
            
            // Check if reservation can be deleted
            if ("CheckedIn".equals(status)) {
                JOptionPane.showMessageDialog(this, 
                    "Cannot delete a reservation that is currently checked in.\n" +
                    "Please check out the guest first.", 
                    "Delete Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if ("Confirmed".equals(status)) {
                JOptionPane.showMessageDialog(this, 
                    "Cannot delete a confirmed reservation.\n" +
                    "Please cancel the reservation first.", 
                    "Delete Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if ("Cancelled".equals(status)) {
                // Cancelled reservations can be deleted without payment check
                int confirm = showDeleteConfirmationDialog(guestName, roomNum, status);
                
                if (confirm == JOptionPane.YES_OPTION) {
                    // Check if there are any transactions linked to this reservation
                    String checkTransactionsSql = "SELECT COUNT(*) as count FROM transactions WHERE ReservationID = ?";
                    ResultSet rs = null;
                    try {
                        rs = db.getData(checkTransactionsSql, resId);
                        if (rs != null && rs.next()) {
                            int transactionCount = rs.getInt("count");
                            if (transactionCount > 0) {
                                JOptionPane.showMessageDialog(this, 
                                    "Cannot delete reservation because it has " + transactionCount + " transaction(s) linked.\n" +
                                    "Please delete the transactions first.", 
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
                    
                    String sql = "DELETE FROM reservations WHERE ReservationID = ?";
                    if (db.deleteRecord(sql, resId)) {
                        JOptionPane.showMessageDialog(this, 
                            "Cancelled reservation deleted successfully!", 
                            "Success", 
                            JOptionPane.INFORMATION_MESSAGE);
                        loadReservationData();
                    }
                }
                return;
            }
            
            // For Completed reservations, check if payment is Paid
            if ("Completed".equals(status)) {
                // Check payment status
                String paymentSql = "SELECT PaymentStatus FROM transactions WHERE ReservationID = ?";
                ResultSet rs = null;
                String paymentStatus = null;
                
                try {
                    rs = db.getData(paymentSql, resId);
                    if (rs != null && rs.next()) {
                        paymentStatus = rs.getString("PaymentStatus");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                } finally {
                    try { if (rs != null) rs.close(); } catch (Exception e) {}
                }
                
                // If no payment record exists
                if (paymentStatus == null) {
                    JOptionPane.showMessageDialog(this, 
                        "Cannot delete completed reservation: No payment record found.\n" +
                        "Please process payment first.", 
                        "Delete Error", 
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                // If payment is not Paid
                if (!"Paid".equals(paymentStatus)) {
                    JOptionPane.showMessageDialog(this, 
                        "Cannot delete completed reservation: Payment is still " + paymentStatus + ".\n" +
                        "Please wait for payment to be completed.", 
                        "Delete Error", 
                        JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                // Payment is Paid - allow deletion
                int confirm = showDeleteConfirmationDialog(guestName, roomNum, status, paymentStatus);
                
                if (confirm == JOptionPane.YES_OPTION) {
                    // Check if there are any transactions linked to this reservation
                    String checkTransactionsSql = "SELECT COUNT(*) as count FROM transactions WHERE ReservationID = ?";
                    ResultSet transRs = null;
                    try {
                        transRs = db.getData(checkTransactionsSql, resId);
                        if (transRs != null && transRs.next()) {
                            int transactionCount = transRs.getInt("count");
                            if (transactionCount > 0) {
                                JOptionPane.showMessageDialog(this, 
                                    "Note: This reservation has " + transactionCount + " transaction(s) that will also be deleted.", 
                                    "Warning", 
                                    JOptionPane.WARNING_MESSAGE);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    } finally {
                        try { if (transRs != null) transRs.close(); } catch (Exception e) {}
                    }
                    
                    // First delete related transactions
                    String deleteTransactionsSql = "DELETE FROM transactions WHERE ReservationID = ?";
                    db.deleteRecord(deleteTransactionsSql, resId);
                    
                    // Then delete the reservation
                    String sql = "DELETE FROM reservations WHERE ReservationID = ?";
                    if (db.deleteRecord(sql, resId)) {
                        // Ensure room is set back to Available
                        if (roomNumObj != null) {
                            String updateRoomSql = "UPDATE rooms SET Status = 'Available' WHERE RoomNumber = ?";
                            db.updateRecord(updateRoomSql, roomNum);
                        }
                        
                        JOptionPane.showMessageDialog(this, 
                            "Completed reservation deleted successfully!\n" +
                            "Payment was already processed and marked as PAID.", 
                            "Success", 
                            JOptionPane.INFORMATION_MESSAGE);
                        loadReservationData();
                    }
                }
            }
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, 
                "Error: Invalid reservation ID format", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Error deleting reservation: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    } else {
        JOptionPane.showMessageDialog(this, 
            "Please select a reservation to delete", 
            "No Selection", 
            JOptionPane.WARNING_MESSAGE);
    }
    }//GEN-LAST:event_btnDeleteActionPerformed
private int showDeleteConfirmationDialog(String guestName, String roomNum, String status, String paymentStatus) {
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
    
    JLabel titleLabel = new JLabel("Delete Reservation");
    titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
    titleLabel.setForeground(Color.WHITE);
    titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
    headerPanel.add(titleLabel, BorderLayout.CENTER);
    
    // Message
    JPanel messagePanel = new JPanel();
    messagePanel.setLayout(new BoxLayout(messagePanel, BoxLayout.Y_AXIS));
    messagePanel.setBackground(Color.WHITE);
    messagePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
    
    JLabel messageLabel1 = new JLabel("Are you sure you want to delete this reservation?");
    messageLabel1.setFont(new Font("Segoe UI", Font.BOLD, 14));
    messageLabel1.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    JLabel messageLabel2 = new JLabel("Guest: " + (guestName != null ? guestName : "Unknown"));
    messageLabel2.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    messageLabel2.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    JLabel messageLabel3 = new JLabel("Room: " + (roomNum != null ? roomNum : "Unknown"));
    messageLabel3.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    messageLabel3.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    JLabel messageLabel4 = new JLabel("Status: " + (status != null ? status : "Unknown"));
    messageLabel4.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    messageLabel4.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    JLabel messageLabel5 = new JLabel("Payment: " + (paymentStatus != null ? paymentStatus : "N/A"));
    messageLabel5.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    messageLabel5.setForeground("Paid".equals(paymentStatus) ? new Color(0, 128, 0) : new Color(255, 69, 0));
    messageLabel5.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    JLabel warningLabel = new JLabel("This action cannot be undone!");
    warningLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
    warningLabel.setForeground(new Color(255, 69, 0));
    warningLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
    
    messagePanel.add(messageLabel1);
    messagePanel.add(Box.createRigidArea(new Dimension(0, 10)));
    messagePanel.add(messageLabel2);
    messagePanel.add(messageLabel3);
    messagePanel.add(messageLabel4);
    messagePanel.add(messageLabel5);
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

private int showDeleteConfirmationDialog(String guestName, String roomNum, String status) {
    return showDeleteConfirmationDialog(guestName, roomNum, status, null);
}

    private void btnRefresh1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefresh1ActionPerformed
    loadReservationData();
    txtSearch.setText("");
    JOptionPane.showMessageDialog(this, 
        "Reservation list refreshed successfully!", 
        "Refresh", 
        JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnRefresh1ActionPerformed

   private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {
        String keyword = txtSearch.getText().trim();
        String sql = "SELECT r.ReservationID, g.FirstName || ' ' || g.LastName as GuestName, " +
                    "rm.RoomNumber, r.CheckInDate, r.CheckOutDate, " +
                    "r.TotalAmount, r.ReservationStatus, u.FullName as CreatedBy " +
                    "FROM reservations r " +
                    "LEFT JOIN guests g ON r.GuestID = g.GuestID " +
                    "LEFT JOIN rooms rm ON r.RoomID = rm.RoomID " +
                    "LEFT JOIN users u ON r.UserID = u.UserID " +
                    "WHERE g.FirstName LIKE ? OR g.LastName LIKE ? OR rm.RoomNumber LIKE ? " +
                    "ORDER BY r.ReservationID DESC";
        db.displayData(sql, tblReservations, "%" + keyword + "%", "%" + keyword + "%", "%" + keyword + "%");
    }

private void btnNewBookingActionPerformed(java.awt.event.ActionEvent evt) {
    showNewBookingDialog();
}
private void styleComboBox(JComboBox<String> cmb) {
    cmb.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    cmb.setBackground(Color.WHITE);
    cmb.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
}
private void showNewBookingDialog() {
    JDialog dialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), 
                                 "New Reservation", true);
    dialog.setSize(500, 650);
    dialog.setLocationRelativeTo(this);
    dialog.setLayout(new BorderLayout());
    dialog.setResizable(false);
    
    // Header Panel
    JPanel headerPanel = new JPanel();
    headerPanel.setBackground(primaryColor);
    headerPanel.setPreferredSize(new Dimension(500, 60));
    headerPanel.setLayout(new BorderLayout());
    
    JLabel headerLabel = new JLabel("New Reservation");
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
    
    // Guest Selection
    JLabel lblGuest = new JLabel("Select Guest:*");
    lblGuest.setFont(new Font("Segoe UI", Font.BOLD, 14));
    gbc.gridx = 0; gbc.gridy = 0;
    gbc.gridwidth = 1;
    formPanel.add(lblGuest, gbc);
    
    JComboBox<String> cmbGuest = new JComboBox<>();
    loadGuests(cmbGuest);
    styleComboBox(cmbGuest);
    gbc.gridx = 1; gbc.gridy = 0;
    gbc.gridwidth = 2;
    formPanel.add(cmbGuest, gbc);
    
    // Room Selection
    JLabel lblRoom = new JLabel("Select Room:*");
    lblRoom.setFont(new Font("Segoe UI", Font.BOLD, 14));
    gbc.gridx = 0; gbc.gridy = 1;
    gbc.gridwidth = 1;
    formPanel.add(lblRoom, gbc);
    
    JComboBox<String> cmbRoom = new JComboBox<>();
    loadAvailableRooms(cmbRoom);
    styleComboBox(cmbRoom);
    gbc.gridx = 1; gbc.gridy = 1;
    gbc.gridwidth = 2;
    formPanel.add(cmbRoom, gbc);
    
    // Number of Days
    JLabel lblDays = new JLabel("Number of Nights:*");
    lblDays.setFont(new Font("Segoe UI", Font.BOLD, 14));
    gbc.gridx = 0; gbc.gridy = 2;
    gbc.gridwidth = 1;
    formPanel.add(lblDays, gbc);
    
    SpinnerNumberModel daysModel = new SpinnerNumberModel(1, 1, 30, 1);
    JSpinner spinnerDays = new JSpinner(daysModel);
    spinnerDays.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    spinnerDays.setPreferredSize(new Dimension(100, 35));
    gbc.gridx = 1; gbc.gridy = 2;
    gbc.gridwidth = 1;
    formPanel.add(spinnerDays, gbc);
    
    // Check-In Date (Fixed - Today)
    JLabel lblCheckIn = new JLabel("Check-In Date:");
    lblCheckIn.setFont(new Font("Segoe UI", Font.BOLD, 14));
    gbc.gridx = 0; gbc.gridy = 3;
    gbc.gridwidth = 1;
    formPanel.add(lblCheckIn, gbc);
    
    LocalDate today = LocalDate.now();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd-yyyy");
    JTextField txtCheckIn = new JTextField(today.format(formatter));
    txtCheckIn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    txtCheckIn.setEditable(false);
    txtCheckIn.setBackground(new Color(240, 240, 240));
    txtCheckIn.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(180, 180, 180)),
        BorderFactory.createEmptyBorder(8, 12, 8, 12)
    ));
    gbc.gridx = 1; gbc.gridy = 3;
    gbc.gridwidth = 2;
    formPanel.add(txtCheckIn, gbc);
    
    // Check-Out Date (Calculated)
    JLabel lblCheckOut = new JLabel("Check-Out Date:");
    lblCheckOut.setFont(new Font("Segoe UI", Font.BOLD, 14));
    gbc.gridx = 0; gbc.gridy = 4;
    gbc.gridwidth = 1;
    formPanel.add(lblCheckOut, gbc);
    
    JTextField txtCheckOut = new JTextField();
    txtCheckOut.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    txtCheckOut.setEditable(false);
    txtCheckOut.setBackground(new Color(240, 240, 240));
    txtCheckOut.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(180, 180, 180)),
        BorderFactory.createEmptyBorder(8, 12, 8, 12)
    ));
    gbc.gridx = 1; gbc.gridy = 4;
    gbc.gridwidth = 2;
    formPanel.add(txtCheckOut, gbc);
    
    // Price per Night
    JLabel lblPricePerNight = new JLabel("Price per Night:");
    lblPricePerNight.setFont(new Font("Segoe UI", Font.BOLD, 14));
    gbc.gridx = 0; gbc.gridy = 5;
    gbc.gridwidth = 1;
    formPanel.add(lblPricePerNight, gbc);
    
    JTextField txtPricePerNight = new JTextField();
    txtPricePerNight.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    txtPricePerNight.setEditable(false);
    txtPricePerNight.setBackground(new Color(240, 240, 240));
    txtPricePerNight.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(180, 180, 180)),
        BorderFactory.createEmptyBorder(8, 12, 8, 12)
    ));
    gbc.gridx = 1; gbc.gridy = 5;
    gbc.gridwidth = 2;
    formPanel.add(txtPricePerNight, gbc);
    
    // Total Amount
    JLabel lblTotal = new JLabel("Total Amount:");
    lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 14));
    lblTotal.setForeground(primaryColor);
    gbc.gridx = 0; gbc.gridy = 6;
    gbc.gridwidth = 1;
    formPanel.add(lblTotal, gbc);
    
    JTextField txtTotal = new JTextField();
    txtTotal.setFont(new Font("Segoe UI", Font.BOLD, 16));
    txtTotal.setForeground(primaryColor);
    txtTotal.setEditable(false);
    txtTotal.setBackground(new Color(240, 240, 240));
    txtTotal.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(primaryColor, 1),
        BorderFactory.createEmptyBorder(8, 12, 8, 12)
    ));
    gbc.gridx = 1; gbc.gridy = 6;
    gbc.gridwidth = 2;
    formPanel.add(txtTotal, gbc);
    
    // Required fields note
    JLabel lblRequired = new JLabel("* Required fields");
    lblRequired.setFont(new Font("Segoe UI", Font.ITALIC, 11));
    lblRequired.setForeground(new Color(150, 150, 150));
    gbc.gridx = 0; gbc.gridy = 7;
    gbc.gridwidth = 3;
    gbc.insets = new Insets(15, 10, 5, 10);
    formPanel.add(lblRequired, gbc);
    
    // Button Panel
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
    buttonPanel.setBackground(Color.WHITE);
    buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
    
    JButton btnCreate = new JButton("CREATE RESERVATION");
    JButton btnCancel = new JButton("CANCEL");
    
    styleDialogButton(btnCreate, successColor, Color.WHITE);
    styleDialogButton(btnCancel, Color.GRAY, Color.WHITE);
    
    // Update calculations when room or days change
    Runnable updateCalculations = () -> {
        String selectedRoom = (String) cmbRoom.getSelectedItem();
        if (selectedRoom != null && !selectedRoom.isEmpty()) {
            int days = (Integer) spinnerDays.getValue();
            String[] parts = selectedRoom.split(" - ");
            String roomNum = parts[0];
            
            String sql = "SELECT Price FROM rooms WHERE RoomNumber = ?";
            try (ResultSet rs = db.getData(sql, roomNum)) {
                if (rs != null && rs.next()) {
                    double price = rs.getDouble("Price");
                    txtPricePerNight.setText("₱" + String.format("%,.2f", price));
                    
                    double total = price * days;
                    txtTotal.setText("₱" + String.format("%,.2f", total));
                    
                    // Calculate checkout date
                    LocalDate checkOut = today.plusDays(days);
                    txtCheckOut.setText(checkOut.format(formatter));
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    };
    
    cmbRoom.addActionListener(e -> updateCalculations.run());
    spinnerDays.addChangeListener(e -> updateCalculations.run());
    
    btnCreate.addActionListener(e -> {
        String guest = (String) cmbGuest.getSelectedItem();
        String room = (String) cmbRoom.getSelectedItem();
        int days = (Integer) spinnerDays.getValue();
        
        if (guest == null || room == null) {
            JOptionPane.showMessageDialog(dialog, "Please select guest and room");
            return;
        }
        
        int guestId = Integer.parseInt(guest.split(" - ")[0]);
        String roomNum = room.split(" - ")[0];
        
        // Get check-in and check-out dates
        String checkInDate = today.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        LocalDate checkOut = today.plusDays(days);
        String checkOutDate = checkOut.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        
        // Get room details
        String roomSql = "SELECT RoomID, Price FROM rooms WHERE RoomNumber = ?";
        ResultSet rs = null;
        int roomId = -1;
        double price = 0;
        try {
            rs = db.getData(roomSql, roomNum);
            if (rs != null && rs.next()) {
                roomId = rs.getInt("RoomID");
                price = rs.getDouble("Price");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception ex) {}
        }
        
        double totalAmount = price * days;
        
        String sql = "INSERT INTO reservations (GuestID, RoomID, UserID, CheckInDate, CheckOutDate, TotalAmount, ReservationStatus) " +
                    "VALUES (?, ?, ?, ?, ?, ?, 'Confirmed')";
        
        if (db.addRecord(sql, guestId, roomId, Session.getUserID(), checkInDate, checkOutDate, totalAmount)) {
            JOptionPane.showMessageDialog(dialog, 
                "Reservation created successfully!\n\n" +
                "Guest: " + guest.split(" - ")[1] + "\n" +
                "Room: " + roomNum + "\n" +
                "Check-In: " + checkInDate + "\n" +
                "Check-Out: " + checkOutDate + "\n" +
                "Nights: " + days + "\n" +
                "Total Amount: ₱" + String.format("%,.2f", totalAmount),
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
            dialog.dispose();
            loadReservationData();
        }
    });
    
    btnCancel.addActionListener(e -> dialog.dispose());
    
    buttonPanel.add(btnCreate);
    buttonPanel.add(btnCancel);
    
    gbc.gridx = 0; gbc.gridy = 8;
    gbc.gridwidth = 3;
    formPanel.add(buttonPanel, gbc);
    
    dialog.add(headerPanel, BorderLayout.NORTH);
    dialog.add(formPanel, BorderLayout.CENTER);
    dialog.setVisible(true);
}

// Update btnCheckInActionPerformed
private void btnCheckInActionPerformed(java.awt.event.ActionEvent evt) {
    int row = tblReservations.getSelectedRow();
    if (row >= 0) {
        int resId = Integer.parseInt(tblReservations.getValueAt(row, 0).toString());
        String status = tblReservations.getValueAt(row, 6).toString();
        String roomNum = tblReservations.getValueAt(row, 2).toString();
        
        if (!"Confirmed".equals(status)) {
            JOptionPane.showMessageDialog(this, "Only confirmed reservations can be checked in");
            return;
        }
        
        int confirm = showConfirmDialog("Check In", "\nRoom " + roomNum + "  will marked as Occupied");
        
        if (confirm == JOptionPane.YES_OPTION) {
            // Update reservation status to CheckedIn and set check-in date to today
            LocalDate today = LocalDate.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            String checkInDate = today.format(formatter);
            
            String sql = "UPDATE reservations SET ReservationStatus = 'CheckedIn', CheckInDate = ? WHERE ReservationID = ?";
            if (db.updateRecord(sql, checkInDate, resId)) {
                // Update room status to Occupied
                String roomSql = "UPDATE rooms SET Status = 'Occupied' WHERE RoomNumber = ?";
                db.updateRecord(roomSql, roomNum);
                
                JOptionPane.showMessageDialog(this, "Guest checked in successfully!\nCheck-In Date: " + checkInDate);
                loadReservationData();
            }
        }
    } else {
        JOptionPane.showMessageDialog(this, "Please select a reservation");
    }
}

    private void loadGuests(JComboBox<String> cmb) {
        String sql = "SELECT GuestID, FirstName || ' ' || LastName as FullName FROM guests ORDER BY FullName";
        ResultSet rs = null;
        try {
            rs = db.getData(sql);
            while (rs != null && rs.next()) {
                cmb.addItem(rs.getInt("GuestID") + " - " + rs.getString("FullName"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
        }
    }
    
    private void loadAvailableRooms(JComboBox<String> cmb) {
        String sql = "SELECT RoomNumber, Category, Price FROM rooms WHERE Status = 'Available' ORDER BY RoomNumber";
        ResultSet rs = null;
        try {
            rs = db.getData(sql);
            while (rs != null && rs.next()) {
                cmb.addItem(rs.getString("RoomNumber") + " - " + rs.getString("Category") + 
                           " (₱" + rs.getString("Price") + "/night)");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
        }
    }
private void btnCheckOutActionPerformed(java.awt.event.ActionEvent evt) {
    int row = tblReservations.getSelectedRow();
    if (row >= 0) {
        int resId = Integer.parseInt(tblReservations.getValueAt(row, 0).toString());
        String status = tblReservations.getValueAt(row, 6).toString();
        String roomNum = tblReservations.getValueAt(row, 2).toString();
        String checkInDate = tblReservations.getValueAt(row, 3).toString();
        String checkOutDate = tblReservations.getValueAt(row, 4).toString();
        String guestName = tblReservations.getValueAt(row, 1).toString();
        String currentAmount = tblReservations.getValueAt(row, 5).toString();
        
        if (!"CheckedIn".equals(status)) {
            JOptionPane.showMessageDialog(this, "Only checked-in reservations can be checked out");
            return;
        }
        
        // Check if payment is completed
        String paymentSql = "SELECT PaymentStatus FROM transactions WHERE ReservationID = ?";
        ResultSet rs = null;
        String paymentStatus = null;
        try {
            rs = db.getData(paymentSql, resId);
            if (rs != null && rs.next()) {
                paymentStatus = rs.getString("PaymentStatus");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
        }
        
        // If no payment record exists or payment is not Paid, prevent check-out
        if (paymentStatus == null) {
            JOptionPane.showMessageDialog(this, 
                "Cannot check out: No payment record found for this reservation.\n" +
                "Please process payment first.",
                "Payment Required",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (!"Paid".equals(paymentStatus)) {
            JOptionPane.showMessageDialog(this, 
                "Cannot check out: Payment is still " + paymentStatus + ".\n" +
                "Please wait for admin to authorize the payment.",
                "Payment Pending",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Calculate nights from the original reservation dates
        LocalDate checkIn = LocalDate.parse(checkInDate);
        LocalDate checkOut = LocalDate.parse(checkOutDate);
        long nights = java.time.temporal.ChronoUnit.DAYS.between(checkIn, checkOut);
        if (nights < 1) nights = 1;
        
        // Get room price
        String priceSql = "SELECT Price FROM rooms WHERE RoomNumber = ?";
        ResultSet priceRs = null;
        double price = 0;
        try {
            priceRs = db.getData(priceSql, roomNum);
            if (priceRs != null && priceRs.next()) {
                price = priceRs.getDouble("Price");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (priceRs != null) priceRs.close(); } catch (Exception e) {}
        }
        
        double totalAmount = price * nights;
        
        int confirm = showConfirmDialog("Check Out", 
            "Check out this guest?\n" +
            "Guest: " + guestName + "\n" +
            "Room: " + roomNum + "\n" +
            "Check-In: " + checkInDate + "\n" +
            "Check-Out: " + checkOutDate + "\n" +
            "Nights: " + nights + "\n" +
            "Total Amount: ₱" + String.format("%,.2f", totalAmount) + "\n" +
            "Payment Status: PAID\n\n" +
            "Room will be set to Available.");
        
        if (confirm == JOptionPane.YES_OPTION) {
            String sql = "UPDATE reservations SET ReservationStatus = 'Completed', TotalAmount = ? WHERE ReservationID = ?";
            if (db.updateRecord(sql, totalAmount, resId)) {
                // Update room to Available
                String updateRoom = "UPDATE rooms SET Status = 'Available' WHERE RoomNumber = ?";
                db.updateRecord(updateRoom, roomNum);
                
                JOptionPane.showMessageDialog(this, 
                    "Guest checked out successfully!\n\n" +
                    "Guest: " + guestName + "\n" +
                    "Room: " + roomNum + "\n" +
                    "Check-In: " + checkInDate + "\n" +
                    "Check-Out: " + checkOutDate + "\n" +
                    "Nights: " + nights + "\n" +
                    "Total Amount: ₱" + String.format("%,.2f", totalAmount) + "\n\n" +
                    "Room " + roomNum + " is now Available.",
                    "Check Out Successful",
                    JOptionPane.INFORMATION_MESSAGE);
                loadReservationData();
            }
        }
    } else {
        JOptionPane.showMessageDialog(this, "Please select a reservation");
    }
}

private int showConfirmDialog(String title, String message) {
    JDialog confirmDialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), 
                                       title, true);
    confirmDialog.setSize(350, 180);
    confirmDialog.setLocationRelativeTo(this);
    confirmDialog.setLayout(new BorderLayout());
    confirmDialog.setUndecorated(true);
    
    JPanel mainPanel = new JPanel(new BorderLayout());
    mainPanel.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(primaryColor, 2),
        BorderFactory.createEmptyBorder(15, 15, 15, 15)
    ));
    mainPanel.setBackground(Color.WHITE);
    
    JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
    headerPanel.setBackground(Color.WHITE);
    
    JLabel titleLabel = new JLabel(title);
    titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
    titleLabel.setForeground(primaryColor);
    headerPanel.add(titleLabel);
    
    JPanel messagePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
    messagePanel.setBackground(Color.WHITE);
    
    JLabel messageLabel = new JLabel("<html><center>" + message + "</center></html>");
    messageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    messagePanel.add(messageLabel);
    
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
    buttonPanel.setBackground(Color.WHITE);
    
    JButton btnYes = new JButton("YES");
    JButton btnNo = new JButton("NO");
    
    // Style Yes button
    btnYes.setBackground(successColor);
    btnYes.setForeground(Color.WHITE);
    btnYes.setFont(new Font("Segoe UI", Font.BOLD, 14));
    btnYes.setFocusPainted(false);
    btnYes.setBorder(BorderFactory.createEmptyBorder(8, 25, 8, 25));
    btnYes.setCursor(new Cursor(Cursor.HAND_CURSOR));
    
    // Style No button
    btnNo.setBackground(Color.GRAY);
    btnNo.setForeground(Color.WHITE);
    btnNo.setFont(new Font("Segoe UI", Font.BOLD, 14));
    btnNo.setFocusPainted(false);
    btnNo.setBorder(BorderFactory.createEmptyBorder(8, 25, 8, 25));
    btnNo.setCursor(new Cursor(Cursor.HAND_CURSOR));
    
    // Hover effects
    btnYes.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent e) {
            btnYes.setBackground(successColor.brighter());
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent e) {
            btnYes.setBackground(successColor);
        }
    });
    
    btnNo.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent e) {
            btnNo.setBackground(Color.GRAY.brighter());
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent e) {
            btnNo.setBackground(Color.GRAY);
        }
    });
    
    final int[] result = new int[]{JOptionPane.NO_OPTION};
    
    btnYes.addActionListener(e -> {
        result[0] = JOptionPane.YES_OPTION;
        confirmDialog.dispose();
    });
    
    btnNo.addActionListener(e -> {
        result[0] = JOptionPane.NO_OPTION;
        confirmDialog.dispose();
    });
    
    buttonPanel.add(btnYes);
    buttonPanel.add(btnNo);
    
    mainPanel.add(headerPanel, BorderLayout.NORTH);
    mainPanel.add(messagePanel, BorderLayout.CENTER);
    mainPanel.add(buttonPanel, BorderLayout.SOUTH);
    
    confirmDialog.add(mainPanel);
    confirmDialog.setVisible(true);
    
    return result[0];
}

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {
        int row = tblReservations.getSelectedRow();
        if (row >= 0) {
            int resId = Integer.parseInt(tblReservations.getValueAt(row, 0).toString());
            String status = tblReservations.getValueAt(row, 6).toString();
            
            if ("Completed".equals(status) || "Cancelled".equals(status)) {
                JOptionPane.showMessageDialog(this, "This reservation cannot be cancelled");
                return;
            }
            
            String roomNum = tblReservations.getValueAt(row, 2).toString();
            String roomSql = "SELECT RoomID FROM rooms WHERE RoomNumber = ?";
            ResultSet rs = null;
            int roomId = -1;
            try {
                rs = db.getData(roomSql, roomNum);
                if (rs != null && rs.next()) {
                    roomId = rs.getInt("RoomID");
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                try { if (rs != null) rs.close(); } catch (Exception e) {}
            }
            
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Cancel this reservation?", "Confirm Cancellation", JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                String sql = "UPDATE reservations SET ReservationStatus = 'Cancelled' WHERE ReservationID = ?";
                if (db.updateRecord(sql, resId)) {
                    String updateRoom = "UPDATE rooms SET Status = 'Available' WHERE RoomID = ?";
                    db.updateRecord(updateRoom, roomId);
                    
                    JOptionPane.showMessageDialog(this, "Reservation cancelled successfully!");
                    loadReservationData();
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a reservation");
        }
    }

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {
        loadReservationData();
        txtSearch.setText("");
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnCheckIn;
    private javax.swing.JButton btnCheckOut;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnNewBooking;
    private javax.swing.JButton btnRefresh1;
    private javax.swing.JButton btnSearch;
    private javax.swing.JPanel buttonPanel;
    private javax.swing.JPanel buttonPanel1;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JPanel searchPanel;
    private javax.swing.JTable tblReservations;
    private javax.swing.JPanel topPanel;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}