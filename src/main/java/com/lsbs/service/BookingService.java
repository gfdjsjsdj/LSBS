package com.lsbs.service;

import com.lsbs.model.Booking;
import java.util.List;

public interface BookingService {
    String placeBooking(Booking booking);
    boolean updateStatus(int bookingId, String status);
    List<Booking> getMyBookings(int userId);
    List<Booking> getAllBookings();
    Booking getBookingById(int id);
}
