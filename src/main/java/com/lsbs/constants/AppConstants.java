package com.lsbs.constants;

/**
 * Application-wide constants for database and role management.
 */
public class AppConstants {
    // Database Configuration
    public static final String DB_URL = "jdbc:mysql://localhost:3306/lsbs_db?useSSL=false&allowPublicKeyRetrieval=true";
    public static final String DB_USER = "root";
    public static final String DB_PASSWORD = ""; // Update this based on your local MySQL setup
    public static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";

    // User Roles
    public static final String ROLE_ADMIN = "ADMIN";
    public static final String ROLE_USER = "USER";

    // Booking Statuses
    public static final String STATUS_PENDING = "PENDING";
    public static final String STATUS_APPROVED = "APPROVED";
    public static final String STATUS_COMPLETED = "COMPLETED";
    public static final String STATUS_CANCELLED = "CANCELLED";

    // Message Keys
    public static final String MSG_SUCCESS = "successMsg";
    public static final String MSG_ERROR = "errorMsg";
}
