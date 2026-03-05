package Forms;

import Config.Session;
import Config.config;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.*;

public class DashboardPanel extends javax.swing.JPanel {
    
    private config db = new config();
    private Color primaryColor = new Color(0, 102, 204);
    private Color successColor = new Color(0, 128, 0);
    private Color warningColor = new Color(255, 140, 0);
    private Color dangerColor = new Color(255, 69, 0);
    private Color infoColor = new Color(0, 153, 204);
    
    public DashboardPanel() {
        initComponents();
        styleComponents();
        fetchRoomStats();
    }
    
    private void styleComponents() {
        setPreferredSize(new Dimension(700, 500));
        setMaximumSize(new Dimension(700, 500));
        setMinimumSize(new Dimension(700, 500));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
       
        
        // Style features title
        featuresTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        featuresTitle.setForeground(primaryColor);
        
        titlePanel.setBackground(Color.WHITE);
        
        // Style stat cards (without emojis)
        styleStatCard(cardTotal, iconTotal, valueTotal, titleTotal, "Rooms: ", primaryColor, "Total Rooms");
        styleStatCard(cardAvailable, iconAvailable, valueAvailable, titleAvailable, "Available: ", successColor, "Total Available");
        styleStatCard(cardOccupied, iconOccupied, valueOccupied, titleOccupied, "Occupied: ", dangerColor, "Total Occupied");
        styleStatCard(cardMaintenance, iconMaintenance, valueMaintenance, titleMaintenance, "Maintenance: ", new Color(128, 128, 128), "Total Maintenance");
        
        // Style feature cards (without emojis)
        styleFeatureCard(cardUser, iconUser, titleUser, descUser, "USR", "User Management", 
            "Create and manage staff accounts with role-based access control", primaryColor);
        styleFeatureCard(cardRoom, iconRoom, titleRoom, descRoom, "ROM", "Room Management", 
            "Track room status: Available, Occupied, Cleaning, Maintenance", successColor);
        styleFeatureCard(cardGuest, iconGuest, titleGuest, descGuest, "GST", "Guest Management", 
            "Store guest information and identity details securely", infoColor);
        styleFeatureCard(cardReservation, iconReservation, titleReservation, descReservation, "RES", "Reservations", 
            "Manage bookings from check-in to check-out seamlessly", warningColor);
        styleFeatureCard(cardTransaction, iconTransaction, titleTransaction, descTransaction, "TRX", "Transactions", 
            "Process payments with dual-path authorization system", successColor);
        styleFeatureCard(cardReceipt, iconReceipt, titleReceipt, descReceipt, "RCT", "Receipts", 
            "Generate and print official receipts for all payments", new Color(153, 102, 204));
        
        // Style info panel
        infoPanel.setBackground(new Color(250, 250, 250));
        infoPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        
        systemInfo.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        systemInfo.setForeground(Color.GRAY);
        systemInfo.setHorizontalAlignment(SwingConstants.CENTER);
        
        // Style scroll pane
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
    }
    
    private void styleStatCard(JPanel card, JLabel icon, JLabel value, JLabel title, 
                                String iconText, Color color, String titleText) {
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        icon.setFont(new Font("Segoe UI", Font.BOLD, 16));
        icon.setForeground(color);
        icon.setText(iconText);
        
        value.setFont(new Font("Segoe UI", Font.BOLD, 24));
        value.setForeground(color);
        value.setText("0");
        
        title.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        title.setForeground(Color.GRAY);
        title.setText(titleText);
    }
    
    private void styleFeatureCard(JPanel card, JLabel icon, JLabel title, JTextArea desc,
                                    String iconText, String titleText, String descText, Color accentColor) {
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));
        
        icon.setFont(new Font("Segoe UI", Font.BOLD, 18));
        icon.setForeground(accentColor);
        icon.setText(iconText);
        
        title.setFont(new Font("Segoe UI", Font.BOLD, 14));
        title.setForeground(accentColor);
        title.setText(titleText);
        
        desc.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        desc.setForeground(Color.DARK_GRAY);
        desc.setText(descText);
        desc.setLineWrap(true);
        desc.setWrapStyleWord(true);
        desc.setEditable(false);
        desc.setBackground(Color.WHITE);
        desc.setBorder(null);
    }
    
    private void fetchRoomStats() {
        // Get total rooms count
        String totalSql = "SELECT COUNT(*) as count FROM rooms";
        String availableSql = "SELECT COUNT(*) as count FROM rooms WHERE Status = 'Available'";
        String occupiedSql = "SELECT COUNT(*) as count FROM rooms WHERE Status = 'Occupied'";
        String maintenanceSql = "SELECT COUNT(*) as count FROM rooms WHERE Status = 'Maintenance'";
        
        try {
            // Total rooms
            ResultSet rs = db.getData(totalSql);
            if (rs != null && rs.next()) {
                valueTotal.setText(String.valueOf(rs.getInt("count")));
            }
            if (rs != null) rs.close();
            
            // Available rooms
            rs = db.getData(availableSql);
            if (rs != null && rs.next()) {
                valueAvailable.setText(String.valueOf(rs.getInt("count")));
            }
            if (rs != null) rs.close();
            
            // Occupied rooms
            rs = db.getData(occupiedSql);
            if (rs != null && rs.next()) {
                valueOccupied.setText(String.valueOf(rs.getInt("count")));
            }
            if (rs != null) rs.close();
            
            // Maintenance rooms
            rs = db.getData(maintenanceSql);
            if (rs != null && rs.next()) {
                valueMaintenance.setText(String.valueOf(rs.getInt("count")));
            }
            if (rs != null) rs.close();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private String getTimeGreeting() {
        int hour = LocalDateTime.now().getHour();
        if (hour < 12) return "Good Morning";
        else if (hour < 17) return "Good Afternoon";
        else return "Good Evening";
    }
    
    private String getCurrentDateTime() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy • h:mm a");
        return LocalDateTime.now().format(formatter);
    }
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        scrollPane = new javax.swing.JScrollPane();
        mainPanel = new javax.swing.JPanel();
        statsPanel = new javax.swing.JPanel();
        cardTotal = new javax.swing.JPanel();
        iconTotal = new javax.swing.JLabel();
        valueTotal = new javax.swing.JLabel();
        titleTotal = new javax.swing.JLabel();
        cardAvailable = new javax.swing.JPanel();
        iconAvailable = new javax.swing.JLabel();
        valueAvailable = new javax.swing.JLabel();
        titleAvailable = new javax.swing.JLabel();
        cardOccupied = new javax.swing.JPanel();
        iconOccupied = new javax.swing.JLabel();
        valueOccupied = new javax.swing.JLabel();
        titleOccupied = new javax.swing.JLabel();
        cardMaintenance = new javax.swing.JPanel();
        iconMaintenance = new javax.swing.JLabel();
        valueMaintenance = new javax.swing.JLabel();
        titleMaintenance = new javax.swing.JLabel();
        titlePanel = new javax.swing.JPanel();
        featuresTitle = new javax.swing.JLabel();
        featuresPanel = new javax.swing.JPanel();
        cardUser = new javax.swing.JPanel();
        iconUser = new javax.swing.JLabel();
        titleUser = new javax.swing.JLabel();
        descUser = new javax.swing.JTextArea();
        cardRoom = new javax.swing.JPanel();
        iconRoom = new javax.swing.JLabel();
        titleRoom = new javax.swing.JLabel();
        descRoom = new javax.swing.JTextArea();
        cardGuest = new javax.swing.JPanel();
        iconGuest = new javax.swing.JLabel();
        titleGuest = new javax.swing.JLabel();
        descGuest = new javax.swing.JTextArea();
        cardReservation = new javax.swing.JPanel();
        iconReservation = new javax.swing.JLabel();
        titleReservation = new javax.swing.JLabel();
        descReservation = new javax.swing.JTextArea();
        cardTransaction = new javax.swing.JPanel();
        iconTransaction = new javax.swing.JLabel();
        titleTransaction = new javax.swing.JLabel();
        descTransaction = new javax.swing.JTextArea();
        cardReceipt = new javax.swing.JPanel();
        iconReceipt = new javax.swing.JLabel();
        titleReceipt = new javax.swing.JLabel();
        descReceipt = new javax.swing.JTextArea();
        infoPanel = new javax.swing.JPanel();
        systemInfo = new javax.swing.JLabel();

        setLayout(new java.awt.BorderLayout());

        mainPanel.setBackground(new java.awt.Color(255, 255, 255));
        mainPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        statsPanel.setBackground(new java.awt.Color(255, 255, 255));
        statsPanel.setLayout(new java.awt.GridLayout(1, 4, 10, 0));

        cardTotal.setLayout(new java.awt.BorderLayout());

        iconTotal.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        iconTotal.setText("Rooms");
        cardTotal.add(iconTotal, java.awt.BorderLayout.WEST);

        valueTotal.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        valueTotal.setText("0");
        cardTotal.add(valueTotal, java.awt.BorderLayout.CENTER);

        titleTotal.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        titleTotal.setText("Total Rooms");
        cardTotal.add(titleTotal, java.awt.BorderLayout.SOUTH);

        statsPanel.add(cardTotal);

        cardAvailable.setLayout(new java.awt.BorderLayout());

        iconAvailable.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        iconAvailable.setText("Available");
        cardAvailable.add(iconAvailable, java.awt.BorderLayout.WEST);

        valueAvailable.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        valueAvailable.setText("0");
        cardAvailable.add(valueAvailable, java.awt.BorderLayout.CENTER);

        titleAvailable.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        titleAvailable.setText("Available");
        cardAvailable.add(titleAvailable, java.awt.BorderLayout.SOUTH);

        statsPanel.add(cardAvailable);

        cardOccupied.setLayout(new java.awt.BorderLayout());

        iconOccupied.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        iconOccupied.setText("Occupied");
        cardOccupied.add(iconOccupied, java.awt.BorderLayout.WEST);

        valueOccupied.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        valueOccupied.setText("0");
        cardOccupied.add(valueOccupied, java.awt.BorderLayout.CENTER);

        titleOccupied.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        titleOccupied.setText("Occupied");
        cardOccupied.add(titleOccupied, java.awt.BorderLayout.SOUTH);

        statsPanel.add(cardOccupied);

        cardMaintenance.setLayout(new java.awt.BorderLayout());

        iconMaintenance.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        iconMaintenance.setText("Maint");
        cardMaintenance.add(iconMaintenance, java.awt.BorderLayout.WEST);

        valueMaintenance.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        valueMaintenance.setText("0");
        cardMaintenance.add(valueMaintenance, java.awt.BorderLayout.CENTER);

        titleMaintenance.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        titleMaintenance.setText("Maintenance");
        cardMaintenance.add(titleMaintenance, java.awt.BorderLayout.SOUTH);

        statsPanel.add(cardMaintenance);

        mainPanel.add(statsPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 688, 70));

        titlePanel.setBackground(new java.awt.Color(255, 255, 255));
        titlePanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        featuresTitle.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        featuresTitle.setText("CozyStay Features");
        titlePanel.add(featuresTitle);

        mainPanel.add(titlePanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, 688, 38));

        featuresPanel.setBackground(new java.awt.Color(255, 255, 255));
        featuresPanel.setLayout(new java.awt.GridLayout(2, 3, 15, 15));

        cardUser.setLayout(new java.awt.BorderLayout(10, 5));

        iconUser.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        iconUser.setText("USR");
        cardUser.add(iconUser, java.awt.BorderLayout.WEST);

        titleUser.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        titleUser.setText("User Management");
        cardUser.add(titleUser, java.awt.BorderLayout.CENTER);

        descUser.setColumns(20);
        descUser.setLineWrap(true);
        descUser.setRows(3);
        descUser.setText("Create and manage staff accounts with role-based access control");
        descUser.setWrapStyleWord(true);
        descUser.setBorder(null);
        cardUser.add(descUser, java.awt.BorderLayout.SOUTH);

        featuresPanel.add(cardUser);

        cardRoom.setLayout(new java.awt.BorderLayout(10, 5));

        iconRoom.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        iconRoom.setText("ROM");
        cardRoom.add(iconRoom, java.awt.BorderLayout.WEST);

        titleRoom.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        titleRoom.setText("Room Management");
        cardRoom.add(titleRoom, java.awt.BorderLayout.CENTER);

        descRoom.setColumns(20);
        descRoom.setLineWrap(true);
        descRoom.setRows(3);
        descRoom.setText("Track room status: Available, Occupied, Cleaning, Maintenance");
        descRoom.setWrapStyleWord(true);
        descRoom.setBorder(null);
        cardRoom.add(descRoom, java.awt.BorderLayout.SOUTH);

        featuresPanel.add(cardRoom);

        cardGuest.setLayout(new java.awt.BorderLayout(10, 5));

        iconGuest.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        iconGuest.setText("GST");
        cardGuest.add(iconGuest, java.awt.BorderLayout.WEST);

        titleGuest.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        titleGuest.setText("Guest Management");
        cardGuest.add(titleGuest, java.awt.BorderLayout.CENTER);

        descGuest.setColumns(20);
        descGuest.setRows(3);
        descGuest.setText("Store guest information and identity details securely");
        descGuest.setLineWrap(true);
        descGuest.setWrapStyleWord(true);
        descGuest.setBorder(null);
        cardGuest.add(descGuest, java.awt.BorderLayout.SOUTH);

        featuresPanel.add(cardGuest);

        cardReservation.setLayout(new java.awt.BorderLayout(10, 5));

        iconReservation.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        iconReservation.setText("RES");
        cardReservation.add(iconReservation, java.awt.BorderLayout.WEST);

        titleReservation.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        titleReservation.setText("Reservations");
        cardReservation.add(titleReservation, java.awt.BorderLayout.CENTER);

        descReservation.setColumns(20);
        descReservation.setRows(3);
        descReservation.setText("Manage bookings from check-in to check-out seamlessly");
        descReservation.setLineWrap(true);
        descReservation.setWrapStyleWord(true);
        descReservation.setBorder(null);
        cardReservation.add(descReservation, java.awt.BorderLayout.SOUTH);

        featuresPanel.add(cardReservation);

        cardTransaction.setLayout(new java.awt.BorderLayout(10, 5));

        iconTransaction.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        iconTransaction.setText("TRX");
        cardTransaction.add(iconTransaction, java.awt.BorderLayout.WEST);

        titleTransaction.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        titleTransaction.setText("Transactions");
        cardTransaction.add(titleTransaction, java.awt.BorderLayout.CENTER);

        descTransaction.setColumns(20);
        descTransaction.setRows(3);
        descTransaction.setText("Process payments with dual-path authorization system");
        descTransaction.setLineWrap(true);
        descTransaction.setWrapStyleWord(true);
        descTransaction.setBorder(null);
        cardTransaction.add(descTransaction, java.awt.BorderLayout.SOUTH);

        featuresPanel.add(cardTransaction);

        cardReceipt.setLayout(new java.awt.BorderLayout(10, 5));

        iconReceipt.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        iconReceipt.setText("RCT");
        cardReceipt.add(iconReceipt, java.awt.BorderLayout.WEST);

        titleReceipt.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        titleReceipt.setText("Receipts");
        cardReceipt.add(titleReceipt, java.awt.BorderLayout.CENTER);

        descReceipt.setColumns(20);
        descReceipt.setRows(3);
        descReceipt.setText("Generate and print official receipts for all payments");
        descReceipt.setLineWrap(true);
        descReceipt.setWrapStyleWord(true);
        descReceipt.setBorder(null);
        cardReceipt.add(descReceipt, java.awt.BorderLayout.SOUTH);

        featuresPanel.add(cardReceipt);

        mainPanel.add(featuresPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, 688, 210));

        infoPanel.setBackground(new java.awt.Color(255, 255, 255));
        infoPanel.setLayout(new java.awt.BorderLayout());

        systemInfo.setBackground(new java.awt.Color(255, 255, 255));
        systemInfo.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        systemInfo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        systemInfo.setText("© 2024 CozyStay Hotel Management System");
        infoPanel.add(systemInfo, java.awt.BorderLayout.CENTER);

        mainPanel.add(infoPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 340, 688, 40));

        scrollPane.setViewportView(mainPanel);

        add(scrollPane, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel cardAvailable;
    private javax.swing.JPanel cardGuest;
    private javax.swing.JPanel cardMaintenance;
    private javax.swing.JPanel cardOccupied;
    private javax.swing.JPanel cardReceipt;
    private javax.swing.JPanel cardReservation;
    private javax.swing.JPanel cardRoom;
    private javax.swing.JPanel cardTotal;
    private javax.swing.JPanel cardTransaction;
    private javax.swing.JPanel cardUser;
    private javax.swing.JTextArea descGuest;
    private javax.swing.JTextArea descReceipt;
    private javax.swing.JTextArea descReservation;
    private javax.swing.JTextArea descRoom;
    private javax.swing.JTextArea descTransaction;
    private javax.swing.JTextArea descUser;
    private javax.swing.JPanel featuresPanel;
    private javax.swing.JLabel featuresTitle;
    private javax.swing.JLabel iconAvailable;
    private javax.swing.JLabel iconGuest;
    private javax.swing.JLabel iconMaintenance;
    private javax.swing.JLabel iconOccupied;
    private javax.swing.JLabel iconReceipt;
    private javax.swing.JLabel iconReservation;
    private javax.swing.JLabel iconRoom;
    private javax.swing.JLabel iconTotal;
    private javax.swing.JLabel iconTransaction;
    private javax.swing.JLabel iconUser;
    private javax.swing.JPanel infoPanel;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JPanel statsPanel;
    private javax.swing.JLabel systemInfo;
    private javax.swing.JLabel titleAvailable;
    private javax.swing.JLabel titleGuest;
    private javax.swing.JLabel titleMaintenance;
    private javax.swing.JLabel titleOccupied;
    private javax.swing.JPanel titlePanel;
    private javax.swing.JLabel titleReceipt;
    private javax.swing.JLabel titleReservation;
    private javax.swing.JLabel titleRoom;
    private javax.swing.JLabel titleTotal;
    private javax.swing.JLabel titleTransaction;
    private javax.swing.JLabel titleUser;
    private javax.swing.JLabel valueAvailable;
    private javax.swing.JLabel valueMaintenance;
    private javax.swing.JLabel valueOccupied;
    private javax.swing.JLabel valueTotal;
    // End of variables declaration//GEN-END:variables
}