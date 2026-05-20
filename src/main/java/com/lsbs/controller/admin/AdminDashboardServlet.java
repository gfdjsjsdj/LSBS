package com.lsbs.controller.admin;

import com.lsbs.util.DBConnection;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        int totalUsers = 0;
        int totalBookings = 0;
        int totalServices = 0;
        int totalMessages = 0;
        double totalRevenue = 0.0;

        // Booking status counts for Pie Chart
        int pendingBookings = 0;
        int approvedBookings = 0;
        int completedBookings = 0;
        int cancelledBookings = 0;

        // Category data for Bar Chart
        StringBuilder catNames = new StringBuilder();
        StringBuilder catCounts = new StringBuilder();

        try (Connection conn = DBConnection.getConnection()) {
            // 1. Total Users
            try (PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*) FROM users WHERE role_id = 2")) {
                ResultSet rs = ps.executeQuery();
                if (rs.next()) totalUsers = rs.getInt(1);
            }

            // 2. Total Bookings
            try (PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*) FROM bookings")) {
                ResultSet rs = ps.executeQuery();
                if (rs.next()) totalBookings = rs.getInt(1);
            }

            // 3. Total Services
            try (PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*) FROM services")) {
                ResultSet rs = ps.executeQuery();
                if (rs.next()) totalServices = rs.getInt(1);
            }

            // 4. Revenue (Completed Only)
            try (PreparedStatement ps = conn.prepareStatement("SELECT SUM(total_price) FROM bookings WHERE status = 'COMPLETED'")) {
                ResultSet rs = ps.executeQuery();
                if (rs.next()) totalRevenue = rs.getDouble(1);
            }

            // 5. Total Messages
            try (PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*) FROM contacts")) {
                ResultSet rs = ps.executeQuery();
                if (rs.next()) totalMessages = rs.getInt(1);
            }

            // 6. Booking Status Breakdown (Pie Chart)
            try (PreparedStatement ps = conn.prepareStatement(
                    "SELECT status, COUNT(*) as cnt FROM bookings GROUP BY status")) {
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    String status = rs.getString("status");
                    int cnt = rs.getInt("cnt");
                    if (status != null) {
                        switch (status.toUpperCase()) {
                            case "PENDING": pendingBookings = cnt; break;
                            case "APPROVED": approvedBookings = cnt; break;
                            case "COMPLETED": completedBookings = cnt; break;
                            case "CANCELLED": cancelledBookings = cnt; break;
                        }
                    }
                }
            }

            // 7. Services per Category (Bar Chart)
            // First, get counts for all defined categories
            try (PreparedStatement ps = conn.prepareStatement(
                    "SELECT c.name, COUNT(s.id) as cnt FROM categories c " +
                    "LEFT JOIN services s ON c.id = s.category_id " +
                    "GROUP BY c.id, c.name ORDER BY c.name")) {
                ResultSet rs = ps.executeQuery();
                boolean first = true;
                while (rs.next()) {
                    String name = rs.getString("name");
                    int cnt = rs.getInt("cnt");
                    if (name != null) {
                        if (!first) { catNames.append(","); catCounts.append(","); }
                        catNames.append("'").append(name.replace("'", "\\'")).append("'");
                        catCounts.append(cnt);
                        first = false;
                    }
                }
                
                // Second, check for orphaned services (uncategorized)
                try (PreparedStatement ps2 = conn.prepareStatement(
                        "SELECT COUNT(*) FROM services WHERE category_id IS NULL OR category_id NOT IN (SELECT id FROM categories)")) {
                    ResultSet rs2 = ps2.executeQuery();
                    if (rs2.next()) {
                        int orphanCount = rs2.getInt(1);
                        if (orphanCount > 0) {
                            if (catNames.length() > 0) { catNames.append(","); catCounts.append(","); }
                            catNames.append("'Uncategorized'");
                            catCounts.append(orphanCount);
                        }
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        request.setAttribute("totalUsers", totalUsers);
        request.setAttribute("totalBookings", totalBookings);
        request.setAttribute("totalServices", totalServices);
        request.setAttribute("totalMessages", totalMessages);
        request.setAttribute("totalRevenue", totalRevenue);

        request.setAttribute("pendingBookings", pendingBookings);
        request.setAttribute("approvedBookings", approvedBookings);
        request.setAttribute("completedBookings", completedBookings);
        request.setAttribute("cancelledBookings", cancelledBookings);

        request.setAttribute("catNames", catNames.toString());
        request.setAttribute("catCounts", catCounts.toString());

        request.setAttribute("pageTitle", "Admin Dashboard");
        request.getRequestDispatcher("/WEB-INF/views/admin/dashboard.jsp").forward(request, response);
    }
}
