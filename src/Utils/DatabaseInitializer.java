package Utils;

import Config.config;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class DatabaseInitializer {
    
    public static void initializeDatabase() {
        createTables();
        insertDefaultRooms();
        createDefaultAdmin();
    }
    
    private static void createTables() {
    String[] tables = {
        // User Table
        "CREATE TABLE IF NOT EXISTS users (" +
        "UserID INTEGER PRIMARY KEY AUTOINCREMENT," +
        "Username TEXT UNIQUE NOT NULL," +
        "PasswordHash TEXT NOT NULL," +
        "FullName TEXT NOT NULL," +
        "Role TEXT CHECK(Role IN ('Admin', 'Staff')) NOT NULL," +
        "Email TEXT UNIQUE NOT NULL," +
        "PhoneNumber TEXT," +
        "LastLogin DATETIME," +
        "IsActive BOOLEAN DEFAULT 1," +
        "ProfileImage TEXT," +
        "CreatedAt DATETIME DEFAULT CURRENT_TIMESTAMP" +
        ");",
        
        // Room Table
        "CREATE TABLE IF NOT EXISTS rooms (" +
        "RoomID INTEGER PRIMARY KEY AUTOINCREMENT," +
        "RoomNumber TEXT UNIQUE NOT NULL," +
        "Description TEXT," +
        "Category TEXT NOT NULL," +
        "Price DECIMAL(10,2) NOT NULL," +
        "Status TEXT CHECK(Status IN ('Available', 'Occupied', 'Cleaning', 'Maintenance')) DEFAULT 'Available'," +
        "CreatedAt DATETIME DEFAULT CURRENT_TIMESTAMP" +
        ");",
        
        // Guest Table
        "CREATE TABLE IF NOT EXISTS guests (" +
        "GuestID INTEGER PRIMARY KEY AUTOINCREMENT," +
        "FirstName TEXT NOT NULL," +
        "LastName TEXT NOT NULL," +
        "Email TEXT," +
        "PhoneNumber TEXT," +
        "IdentityType TEXT," +
        "IdentityNumber TEXT," +
        "CreatedAt DATETIME DEFAULT CURRENT_TIMESTAMP" +
        ");",
        
        // Reservation Table
        "CREATE TABLE IF NOT EXISTS reservations (" +
        "ReservationID INTEGER PRIMARY KEY AUTOINCREMENT," +
        "GuestID INTEGER," +
        "RoomID INTEGER," +
        "UserID INTEGER," +
        "CheckInDate DATE NOT NULL," +
        "CheckOutDate DATE NOT NULL," +
        "TotalAmount DECIMAL(10,2)," +
        "ReservationStatus TEXT CHECK(ReservationStatus IN ('Confirmed', 'CheckedIn', 'Cancelled', 'Completed')) DEFAULT 'Confirmed'," +
        "CreatedAt DATETIME DEFAULT CURRENT_TIMESTAMP," +
        "FOREIGN KEY (GuestID) REFERENCES guests(GuestID)," +
        "FOREIGN KEY (RoomID) REFERENCES rooms(RoomID)," +
        "FOREIGN KEY (UserID) REFERENCES users(UserID)" +
        ");",
        
        // Transaction Table
        "CREATE TABLE IF NOT EXISTS transactions (" +
        "TransactionID INTEGER PRIMARY KEY AUTOINCREMENT," +
        "ReservationID INTEGER UNIQUE," +
        "UserID INTEGER," +
        "PaymentDate DATETIME DEFAULT CURRENT_TIMESTAMP," +
        "AmountPaid DECIMAL(10,2)," +
        "PaymentMethod TEXT CHECK(PaymentMethod IN ('Cash', 'Credit Card', 'Online', 'Bank Transfer'))," +
        "PaymentStatus TEXT CHECK(PaymentStatus IN ('Pending', 'Paid', 'Cancelled')) DEFAULT 'Pending'," +
        "ReceiptNumber TEXT UNIQUE," +
        "FOREIGN KEY (ReservationID) REFERENCES reservations(ReservationID)," +
        "FOREIGN KEY (UserID) REFERENCES users(UserID)" +
        ");"
    };
    
    // Drop triggers first (separate statements)
    String[] dropTriggers = {
        "DROP TRIGGER IF EXISTS set_staff_id_1000;",
        "DROP TRIGGER IF EXISTS set_admin_id_101;"
    };
    
    // Create triggers (separate statements)
    String[] createTriggers = {
        "CREATE TRIGGER IF NOT EXISTS set_admin_id_101 " +
        "AFTER INSERT ON users " +
        "WHEN NEW.Role = 'Admin' " +
        "BEGIN " +
        "UPDATE users SET UserID = 101 WHERE UserID = NEW.UserID;" +
        "UPDATE sqlite_sequence SET seq = 101 WHERE name = 'users';" +
        "END;",
        
        "CREATE TRIGGER IF NOT EXISTS set_staff_id_1000 " +
        "AFTER INSERT ON users " +
        "WHEN NEW.Role = 'Staff' " +
        "BEGIN " +
        "UPDATE users SET UserID = (SELECT IFNULL(MAX(UserID), 999) + 1 FROM users WHERE Role = 'Staff') WHERE UserID = NEW.UserID;" +
        "END;"
    };
    
    try (Connection conn = config.connectDB();
         Statement stmt = conn.createStatement()) {
        
        // Create tables
        for (String table : tables) {
            stmt.execute(table);
        }
        
        // Drop existing triggers
        for (String drop : dropTriggers) {
            try {
                stmt.execute(drop);
            } catch (SQLException e) {
                // Ignore if trigger doesn't exist
            }
        }
        
        // Create new triggers
        for (String trigger : createTriggers) {
            stmt.execute(trigger);
        }
        
        System.out.println("Database tables and triggers created successfully");
        
    } catch (SQLException e) {
        System.out.println("Error creating tables: " + e.getMessage());
    }
}
    
    private static void insertDefaultRooms() {
        String checkRooms = "SELECT COUNT(*) as count FROM rooms";
        String insertRooms = "INSERT OR IGNORE INTO rooms (RoomNumber, Description, Category, Price, Status) VALUES " +
            "('101', '1 Queen Bed, Basic Air-Conditioning, Hot/Cold Shower, 32-inch LED TV, Work Desk', 'Budget / Essential', 2500.00, 'Available')," +
            "('102', '2 Twin Beds, Basic Air-Conditioning, Hot/Cold Shower, 32-inch LED TV, Work Desk', 'Budget / Essential', 3000.00, 'Available')," +
            "('201', '1 King Bed, Mini-Fridge, Safety Deposit Vault, 43-inch Smart TV, City View', 'Mid-Range / Comfort', 4500.00, 'Available')," +
            "('202', '2 Double Beds, Mini-Fridge, Safety Deposit Vault, 43-inch Smart TV, Garden View', 'Mid-Range / Comfort', 5000.00, 'Available')," +
            "('301', 'King Bed + Sofa Lounge, Nespresso Machine, Bathrobe & Slippers, Executive Desk', 'Business / Premium', 7500.00, 'Available')," +
            "('401', 'Separate Bedroom/Living Room, Full Kitchenette, Luxury Bathtub, Dining Table', 'Luxury / Executive', 12000.00, 'Available')" ;
        
        try (Connection conn = config.connectDB();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(checkRooms)) {
            
            if (rs.next() && rs.getInt("count") == 0) {
                stmt.execute(insertRooms);
                System.out.println("Default rooms inserted successfully");
            }
            
        } catch (SQLException e) {
            System.out.println("Error inserting default rooms: " + e.getMessage());
        }
    }
    
        private static void createDefaultAdmin() {
        String checkAdmin = "SELECT COUNT(*) as count FROM users WHERE Role = 'Admin'";

        // Hash the default password
        String hashedPassword = hashPassword("admin123");

        String insertAdmin = "INSERT OR IGNORE INTO users (Username, PasswordHash, FullName, Role, Email, PhoneNumber, IsActive) VALUES " +
            "('admin', '" + hashedPassword + "', 'System Administrator', 'Admin', 'admin@cozystay.com', '09171234567', 1)";

        try (Connection conn = config.connectDB();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(checkAdmin)) {

            if (rs.next() && rs.getInt("count") == 0) {
                stmt.execute(insertAdmin);
                System.out.println("Default admin created successfully with hashed password");
            }

        } catch (SQLException e) {
            System.out.println("Error creating default admin: " + e.getMessage());
        }
    }

    // Add this helper method for hashing passwords
    private static String hashPassword(String password) {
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