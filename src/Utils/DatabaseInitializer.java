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
        dropExistingTriggers(); // Drop old triggers first
        createTables();
        insertDefaultRooms();
        createDefaultAdmin();
    }

    private static void dropExistingTriggers() {
        String[] dropTriggers = {
            "DROP TRIGGER IF EXISTS archive_deleted_guest;",
            "DROP TRIGGER IF EXISTS archive_deleted_user;",
            "DROP TRIGGER IF EXISTS archive_deleted_room;",
            "DROP TRIGGER IF EXISTS update_transactions_before_guest_delete;",
            "DROP TRIGGER IF EXISTS update_transactions_before_room_delete;",
            "DROP TRIGGER IF EXISTS update_transactions_before_user_delete;"
        };
        
        try (Connection conn = config.connectDB();
             Statement stmt = conn.createStatement()) {
            
            for (String drop : dropTriggers) {
                try {
                    stmt.execute(drop);
                    System.out.println("Dropped trigger: " + drop);
                } catch (SQLException e) {
                    // Ignore if trigger doesn't exist
                }
            }
            System.out.println("Existing triggers dropped successfully");
            
        } catch (SQLException e) {
            System.out.println("Error dropping triggers: " + e.getMessage());
        }
    }

    private static void createTables() {
    String[] tables = {
        // Original tables (keep as is)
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
        
        "CREATE TABLE IF NOT EXISTS rooms (" +
        "RoomID INTEGER PRIMARY KEY AUTOINCREMENT," +
        "RoomNumber TEXT UNIQUE NOT NULL," +
        "Description TEXT," +
        "Category TEXT NOT NULL," +
        "Price DECIMAL(10,2) NOT NULL," +
        "Status TEXT CHECK(Status IN ('Available', 'Occupied', 'Cleaning', 'Maintenance')) DEFAULT 'Available'," +
        "CreatedAt DATETIME DEFAULT CURRENT_TIMESTAMP" +
        ");",
        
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
        
        "CREATE TABLE IF NOT EXISTS transactions (" +
        "TransactionID INTEGER PRIMARY KEY AUTOINCREMENT," +
        "ReservationID INTEGER UNIQUE," +
        "UserID INTEGER," +
        "PaymentDate DATETIME DEFAULT CURRENT_TIMESTAMP," +
        "AmountPaid DECIMAL(10,2)," +
        "PaymentMethod TEXT CHECK(PaymentMethod IN ('Cash', 'Credit Card', 'Online', 'Bank Transfer'))," +
        "PaymentStatus TEXT CHECK(PaymentStatus IN ('Pending', 'Paid', 'Cancelled')) DEFAULT 'Pending'," +
        "ReceiptNumber TEXT UNIQUE," +
        "GuestName TEXT," + // Store guest name at time of transaction
        "RoomNumber TEXT," + // Store room number at time of transaction
        "StaffName TEXT," + // Store staff name at time of transaction
        "FOREIGN KEY (ReservationID) REFERENCES reservations(ReservationID)," +
        "FOREIGN KEY (UserID) REFERENCES users(UserID)" +
        ");",
        
        // ARCHIVE TABLES - for deleted records (Removed DeletedBy column)
        "CREATE TABLE IF NOT EXISTS deleted_guests (" +
        "ArchiveID INTEGER PRIMARY KEY AUTOINCREMENT," +
        "OriginalGuestID INTEGER," +
        "FirstName TEXT NOT NULL," +
        "LastName TEXT NOT NULL," +
        "Email TEXT," +
        "PhoneNumber TEXT," +
        "IdentityType TEXT," +
        "IdentityNumber TEXT," +
        "DeletedAt DATETIME DEFAULT CURRENT_TIMESTAMP," +
        "Reason TEXT" +
        ");",
        
        "CREATE TABLE IF NOT EXISTS deleted_users (" +
        "ArchiveID INTEGER PRIMARY KEY AUTOINCREMENT," +
        "OriginalUserID INTEGER," +
        "Username TEXT," +
        "FullName TEXT NOT NULL," +
        "Role TEXT," +
        "Email TEXT," +
        "PhoneNumber TEXT," +
        "DeletedAt DATETIME DEFAULT CURRENT_TIMESTAMP," +
        "Reason TEXT" +
        ");",
        
        "CREATE TABLE IF NOT EXISTS deleted_rooms (" +
        "ArchiveID INTEGER PRIMARY KEY AUTOINCREMENT," +
        "OriginalRoomID INTEGER," +
        "RoomNumber TEXT," +
        "Category TEXT," +
        "Price DECIMAL(10,2)," +
        "Description TEXT," +
        "DeletedAt DATETIME DEFAULT CURRENT_TIMESTAMP," +
        "Reason TEXT" +
        ");",
        
        // TRIGGERS to update transaction records before deletion
        "CREATE TRIGGER IF NOT EXISTS update_transactions_before_guest_delete " +
        "BEFORE DELETE ON guests " +
        "BEGIN " +
        "UPDATE transactions SET GuestName = (SELECT FirstName || ' ' || LastName FROM guests WHERE GuestID = OLD.GuestID) " +
        "WHERE ReservationID IN (SELECT ReservationID FROM reservations WHERE GuestID = OLD.GuestID);" +
        "END;",
        
        "CREATE TRIGGER IF NOT EXISTS update_transactions_before_room_delete " +
        "BEFORE DELETE ON rooms " +
        "BEGIN " +
        "UPDATE transactions SET RoomNumber = (SELECT RoomNumber FROM rooms WHERE RoomID = OLD.RoomID) " +
        "WHERE ReservationID IN (SELECT ReservationID FROM reservations WHERE RoomID = OLD.RoomID);" +
        "END;",
        
        "CREATE TRIGGER IF NOT EXISTS update_transactions_before_user_delete " +
        "BEFORE DELETE ON users " +
        "BEGIN " +
        "UPDATE transactions SET StaffName = (SELECT FullName FROM users WHERE UserID = OLD.UserID) " +
        "WHERE UserID = OLD.UserID;" +
        "END;",
        
        // TRIGGERS to archive deleted records (FIXED: Removed OLD.UserID references)
        "CREATE TRIGGER IF NOT EXISTS archive_deleted_guest " +
        "AFTER DELETE ON guests " +
        "BEGIN " +
        "INSERT INTO deleted_guests (OriginalGuestID, FirstName, LastName, Email, PhoneNumber, IdentityType, IdentityNumber, DeletedAt) " +
        "VALUES (OLD.GuestID, OLD.FirstName, OLD.LastName, OLD.Email, OLD.PhoneNumber, OLD.IdentityType, OLD.IdentityNumber, CURRENT_TIMESTAMP);" +
        "END;",
        
        "CREATE TRIGGER IF NOT EXISTS archive_deleted_user " +
        "AFTER DELETE ON users " +
        "BEGIN " +
        "INSERT INTO deleted_users (OriginalUserID, Username, FullName, Role, Email, PhoneNumber, DeletedAt) " +
        "VALUES (OLD.UserID, OLD.Username, OLD.FullName, OLD.Role, OLD.Email, OLD.PhoneNumber, CURRENT_TIMESTAMP);" +
        "END;",
        
        "CREATE TRIGGER IF NOT EXISTS archive_deleted_room " +
        "AFTER DELETE ON rooms " +
        "BEGIN " +
        "INSERT INTO deleted_rooms (OriginalRoomID, RoomNumber, Category, Price, Description, DeletedAt) " +
        "VALUES (OLD.RoomID, OLD.RoomNumber, OLD.Category, OLD.Price, OLD.Description, CURRENT_TIMESTAMP);" +
        "END;"
    };
    
    try (Connection conn = config.connectDB();
         Statement stmt = conn.createStatement()) {
        
        for (String table : tables) {
            stmt.execute(table);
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