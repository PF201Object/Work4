package Forms;

import Config.config;
import java.awt.*;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.sql.ResultSet;
import javax.swing.*;

public class ReceiptPanel extends javax.swing.JPanel {
    
    private config db = new config();
    private Color primaryColor = new Color(0, 102, 204);
    private int transactionId;
    private String receiptNumber;
    
    public ReceiptPanel(int transactionId, String receiptNumber) {
        this.transactionId = transactionId;
        this.receiptNumber = receiptNumber;
        initComponents();
        loadReceiptData();
        styleComponents();
    }
    
private void loadReceiptData() {
        String sql = "SELECT t.TransactionID, t.ReceiptNumber, t.PaymentDate, t.AmountPaid, " +
                    "t.PaymentMethod, r.ReservationID, g.FirstName || ' ' || g.LastName as GuestName, " +
                    "rm.RoomNumber, rm.Category, u.FullName as ProcessedBy " +
                    "FROM transactions t " +
                    "LEFT JOIN reservations r ON t.ReservationID = r.ReservationID " +
                    "LEFT JOIN guests g ON r.GuestID = g.GuestID " +
                    "LEFT JOIN rooms rm ON r.RoomID = rm.RoomID " +
                    "LEFT JOIN users u ON t.UserID = u.UserID " +
                    "WHERE t.TransactionID = ?";
        
        ResultSet rs = null;
        try {
            rs = db.getData(sql, transactionId);
            if (rs != null && rs.next()) {
                lblReceiptNo.setText("Receipt #: " + rs.getString("ReceiptNumber"));
                lblDate.setText("Date: " + rs.getString("PaymentDate"));
                lblGuest.setText("Guest: " + rs.getString("GuestName"));
                lblRoom.setText("Room: " + rs.getString("RoomNumber") + " (" + rs.getString("Category") + ")");
                lblAmount.setText("Amount Paid: ₱" + String.format("%,.2f", rs.getDouble("AmountPaid")));
                lblMethod.setText("Payment Method: " + rs.getString("PaymentMethod"));
                lblProcessedBy.setText("Processed By: " + rs.getString("ProcessedBy"));
                lblReservationId.setText("Reservation #: " + rs.getString("ReservationID"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
        }
    }
    
    private void styleComponents() {
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(primaryColor);
        
        lblSubtitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblSubtitle.setForeground(Color.DARK_GRAY);
        
        Font labelFont = new Font("Segoe UI", Font.PLAIN, 14);
        lblReceiptNo.setFont(labelFont);
        lblDate.setFont(labelFont);
        lblGuest.setFont(labelFont);
        lblRoom.setFont(labelFont);
        lblAmount.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblAmount.setForeground(primaryColor);
        lblMethod.setFont(labelFont);
        lblProcessedBy.setFont(labelFont);
        lblReservationId.setFont(labelFont);
        
        styleButton(btnPrint, primaryColor, Color.WHITE);
        styleButton(btnClose, new Color(128, 128, 128), Color.WHITE);
    }
    
    private void styleButton(JButton button, Color bgColor, Color fgColor) {
        button.setBackground(bgColor);
        button.setForeground(fgColor);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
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
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        receiptPanel = new javax.swing.JPanel();
        headerPanel = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        detailsPanel = new javax.swing.JPanel();
        lblReceiptNo = new javax.swing.JLabel();
        lblDate = new javax.swing.JLabel();
        lblReservationId = new javax.swing.JLabel();
        lblGuest = new javax.swing.JLabel();
        lblRoom = new javax.swing.JLabel();
        lblAmount = new javax.swing.JLabel();
        lblMethod = new javax.swing.JLabel();
        lblProcessedBy = new javax.swing.JLabel();
        footerPanel = new javax.swing.JPanel();
        btnPrint = new javax.swing.JButton();
        btnClose = new javax.swing.JButton();

        setPreferredSize(new java.awt.Dimension(500, 600));
        setLayout(new java.awt.BorderLayout());

        mainPanel.setLayout(new java.awt.GridBagLayout());

        receiptPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        receiptPanel.setLayout(new java.awt.BorderLayout(10, 10));

        headerPanel.setLayout(new java.awt.BorderLayout());

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("COZYSTAY HO2TEL");
        headerPanel.add(lblTitle, java.awt.BorderLayout.NORTH);

        lblSubtitle.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblSubtitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSubtitle.setText("OFFICIAL RECEIPT");
        headerPanel.add(lblSubtitle, java.awt.BorderLayout.CENTER);

        receiptPanel.add(headerPanel, java.awt.BorderLayout.NORTH);

        detailsPanel.setLayout(new javax.swing.BoxLayout(detailsPanel, javax.swing.BoxLayout.Y_AXIS));

        lblReceiptNo.setText("Receipt #:");
        lblReceiptNo.setAlignmentX(0.5F);
        detailsPanel.add(lblReceiptNo);

        lblDate.setText("Date:");
        lblDate.setAlignmentX(0.5F);
        detailsPanel.add(lblDate);

        lblReservationId.setText("Reservation #:");
        lblReservationId.setAlignmentX(0.5F);
        detailsPanel.add(lblReservationId);

        lblGuest.setText("Guest:");
        lblGuest.setAlignmentX(0.5F);
        detailsPanel.add(lblGuest);

        lblRoom.setText("Room:");
        lblRoom.setAlignmentX(0.5F);
        detailsPanel.add(lblRoom);

        lblAmount.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblAmount.setText("Amount Paid:");
        lblAmount.setAlignmentX(0.5F);
        detailsPanel.add(lblAmount);

        lblMethod.setText("Payment Method:");
        lblMethod.setAlignmentX(0.5F);
        detailsPanel.add(lblMethod);

        lblProcessedBy.setText("Processed By:");
        lblProcessedBy.setAlignmentX(0.5F);
        detailsPanel.add(lblProcessedBy);

        receiptPanel.add(detailsPanel, java.awt.BorderLayout.CENTER);

        footerPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 20, 10));

        btnPrint.setText("PRINT RECEIPT");
        btnPrint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrintActionPerformed(evt);
            }
        });
        footerPanel.add(btnPrint);

        btnClose.setText("CLOSE");
        btnClose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCloseActionPerformed(evt);
            }
        });
        footerPanel.add(btnClose);

        receiptPanel.add(footerPanel, java.awt.BorderLayout.SOUTH);

        mainPanel.add(receiptPanel, new java.awt.GridBagConstraints());

        add(mainPanel, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnPrintActionPerformed(java.awt.event.ActionEvent evt) {
        PrinterJob job = PrinterJob.getPrinterJob();
        if (job.printDialog()) {
            try {
                // Simple print implementation
                JOptionPane.showMessageDialog(this, "Printing receipt...\nReceipt #: " + receiptNumber);
                // In a real application, you would implement actual printing here
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error printing: " + e.getMessage());
            }
        }
    }

    private void btnCloseActionPerformed(java.awt.event.ActionEvent evt) {
        Window window = SwingUtilities.getWindowAncestor(this);
        if (window != null) {
            window.dispose();
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClose;
    private javax.swing.JButton btnPrint;
    private javax.swing.JPanel detailsPanel;
    private javax.swing.JPanel footerPanel;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel lblAmount;
    private javax.swing.JLabel lblDate;
    private javax.swing.JLabel lblGuest;
    private javax.swing.JLabel lblMethod;
    private javax.swing.JLabel lblProcessedBy;
    private javax.swing.JLabel lblReceiptNo;
    private javax.swing.JLabel lblReservationId;
    private javax.swing.JLabel lblRoom;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel receiptPanel;
    // End of variables declaration//GEN-END:variables
}