package Forms;

import Config.Session;
import Config.config;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.ResultSet;
import javax.swing.*;

public class TransactionManagement extends javax.swing.JPanel {
    
    private config db = new config();
    private Color primaryColor = new Color(0, 102, 204);
    
    public TransactionManagement() {
        initComponents();
        styleComponents();
        loadTransactionData();
    }
    
   private void loadTransactionData() {
    String sql = "SELECT t.TransactionID, r.ReservationID, " +
                "COALESCE(t.GuestName, g.FirstName || ' ' || g.LastName) as GuestName, " +
                "COALESCE(t.RoomNumber, rm.RoomNumber) as RoomNumber, " +
                "t.AmountPaid, t.PaymentMethod, t.PaymentStatus, " +
                "t.ReceiptNumber, t.PaymentDate, " +
                "COALESCE(t.StaffName, u.FullName) as ProcessedBy " +
                "FROM transactions t " +
                "LEFT JOIN reservations r ON t.ReservationID = r.ReservationID " +
                "LEFT JOIN guests g ON r.GuestID = g.GuestID " +
                "LEFT JOIN rooms rm ON r.RoomID = rm.RoomID " +
                "LEFT JOIN users u ON t.UserID = u.UserID " +
                "ORDER BY t.TransactionID DESC";
    db.displayData(sql, tblTransactions);
}
    
    private void styleComponents() {
        setBackground(Color.WHITE);
        
        txtSearch.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        
        styleButton(btnNewPayment, new Color(0, 128, 0), Color.WHITE);
        styleButton(btnAuthorize, primaryColor, Color.WHITE);
        styleButton(btnViewReceipt, new Color(255, 140, 0), Color.WHITE);
        styleButton(btnRefresh, new Color(100, 100, 100), Color.WHITE);
        styleButton(btnSearch, primaryColor, Color.WHITE);
        
        tblTransactions.setRowHeight(30);
        tblTransactions.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tblTransactions.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tblTransactions.getTableHeader().setBackground(primaryColor);
        tblTransactions.getTableHeader().setForeground(Color.WHITE);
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
        btnNewPayment = new javax.swing.JButton();
        btnAuthorize = new javax.swing.JButton();
        btnViewReceipt = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        scrollPane = new javax.swing.JScrollPane();
        tblTransactions = new javax.swing.JTable();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setLayout(new java.awt.BorderLayout(10, 10));

        topPanel.setLayout(new java.awt.BorderLayout());

        searchPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 5));

        lblSearch.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblSearch.setText("Search Transaction:");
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

        btnNewPayment.setText("NEW PAYMENT");
        btnNewPayment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNewPaymentActionPerformed(evt);
            }
        });
        buttonPanel.add(btnNewPayment);

        btnAuthorize.setText("AUTHORIZE");
        btnAuthorize.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAuthorizeActionPerformed(evt);
            }
        });
        buttonPanel.add(btnAuthorize);

        btnViewReceipt.setText("VIEW RECEIPT");
        btnViewReceipt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewReceiptActionPerformed(evt);
            }
        });
        buttonPanel.add(btnViewReceipt);

        btnRefresh.setText("REFRESH");
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
            }
        });
        buttonPanel.add(btnRefresh);

        topPanel.add(buttonPanel, java.awt.BorderLayout.SOUTH);

        add(topPanel, java.awt.BorderLayout.NORTH);

        tblTransactions.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Trans ID", "Res ID", "Guest", "Room", "Amount (₱)", "Method", "Status", "Receipt #", "Date", "Processed By"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollPane.setViewportView(tblTransactions);

        add(scrollPane, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

   private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {
        String keyword = txtSearch.getText().trim();
        String sql = "SELECT t.TransactionID, r.ReservationID, g.FirstName || ' ' || g.LastName as GuestName, " +
                    "rm.RoomNumber, t.AmountPaid, t.PaymentMethod, t.PaymentStatus, " +
                    "t.ReceiptNumber, t.PaymentDate, u.FullName as ProcessedBy " +
                    "FROM transactions t " +
                    "LEFT JOIN reservations r ON t.ReservationID = r.ReservationID " +
                    "LEFT JOIN guests g ON r.GuestID = g.GuestID " +
                    "LEFT JOIN rooms rm ON r.RoomID = rm.RoomID " +
                    "LEFT JOIN users u ON t.UserID = u.UserID " +
                    "WHERE g.FirstName LIKE ? OR g.LastName LIKE ? OR rm.RoomNumber LIKE ? OR t.ReceiptNumber LIKE ? " +
                    "ORDER BY t.TransactionID DESC";
        db.displayData(sql, tblTransactions, "%" + keyword + "%", "%" + keyword + "%", 
                      "%" + keyword + "%", "%" + keyword + "%");
    }
    
    private void showReceipt(int transactionId, String receiptNumber) {
        JFrame receiptFrame = new JFrame("Official Receipt");
        receiptFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        receiptFrame.setSize(500, 600);
        receiptFrame.setLocationRelativeTo(this);
        
        ReceiptPanel receiptPanel = new ReceiptPanel(transactionId, receiptNumber);
        receiptFrame.add(receiptPanel);
        receiptFrame.setVisible(true);
    }

    private void btnViewReceiptActionPerformed(java.awt.event.ActionEvent evt) {
        int row = tblTransactions.getSelectedRow();
        if (row >= 0) {
            String status = tblTransactions.getValueAt(row, 6).toString();
            if (!"Paid".equals(status)) {
                JOptionPane.showMessageDialog(this, "Receipt not available - payment not completed");
                return;
            }
            
            int transactionId = Integer.parseInt(tblTransactions.getValueAt(row, 0).toString());
            String receiptNum = tblTransactions.getValueAt(row, 7).toString();
            
            showReceipt(transactionId, receiptNum);
        } else {
            JOptionPane.showMessageDialog(this, "Please select a transaction to view receipt");
        }
    }

    private void btnNewPaymentActionPerformed(java.awt.event.ActionEvent evt) {
        JDialog dialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), 
                                     "Process Payment", true);
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Reservation selection
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Select Reservation:"), gbc);
        
        JComboBox<String> cmbReservation = new JComboBox<>();
        loadUnpaidReservations(cmbReservation);
        gbc.gridx = 1; gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(cmbReservation, gbc);
        
        // Amount
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.gridwidth = 1;
        panel.add(new JLabel("Amount (₱):"), gbc);
        
        JTextField txtAmount = new JTextField(15);
        txtAmount.setEditable(false);
        gbc.gridx = 1; gbc.gridy = 1;
        gbc.gridwidth = 2;
        panel.add(txtAmount, gbc);
        
        // Payment method
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.gridwidth = 1;
        panel.add(new JLabel("Payment Method:"), gbc);
        
        JComboBox<String> cmbMethod = new JComboBox<>(new String[]{"Cash", "Credit Card", "Online", "Bank Transfer"});
        gbc.gridx = 1; gbc.gridy = 2;
        gbc.gridwidth = 2;
        panel.add(cmbMethod, gbc);
        
        // Update amount when reservation is selected
        cmbReservation.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                String selected = (String) cmbReservation.getSelectedItem();
                if (selected != null && !selected.isEmpty()) {
                    String[] parts = selected.split(" - ");
                    int resId = Integer.parseInt(parts[0]);
                    
                    String sql = "SELECT TotalAmount FROM reservations WHERE ReservationID = ?";
                    ResultSet rs = null;
                    try {
                        rs = db.getData(sql, resId);
                        if (rs != null && rs.next()) {
                            txtAmount.setText(rs.getString("TotalAmount"));
                        }
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    } finally {
                        try { if (rs != null) rs.close(); } catch (Exception ex) {}
                    }
                }
            }
        });
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton btnProcess = new JButton("Process Payment");
        JButton btnCancel = new JButton("Cancel");
        
        btnProcess.setBackground(primaryColor);
        btnProcess.setForeground(Color.WHITE);
        btnCancel.setBackground(Color.GRAY);
        btnCancel.setForeground(Color.WHITE);
        
        btnProcess.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                String selected = (String) cmbReservation.getSelectedItem();
                String amount = txtAmount.getText();
                String method = (String) cmbMethod.getSelectedItem();

                if (selected == null) {
                    JOptionPane.showMessageDialog(dialog, "Please select a reservation");
                    return;
                }

                int resId = Integer.parseInt(selected.split(" - ")[0]);

                // Get current names for storage
                String getNamesSql = "SELECT g.FirstName || ' ' || g.LastName as Guest, rm.RoomNumber, u.FullName as Staff " +
                                    "FROM reservations r " +
                                    "LEFT JOIN guests g ON r.GuestID = g.GuestID " +
                                    "LEFT JOIN rooms rm ON r.RoomID = rm.RoomID " +
                                    "LEFT JOIN users u ON u.UserID = ? " +
                                    "WHERE r.ReservationID = ?";
                ResultSet rs = null;
                String guestName = "";
                String roomNumber = "";
                String staffName = Session.getFullName();

                try {
                    rs = db.getData(getNamesSql, Session.getUserID(), resId);
                    if (rs != null && rs.next()) {
                        guestName = rs.getString("Guest");
                        roomNumber = rs.getString("RoomNumber"); // Fixed: changed from "Room" to "RoomNumber"
                        // staffName = rs.getString("Staff"); // Optional: use this if you want from DB
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                } finally {
                    try { if (rs != null) rs.close(); } catch (Exception ex) {}
                }

                // Set payment status based on role
                String status = Session.isAdmin() ? "Paid" : "Pending";
                String receiptNum = Session.isAdmin() ? db.generateReceiptNumber() : null;

                String sql = "INSERT INTO transactions (ReservationID, UserID, AmountPaid, PaymentMethod, PaymentStatus, ReceiptNumber, GuestName, RoomNumber, StaffName) " +
                            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

                if (db.addRecord(sql, resId, Session.getUserID(), Double.parseDouble(amount), method, status, receiptNum, guestName, roomNumber, staffName)) {
                    JOptionPane.showMessageDialog(dialog, 
                        status.equals("Paid") ? "Payment processed successfully!" : 
                        "Payment submitted for approval");
                    dialog.dispose();
                    loadTransactionData();
                }
            }
        });

        btnCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                dialog.dispose();
            }
        });
        
        buttonPanel.add(btnProcess);
        buttonPanel.add(btnCancel);
        
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 3;
        panel.add(buttonPanel, gbc);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }
    
    private void loadUnpaidReservations(JComboBox<String> cmb) {
        String sql = "SELECT r.ReservationID, g.FirstName || ' ' || g.LastName as GuestName, " +
                    "rm.RoomNumber, r.TotalAmount " +
                    "FROM reservations r " +
                    "LEFT JOIN guests g ON r.GuestID = g.GuestID " +
                    "LEFT JOIN rooms rm ON r.RoomID = rm.RoomID " +
                    "WHERE r.ReservationID NOT IN (SELECT ReservationID FROM transactions WHERE PaymentStatus = 'Paid') " +
                    "AND r.ReservationStatus IN ('Confirmed', 'CheckedIn') " +
                    "ORDER BY r.ReservationID";
        ResultSet rs = null;
        try {
            rs = db.getData(sql);
            while (rs != null && rs.next()) {
                cmb.addItem(rs.getInt("ReservationID") + " - " + rs.getString("GuestName") + 
                           " (Room " + rs.getString("RoomNumber") + ")");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
        }
    }

    private void btnAuthorizeActionPerformed(java.awt.event.ActionEvent evt) {
        if (!Session.isAdmin()) {
            JOptionPane.showMessageDialog(this, "Only administrators can authorize transactions");
            return;
        }
        
        int row = tblTransactions.getSelectedRow();
        if (row >= 0) {
            String status = tblTransactions.getValueAt(row, 6).toString();
            if (!"Pending".equals(status)) {
                JOptionPane.showMessageDialog(this, "This transaction is not pending");
                return;
            }
            
            int transId = Integer.parseInt(tblTransactions.getValueAt(row, 0).toString());
            String guest = tblTransactions.getValueAt(row, 2).toString();
            
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Authorize payment for " + guest + "?", "Authorize Transaction", 
                JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                String receiptNum = db.generateReceiptNumber();
                String sql = "UPDATE transactions SET PaymentStatus = 'Paid', ReceiptNumber = ? " +
                            "WHERE TransactionID = ?";
                
                if (db.updateRecord(sql, receiptNum, transId)) {
                    JOptionPane.showMessageDialog(this, "Transaction authorized successfully!\nReceipt #: " + receiptNum);
                    loadTransactionData();
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a transaction to authorize");
        }
    }

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {
        loadTransactionData();
        txtSearch.setText("");
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAuthorize;
    private javax.swing.JButton btnNewPayment;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnViewReceipt;
    private javax.swing.JPanel buttonPanel;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JPanel searchPanel;
    private javax.swing.JTable tblTransactions;
    private javax.swing.JPanel topPanel;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}