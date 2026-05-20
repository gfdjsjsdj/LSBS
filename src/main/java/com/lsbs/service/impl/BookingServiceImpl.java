package com.lsbs.service.impl;

import com.lsbs.constants.AppConstants;
import com.lsbs.dao.BookingDAO;
import com.lsbs.dao.ServiceDAO;
import com.lsbs.dao.impl.BookingDAOImpl;
import com.lsbs.dao.impl.ServiceDAOImpl;
import com.lsbs.model.Booking;
import com.lsbs.model.Service;
import com.lsbs.service.BookingService;
import java.util.List;

public class BookingServiceImpl implements BookingService {

    private BookingDAO bookingDAO = new BookingDAOImpl();
    private ServiceDAO serviceDAO = new ServiceDAOImpl();

    @Override
    public String placeBooking(Booking booking) {
        // 1. Check if user already booked this service on the same date
        if (bookingDAO.exists(booking.getUserId(), booking.getServiceId(), booking.getBookingDate())) {
            return "Error: You have already booked this service for the selected date.";
        }

        // 2. Get current service price to lock it in the booking
        Service service = serviceDAO.findById(booking.getServiceId());
        if (service == null) return "Error: Service not found.";
        
        booking.setTotalPrice(service.getPrice());
        booking.setStatus(AppConstants.STATUS_PENDING);

        boolean saved = bookingDAO.save(booking);
        return saved ? "Success: Your booking has been placed and is pending approval." : "Error: Failed to place booking.";
    }

    @Override
    public boolean updateStatus(int bookingId, String status) {
        return bookingDAO.updateStatus(bookingId, status);
    }

    @Override
    public List<Booking> getMyBookings(int userId) {
        return bookingDAO.findByUserId(userId);
    }

    @Override
    public List<Booking> getAllBookings() {
        return bookingDAO.findAll();
    }

    @Override
    public Booking getBookingById(int id) {
        return bookingDAO.findById(id);
    }
}
