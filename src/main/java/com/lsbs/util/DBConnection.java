package com.lsbs.util;

import com.lsbs.constants.AppConstants;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Singleton Utility class for MySQL Database Connection.
 */
public class DBConnection {

    public static Connection getConnection() {
        try {
            Class.forName(AppConstants.DB_DRIVER);
            System.out.println("Connecting to: " + AppConstants.DB_URL);
            return DriverManager.getConnection(
                AppConstants.DB_URL, 
                AppConstants.DB_USER, 
                AppConstants.DB_PASSWORD
            );
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("CRITICAL: Database Connection Failed! Error: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Closes DB resources safely to prevent memory leaks.
     */
    public static void closeResources(ResultSet rs, Statement st, Connection conn) {
        try {
            if (rs != null) rs.close();
            if (st != null) st.close();
            // In a real connection pool (like Hikari), conn.close() returns it to the pool.
            // In raw JDBC, we close it if we want to release the socket.
            if (conn != null && !conn.isClosed()) {
                // For this Singleton implementation, we usually keep the connection open 
                // until app shutdown, but for coursework, explicit closing in DAOs is safer.
                conn.close();
            }
        } catch (SQLException e) {
            System.err.println("ERROR: Failed to close resources: " + e.getMessage());
        }
    }
}
