package Config;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import net.proteanit.sql.DbUtils;

public class config { 
    
    private static Connection connection = null;
    
public static Connection connectDB() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("org.sqlite.JDBC");
                connection = DriverManager.getConnection("jdbc:sqlite:cozystay.db");
                System.out.println("Connection Successful");
            }
        } catch (Exception e) {
            System.out.println("Connection Failed: " + e);
            JOptionPane.showMessageDialog(null, "Database Connection Failed: " + e.getMessage());
        }
        return connection;
    }
    
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Connection closed");
            }
        } catch (SQLException e) {
            System.out.println("Error closing connection: " + e.getMessage());
        }
    }

public boolean addRecord(String sql, Object... values) {
    Connection conn = null;
    PreparedStatement pstmt = null;
    try {
        conn = connectDB(); // Get fresh connection
        
        // Check if this is a user insertion
        if (sql.contains("INSERT INTO users")) {
            String role = null;
            // Find the role parameter (should be the 4th parameter)
            if (values.length >= 4) {
                role = (String) values[3]; // Role is at index 3 (0-based)
            }
            
            if (role != null) {
                // Generate custom ID based on role
                int newId = generateUserId(role);
                
                // Modified SQL with 8 parameters (UserID + the 7 original values)
                String newSql = "INSERT INTO users (UserID, Username, PasswordHash, FullName, Role, Email, PhoneNumber, IsActive) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                
                pstmt = conn.prepareStatement(newSql);
                pstmt.setInt(1, newId);
                pstmt.setString(2, (String) values[0]); // Username
                pstmt.setString(3, (String) values[1]); // PasswordHash
                pstmt.setString(4, (String) values[2]); // FullName
                pstmt.setString(5, (String) values[3]); // Role
                pstmt.setString(6, (String) values[4]); // Email
                pstmt.setString(7, (String) values[5]); // PhoneNumber
                pstmt.setInt(8, (int) values[6]); // IsActive
                
                pstmt.executeUpdate();
                System.out.println("User added successfully with ID: " + newId);
                return true;
            }
        }

        // Original logic for non-user tables
        pstmt = conn.prepareStatement(sql);
        for (int i = 0; i < values.length; i++) {
            pstmt.setObject(i + 1, values[i]);
        }
        pstmt.executeUpdate();
        System.out.println("Record added successfully!");
        return true;

    } catch (SQLException e) {
        System.out.println("Error adding record: " + e.getMessage());
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error adding record: " + e.getMessage());
        return false;
    } finally {
        try {
            if (pstmt != null) pstmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

private int generateUserId(String role) {
    if ("Admin".equals(role)) {
        return 101; // Admin always gets 101
    } else {
        // Staff gets next available number starting from 1000
        String sql = "SELECT MAX(UserID) as maxId FROM users WHERE Role = 'Staff'";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = connectDB();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                int maxId = rs.getInt("maxId");
                if (rs.wasNull() || maxId < 1000) {
                    return 1000; // First staff
                } else {
                    return maxId + 1; // Increment from last staff ID
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return 1000; // Default fallback
    }
}
    
    public boolean updateRecord(String sql, Object... values) {
        try (Connection conn = connectDB();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            for (int i = 0; i < values.length; i++) {
                pstmt.setObject(i + 1, values[i]);
            }

            int affected = pstmt.executeUpdate();
            if (affected > 0) {
                System.out.println("Record updated successfully!");
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Error updating record: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Error updating record: " + e.getMessage());
        }
        return false;
    }
    
    public boolean deleteRecord(String sql, Object... values) {
        try (Connection conn = connectDB();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            for (int i = 0; i < values.length; i++) {
                pstmt.setObject(i + 1, values[i]);
            }

            int affected = pstmt.executeUpdate();
            if (affected > 0) {
                System.out.println("Record deleted successfully!");
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Error deleting record: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Error deleting record: " + e.getMessage());
        }
        return false;
    }
    
    public ResultSet getData(String sql, Object... values) {
        try {
            Connection conn = connectDB();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            
            for (int i = 0; i < values.length; i++) {
                if (values[i] != null) {
                    pstmt.setObject(i + 1, values[i]);
                }
            }
            
            return pstmt.executeQuery();
            
        } catch (SQLException e) {
            System.out.println("Error getting data: " + e.getMessage());
            return null;
        }
    }
    
    public void displayData(String sql, JTable table, Object... values) {
        try (Connection conn = connectDB();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            for (int i = 0; i < values.length; i++) {
                if (values[i] != null) {
                    pstmt.setObject(i + 1, values[i]);
                }
            }
            
            try (ResultSet rs = pstmt.executeQuery()) {
                table.setModel(DbUtils.resultSetToTableModel(rs));
            }
            
        } catch (SQLException e) {
            System.out.println("Error displaying data: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Error loading data: " + e.getMessage());
        }
    }
    
    public boolean isDuplicate(String sql, Object... values) {
        try (Connection con = connectDB();
             PreparedStatement pst = con.prepareStatement(sql)) {
            
            for (int i = 0; i < values.length; i++) {
                pst.setObject(i + 1, values[i]);
            }
            
            ResultSet rs = pst.executeQuery();
            return rs.next();
            
        } catch (SQLException ex) {
            System.out.println("Validation Error: " + ex.getMessage());
            return false;
        }
    }
    
    public String generateReceiptNumber() {
        String sql = "SELECT COUNT(*) as count FROM transactions WHERE strftime('%Y-%m-%d', PaymentDate) = date('now')";
        try (Connection conn = connectDB();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            int count = rs.getInt("count") + 1;
            String date = new java.text.SimpleDateFormat("yyyyMMdd").format(new java.util.Date());
            return "RCP-" + date + "-" + String.format("%04d", count);
            
        } catch (SQLException e) {
            System.out.println("Error generating receipt number: " + e.getMessage());
            return "RCP-" + System.currentTimeMillis();
        }
    }
    
    public double calculateTotalAmount(int roomId, String checkIn, String checkOut) {
        try {
            // Get room price
            String sql = "SELECT Price FROM rooms WHERE RoomID = ?";
            ResultSet rs = getData(sql, roomId);
            if (rs != null && rs.next()) {
                double pricePerNight = rs.getDouble("Price");
                
                // Calculate number of nights
                java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
                java.util.Date checkInDate = sdf.parse(checkIn);
                java.util.Date checkOutDate = sdf.parse(checkOut);
                
                long diff = checkOutDate.getTime() - checkInDate.getTime();
                long nights = diff / (1000 * 60 * 60 * 24);
                
                return pricePerNight * nights;
            }
        } catch (Exception e) {
            System.out.println("Error calculating total: " + e.getMessage());
        }
        return 0;
    }
    
   public boolean loginUser(String username, String password) {
    // Hash the input password first
    String hashedPassword = hashPassword(password);
    
    String sql = "SELECT * FROM users WHERE Username = ? AND PasswordHash = ? AND IsActive = 1";
    try (Connection conn = connectDB();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
        pstmt.setString(1, username);
        pstmt.setString(2, hashedPassword); // Compare with hashed password
        
        try (ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                String updateSql = "UPDATE users SET LastLogin = CURRENT_TIMESTAMP WHERE UserID = ?";
                try (PreparedStatement updateStmt = conn.prepareStatement(updateSql)) {
                    updateStmt.setInt(1, rs.getInt("UserID"));
                    updateStmt.executeUpdate();
                }
                
                Session.setSession(
                    rs.getInt("UserID"),
                    rs.getString("Username"),
                    rs.getString("FullName"),
                    rs.getString("Role"),
                    rs.getString("Email"),
                    rs.getString("PhoneNumber"),
                    rs.getString("ProfileImage"),
                    rs.getBoolean("IsActive")
                );
                
                return true;
            }
        }
        
    } catch (SQLException e) {
        System.out.println("Login error: " + e.getMessage());
    }
    return false;
}

// Add this helper method for hashing passwords (same as in DatabaseInitializer)
private String hashPassword(String password) {
    try {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(password.getBytes());
        StringBuilder hexString = new StringBuilder();
        
        for (byte b : hash) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) hexString.append('0');
            hexString.append(hex);
        }
        
        return hexString.toString();
    } catch (NoSuchAlgorithmException e) {
        e.printStackTrace();
        return password; // fallback to plain text if hashing fails
    }
    }
}