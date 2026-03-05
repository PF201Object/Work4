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
    button.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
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
        styleButton(btnRefresh, new Color(100, 100, 100), Color.WHITE);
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
        buttonPanel = new javax.swing.JPanel();
        btnNewBooking = new javax.swing.JButton();
        btnCheckIn = new javax.swing.JButton();
        btnCheckOut = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        scrollPane = new javax.swing.JScrollPane();
        tblReservations = new javax.swing.JTable();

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

        buttonPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 5));

        btnNewBooking.setText("NEW BOOKING");
        btnNewBooking.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNewBookingActionPerformed(evt);
            }
        });
        buttonPanel.add(btnNewBooking);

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

        btnRefresh.setText("REFRESH");
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
            }
        });
        buttonPanel.add(btnRefresh);

        topPanel.add(buttonPanel, java.awt.BorderLayout.SOUTH);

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
    }// </editor-fold>//GEN-END:initComponents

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
    dialog.setSize(450, 350);
    dialog.setLocationRelativeTo(this);
    dialog.setLayout(new BorderLayout());
    
    JPanel headerPanel = new JPanel();
    headerPanel.setBackground(primaryColor);
    headerPanel.setPreferredSize(new Dimension(450, 50));
    JLabel headerLabel = new JLabel("New Reservation");
    headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
    headerLabel.setForeground(Color.WHITE);
    headerPanel.add(headerLabel);
    
    JPanel formPanel = new JPanel(new GridBagLayout());
    formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    formPanel.setBackground(Color.WHITE);
    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(8, 8, 8, 8);
    gbc.fill = GridBagConstraints.HORIZONTAL;
    
    JComboBox<String> cmbGuest = new JComboBox<>();
    JComboBox<String> cmbRoom = new JComboBox<>();
    
    loadGuests(cmbGuest);
    loadAvailableRooms(cmbRoom);
    
    styleComboBox(cmbGuest);
    styleComboBox(cmbRoom);
    
    gbc.gridx = 0; gbc.gridy = 0;
    formPanel.add(new JLabel("Select Guest:*"), gbc);
    gbc.gridx = 1;
    formPanel.add(cmbGuest, gbc);
    
    gbc.gridx = 0; gbc.gridy = 1;
    formPanel.add(new JLabel("Select Room:*"), gbc);
    gbc.gridx = 1;
    formPanel.add(cmbRoom, gbc);
    
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
    buttonPanel.setBackground(Color.WHITE);
    
    JButton btnCreate = new JButton("CREATE RESERVATION");
    JButton btnCancel = new JButton("CANCEL");
    
    styleDialogButton(btnCreate, successColor, Color.WHITE);
    styleDialogButton(btnCancel, Color.GRAY, Color.WHITE);
    
    btnCreate.addActionListener(e -> {
        String guest = (String) cmbGuest.getSelectedItem();
        String room = (String) cmbRoom.getSelectedItem();
        
        if (guest == null || room == null) {
            JOptionPane.showMessageDialog(dialog, "Please select guest and room");
            return;
        }
        
        int guestId = Integer.parseInt(guest.split(" - ")[0]);
        String roomNum = room.split(" - ")[0];
        
        // Get current date for check-in
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String checkInDate = today.format(formatter);
        String checkOutDate = ""; // Will be set during check-out
        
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
        
        // Initial total is just the room price (1 night minimum)
        double totalAmount = price;
        
        String sql = "INSERT INTO reservations (GuestID, RoomID, UserID, CheckInDate, CheckOutDate, TotalAmount, ReservationStatus) " +
                    "VALUES (?, ?, ?, ?, ?, ?, 'Confirmed')";
        
        if (db.addRecord(sql, guestId, roomId, Session.getUserID(), checkInDate, checkOutDate, totalAmount)) {
            JOptionPane.showMessageDialog(dialog, "Reservation created successfully!\nCheck-In Date: " + checkInDate);
            dialog.dispose();
            loadReservationData();
        }
    });
    
    btnCancel.addActionListener(e -> dialog.dispose());
    
    buttonPanel.add(btnCreate);
    buttonPanel.add(btnCancel);
    
    gbc.gridx = 0; gbc.gridy = 2;
    gbc.gridwidth = 2;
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
        String guestName = tblReservations.getValueAt(row, 1).toString();
        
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
        
        int confirm = showConfirmDialog("Check Out", 
            "Check out this guest?\n" +
            "Guest: " + guestName + "\n" +
            "Room: " + roomNum + "\n" +
            "Payment Status: PAID\n\n" +
            "Room will be set to Available.");
        
        if (confirm == JOptionPane.YES_OPTION) {
            // Calculate total amount based on nights stayed
            LocalDate checkIn = LocalDate.parse(checkInDate);
            LocalDate today = LocalDate.now();
            long nights = java.time.temporal.ChronoUnit.DAYS.between(checkIn, today);
            if (nights < 1) nights = 1; // Minimum 1 night
            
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
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            String checkOutDate = today.format(formatter);
            
            String sql = "UPDATE reservations SET ReservationStatus = 'Completed', CheckOutDate = ?, TotalAmount = ? WHERE ReservationID = ?";
            if (db.updateRecord(sql, checkOutDate, totalAmount, resId)) {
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
    private javax.swing.JButton btnNewBooking;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnSearch;
    private javax.swing.JPanel buttonPanel;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JPanel searchPanel;
    private javax.swing.JTable tblReservations;
    private javax.swing.JPanel topPanel;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}