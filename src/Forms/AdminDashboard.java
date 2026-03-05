package Forms;

import Config.Session;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class AdminDashboard extends javax.swing.JFrame {
    
    private Color primaryColor = new Color(0, 102, 204);
    
public AdminDashboard() {
    initComponents();
    setTitle("CozyStay - Admin Dashboard");
    DashboardPanel dashboard = new DashboardPanel();
    dashboard.setPreferredSize(new Dimension(700, 540));
    // First set the size
    setSize(new Dimension(1000, 550));
    setPreferredSize(new Dimension(1000, 550));
    setMinimumSize(new Dimension(1000, 550));
    setMaximumSize(new Dimension(1000, 550));
    setResizable(false);
    
    // THEN center the window (after size is set)
    setLocationRelativeTo(null);
    
    styleComponents();
    
    lblWelcome.setText("Welcome, " + Session.getFullName() + " (Administrator)");
        showDashboard();
}
private void showDashboard() {
    contentPanel.removeAll();
    DashboardPanel dashboard = new DashboardPanel();
    dashboard.setPreferredSize(new Dimension(700, 490)); // Adjust for your layout
    contentPanel.add(dashboard, BorderLayout.CENTER);
    contentPanel.revalidate();
    contentPanel.repaint();
}
    
    private void styleComponents() {
        headerPanel.setBackground(primaryColor);
        lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblWelcome.setForeground(Color.WHITE);
        
        styleMenuButton(btnDashboard);
        styleMenuButton(btnUsers);
        styleMenuButton(btnRooms);
        styleMenuButton(btnGuests);
        styleMenuButton(btnReservations);
        styleMenuButton(btnTransactions);
        styleMenuButton(btnProfile);
        styleMenuButton(btnLogout);
    }
    
    private void styleMenuButton(JButton button) {
        button.setBackground(Color.WHITE);
        button.setForeground(Color.DARK_GRAY);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(230, 240, 255));
            }
            
            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(Color.WHITE);
            }
        });
    }
    
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        headerPanel = new javax.swing.JPanel();
        lblWelcome = new javax.swing.JLabel();
        menuPanel = new javax.swing.JPanel();
        btnDashboard = new javax.swing.JButton();
        btnUsers = new javax.swing.JButton();
        btnRooms = new javax.swing.JButton();
        btnGuests = new javax.swing.JButton();
        btnReservations = new javax.swing.JButton();
        btnTransactions = new javax.swing.JButton();
        btnProfile = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        contentPanel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        mainPanel.setLayout(new java.awt.BorderLayout());

        headerPanel.setPreferredSize(new java.awt.Dimension(0, 60));
        headerPanel.setLayout(new java.awt.BorderLayout());

        lblWelcome.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblWelcome.setText("Welcome");
        lblWelcome.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 20, 0, 0));
        headerPanel.add(lblWelcome, java.awt.BorderLayout.CENTER);

        mainPanel.add(headerPanel, java.awt.BorderLayout.NORTH);

        menuPanel.setBackground(java.awt.Color.white);
        menuPanel.setPreferredSize(new java.awt.Dimension(250, 0));
        menuPanel.setLayout(new javax.swing.BoxLayout(menuPanel, javax.swing.BoxLayout.Y_AXIS));

        btnDashboard.setText("Dashboard");
        btnDashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDashboardActionPerformed(evt);
            }
        });
        menuPanel.add(btnDashboard);

        btnUsers.setText("User Management");
        btnUsers.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUsersActionPerformed(evt);
            }
        });
        menuPanel.add(btnUsers);

        btnRooms.setText("Room Management");
        btnRooms.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRoomsActionPerformed(evt);
            }
        });
        menuPanel.add(btnRooms);

        btnGuests.setText("Guest Management");
        btnGuests.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuestsActionPerformed(evt);
            }
        });
        menuPanel.add(btnGuests);

        btnReservations.setText("Reservations");
        btnReservations.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReservationsActionPerformed(evt);
            }
        });
        menuPanel.add(btnReservations);

        btnTransactions.setText("Transactions");
        btnTransactions.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTransactionsActionPerformed(evt);
            }
        });
        menuPanel.add(btnTransactions);

        btnProfile.setText("My Profile");
        btnProfile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProfileActionPerformed(evt);
            }
        });
        menuPanel.add(btnProfile);

        btnLogout.setText("Logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });
        menuPanel.add(btnLogout);

        mainPanel.add(menuPanel, java.awt.BorderLayout.WEST);

        contentPanel.setLayout(new java.awt.BorderLayout());
        mainPanel.add(contentPanel, java.awt.BorderLayout.CENTER);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 1000, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 550, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

private void btnDashboardActionPerformed(java.awt.event.ActionEvent evt) {
    contentPanel.removeAll();
    DashboardPanel dashboard = new DashboardPanel();
    contentPanel.add(dashboard, BorderLayout.CENTER);
    contentPanel.revalidate();
    contentPanel.repaint();
}

    private void btnUsersActionPerformed(java.awt.event.ActionEvent evt) {
        contentPanel.removeAll();
        UserMasterlist userList = new UserMasterlist();
        contentPanel.add(userList, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void btnRoomsActionPerformed(java.awt.event.ActionEvent evt) {
        contentPanel.removeAll();
        RoomManagement roomMgmt = new RoomManagement();
        contentPanel.add(roomMgmt, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void btnGuestsActionPerformed(java.awt.event.ActionEvent evt) {
        contentPanel.removeAll();
        GuestManagement guestMgmt = new GuestManagement();
        contentPanel.add(guestMgmt, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void btnReservationsActionPerformed(java.awt.event.ActionEvent evt) {
        contentPanel.removeAll();
        ReservationManagement resMgmt = new ReservationManagement();
        contentPanel.add(resMgmt, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void btnTransactionsActionPerformed(java.awt.event.ActionEvent evt) {
        contentPanel.removeAll();
        TransactionManagement transMgmt = new TransactionManagement();
        contentPanel.add(transMgmt, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void btnProfileActionPerformed(java.awt.event.ActionEvent evt) {
        JFrame profileFrame = new JFrame("My Profile");
        profileFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        profileFrame.setSize(900, 500);
        profileFrame.setLocationRelativeTo(this);
        
        UserProfilePanel profilePanel = new UserProfilePanel(Session.getUserID());
        profileFrame.add(profilePanel);
        profileFrame.setVisible(true);
    }

private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {
    int confirm = showLogoutConfirmation();
    if (confirm == JOptionPane.YES_OPTION) {
        Session.clearSession();
        new LandingPage().setVisible(true);
        this.dispose();
    }
}

private int showLogoutConfirmation() {
    JDialog confirmDialog = new JDialog(this, "Logout Confirmation", true);
    confirmDialog.setSize(350, 180);
    confirmDialog.setLocationRelativeTo(this);
    confirmDialog.setLayout(new BorderLayout());
    confirmDialog.setUndecorated(true);
    
    // Main panel with rounded border effect
    JPanel mainPanel = new JPanel(new BorderLayout());
    mainPanel.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(0, 102, 204), 2),
        BorderFactory.createEmptyBorder(15, 15, 15, 15)
    ));
    mainPanel.setBackground(Color.WHITE);
    
    // Header
    JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
    headerPanel.setBackground(Color.WHITE);

    
    JLabel titleLabel = new JLabel("Logout");
    titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
    titleLabel.setForeground(new Color(0, 102, 204));
    
    headerPanel.add(titleLabel);
    
    // Message
    JPanel messagePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
    messagePanel.setBackground(Color.WHITE);
    
    JLabel messageLabel = new JLabel("Are you sure you want to logout?");
    messageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    messagePanel.add(messageLabel);
    
    // Buttons
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
    buttonPanel.setBackground(Color.WHITE);
    
    JButton btnYes = new JButton("YES");
    JButton btnNo = new JButton("NO");
    
    // Style Yes button
    btnYes.setBackground(new Color(0, 102, 204));
    btnYes.setForeground(Color.WHITE);
    btnYes.setFont(new Font("Segoe UI", Font.BOLD, 14));
    btnYes.setFocusPainted(false);
    btnYes.setBorder(BorderFactory.createEmptyBorder(8, 25, 8, 25));
    btnYes.setCursor(new Cursor(Cursor.HAND_CURSOR));
    
    // Style No button
    btnNo.setBackground(new Color(128, 128, 128));
    btnNo.setForeground(Color.WHITE);
    btnNo.setFont(new Font("Segoe UI", Font.BOLD, 14));
    btnNo.setFocusPainted(false);
    btnNo.setBorder(BorderFactory.createEmptyBorder(8, 25, 8, 25));
    btnNo.setCursor(new Cursor(Cursor.HAND_CURSOR));
    
    // Hover effects - ONLY color changes, no border or structure changes
    btnYes.addMouseListener(new MouseAdapter() {
        @Override
        public void mouseEntered(MouseEvent e) {
            btnYes.setBackground(new Color(0, 82, 184)); // Darker blue on hover
        }
        @Override
        public void mouseExited(MouseEvent e) {
            btnYes.setBackground(new Color(0, 102, 204)); // Original blue
        }
    });
    
    btnNo.addMouseListener(new MouseAdapter() {
        @Override
        public void mouseEntered(MouseEvent e) {
            btnNo.setBackground(new Color(108, 108, 108)); // Darker gray on hover
        }
        @Override
        public void mouseExited(MouseEvent e) {
            btnNo.setBackground(new Color(128, 128, 128)); // Original gray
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

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDashboard;
    private javax.swing.JButton btnGuests;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnProfile;
    private javax.swing.JButton btnReservations;
    private javax.swing.JButton btnRooms;
    private javax.swing.JButton btnTransactions;
    private javax.swing.JButton btnUsers;
    private javax.swing.JPanel contentPanel;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel menuPanel;
    // End of variables declaration//GEN-END:variables
}