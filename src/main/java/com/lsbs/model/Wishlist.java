package com.lsbs.model;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * Wishlist Entity for tracking user favorites.
 */
public class Wishlist implements Serializable {
    private int id;
    private int userId;
    private int serviceId;
    private String serviceName; // Helper
    private double servicePrice; // Helper
    private String categoryName; // Helper
    private Timestamp addedAt;

    public Wishlist() {}

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getServiceId() { return serviceId; }
    public void setServiceId(int serviceId) { this.serviceId = serviceId; }

    public String getServiceName() { return serviceName; }
    public void setServiceName(String serviceName) { this.serviceName = serviceName; }

    public double getServicePrice() { return servicePrice; }
    public void setServicePrice(double servicePrice) { this.servicePrice = servicePrice; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public Timestamp getAddedAt() { return addedAt; }
    public void setAddedAt(Timestamp addedAt) { this.addedAt = addedAt; }
}
