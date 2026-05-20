package com.lsbs.dao.impl;

import com.lsbs.dao.WishlistDAO;
import com.lsbs.model.Wishlist;
import com.lsbs.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WishlistDAOImpl implements WishlistDAO {

    @Override
    public boolean save(int userId, int serviceId) {
        String sql = "INSERT IGNORE INTO wishlist (user_id, service_id) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, serviceId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean delete(int userId, int serviceId) {
        String sql = "DELETE FROM wishlist WHERE user_id = ? AND service_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, serviceId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Wishlist> findByUserId(int userId) {
        List<Wishlist> list = new ArrayList<>();
        String sql = "SELECT w.*, s.name as service_name, s.price, c.name as cat_name " +
                     "FROM wishlist w " +
                     "JOIN services s ON w.service_id = s.id " +
                     "JOIN categories c ON s.category_id = c.id " +
                     "WHERE w.user_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Wishlist w = new Wishlist();
                w.setId(rs.getInt("id"));
                w.setUserId(rs.getInt("user_id"));
                w.setServiceId(rs.getInt("service_id"));
                w.setServiceName(rs.getString("service_name"));
                w.setServicePrice(rs.getDouble("price"));
                w.setCategoryName(rs.getString("cat_name"));
                w.setAddedAt(rs.getTimestamp("added_at"));
                list.add(w);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean isWishlisted(int userId, int serviceId) {
        String sql = "SELECT id FROM wishlist WHERE user_id = ? AND service_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, serviceId);
            return ps.executeQuery().next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
