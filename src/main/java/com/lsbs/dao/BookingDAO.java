package com.lsbs.dao;

import com.lsbs.model.Booking;
import java.util.List;

public interface BookingDAO {
    boolean save(Booking booking);
    boolean updateStatus(int id, String status);
    List<Booking> findAll();
    List<Booking> findByUserId(int userId);
    Booking findById(int id);
    boolean exists(int userId, int serviceId, java.sql.Date date);
}
