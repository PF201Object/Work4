package Config;

public class Session {
    private static int userID;
    private static String username;
    private static String fullName;
    private static String role;
    private static String email;
    private static String phoneNumber;
    private static String profileImage;
    private static boolean isActive;
    private static String lastLogin;
    
    public static void setSession(int id, String uname, String fname, String r, String em, String phone, String img, boolean active) {
        userID = id;
        username = uname;
        fullName = fname;
        role = r;
        email = em;
        phoneNumber = phone;
        profileImage = img;
        isActive = active;
    }
    
    public static void setSession(int id, String uname, String fname, String r, String em, String phone, String img, boolean active, String last) {
        userID = id;
        username = uname;
        fullName = fname;
        role = r;
        email = em;
        phoneNumber = phone;
        profileImage = img;
        isActive = active;
        lastLogin = last;
    }
    
    public static void clearSession() {
        userID = 0;
        username = null;
        fullName = null;
        role = null;
        email = null;
        phoneNumber = null;
        profileImage = null;
        isActive = false;
        lastLogin = null;
    }
    
    public static int getUserID() { return userID; }
    public static String getUsername() { return username; }
    public static String getFullName() { return fullName; }
    public static String getRole() { return role; }
    public static String getEmail() { return email; }
    public static String getPhoneNumber() { return phoneNumber; }
    public static String getProfileImage() { return profileImage; }
    public static boolean isActive() { return isActive; }
    public static String getLastLogin() { return lastLogin; }
    public static boolean isAdmin() { return "Admin".equals(role); }
    public static boolean isStaff() { return "Staff".equals(role); }
    
    public static String getRoleBadge() {
        if (isAdmin()) return "[ADMIN]";
        if (isStaff()) return "[STAFF]";
        return "[GUEST]";
    }
}