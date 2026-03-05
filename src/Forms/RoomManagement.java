package Forms;

import Config.config;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class RoomManagement extends javax.swing.JPanel {
    
    private config db = new config();
    private Color primaryColor = new Color(0, 102, 204);
    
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
        
        styleButton(btnAdd, new Color(0, 128, 0), Color.WHITE);
        styleButton(btnEdit, new Color(255, 140, 0), Color.WHITE);
        styleButton(btnDelete, Color.RED, Color.WHITE);
        styleButton(btnRefresh, new Color(100, 100, 100), Color.WHITE);
        styleButton(btnSearch, primaryColor, Color.WHITE);
        
        styleButton(btnAvailable, new Color(0, 128, 0), Color.WHITE);
        styleButton(btnOccupied, new Color(255, 69, 0), Color.WHITE);
        styleButton(btnCleaning, new Color(0, 153, 204), Color.WHITE);
        styleButton(btnMaintenance, new Color(128, 128, 128), Color.WHITE);
        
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
        
        JOptionPane.showMessageDialog(this,
            "╔════════════════════════════════╗\n" +
            "       ROOM DETAILS - " + roomNumber + "\n" +
            "╚════════════════════════════════╝\n\n" +
            "Category: " + category + "\n" +
            "Price: ₱" + price + " per night\n" +
            "Status: " + status + "\n\n" +
            "AMENITIES:\n" + amenities + "\n\n" +
            "Description: " + description,
            "Room Information",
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
        statusPanel = new javax.swing.JPanel();
        btnAvailable = new javax.swing.JButton();
        btnOccupied = new javax.swing.JButton();
        btnCleaning = new javax.swing.JButton();
        btnMaintenance = new javax.swing.JButton();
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

        statusPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 5));

        btnAvailable.setText("AVAILABLE");
        btnAvailable.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAvailableActionPerformed(evt);
            }
        });
        statusPanel.add(btnAvailable);

        btnOccupied.setText("OCCUPIED");
        btnOccupied.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOccupiedActionPerformed(evt);
            }
        });
        statusPanel.add(btnOccupied);

        btnCleaning.setText("CLEANING");
        btnCleaning.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCleaningActionPerformed(evt);
            }
        });
        statusPanel.add(btnCleaning);

        btnMaintenance.setText("MAINTENANCE");
        btnMaintenance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMaintenanceActionPerformed(evt);
            }
        });
        statusPanel.add(btnMaintenance);

        topPanel.add(statusPanel, java.awt.BorderLayout.SOUTH);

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
            String currentPrice = tblRooms.getValueAt(row, 3).toString();
            
            String newPrice = JOptionPane.showInputDialog(this, "Enter new price (₱):", currentPrice);
            if (newPrice != null && !newPrice.trim().isEmpty()) {
                String sql = "UPDATE rooms SET Price = ? WHERE RoomID = ?";
                if (db.updateRecord(sql, Double.parseDouble(newPrice), roomId)) {
                    JOptionPane.showMessageDialog(this, "Room updated successfully!");
                    loadRoomData();
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a room to edit");
        }
    }

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {
        int row = tblRooms.getSelectedRow();
        if (row >= 0) {
            int roomId = Integer.parseInt(tblRooms.getValueAt(row, 0).toString());
            String roomNumber = tblRooms.getValueAt(row, 1).toString();
            
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Delete room " + roomNumber + "?", "Confirm", JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                String sql = "DELETE FROM rooms WHERE RoomID = ?";
                if (db.deleteRecord(sql, roomId)) {
                    JOptionPane.showMessageDialog(this, "Room deleted successfully!");
                    loadRoomData();
                }
            }
        }
    }

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {
        loadRoomData();
        txtSearch.setText("");
    }

    private void btnAvailableActionPerformed(java.awt.event.ActionEvent evt) {
        updateRoomStatus("Available");
    }

    private void btnOccupiedActionPerformed(java.awt.event.ActionEvent evt) {
        updateRoomStatus("Occupied");
    }

    private void btnCleaningActionPerformed(java.awt.event.ActionEvent evt) {
        updateRoomStatus("Cleaning");
    }

    private void btnMaintenanceActionPerformed(java.awt.event.ActionEvent evt) {
        updateRoomStatus("Maintenance");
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
    private javax.swing.JButton btnAvailable;
    private javax.swing.JButton btnCleaning;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnMaintenance;
    private javax.swing.JButton btnOccupied;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnSearch;
    private javax.swing.JPanel buttonPanel;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JPanel searchPanel;
    private javax.swing.JPanel statusPanel;
    private javax.swing.JTable tblRooms;
    private javax.swing.JPanel topPanel;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}