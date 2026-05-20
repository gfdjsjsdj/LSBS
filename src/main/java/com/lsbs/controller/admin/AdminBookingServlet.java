package com.lsbs.controller.admin;

import com.lsbs.model.Booking;
import com.lsbs.service.BookingService;
import com.lsbs.service.impl.BookingServiceImpl;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/bookings")
public class AdminBookingServlet extends HttpServlet {

    private BookingService bookingService = new BookingServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        if ("updateStatus".equals(action)) {
            updateStatus(request, response);
            return;
        }

        List<Booking> allBookings = bookingService.getAllBookings();
        request.setAttribute("bookings", allBookings);
        request.setAttribute("pageTitle", "All Bookings");
        request.getRequestDispatcher("/WEB-INF/views/admin/listBookings.jsp").forward(request, response);
    }

    private void updateStatus(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String status = request.getParameter("status");
        
        bookingService.updateStatus(id, status);
        response.sendRedirect("bookings?msg=status_updated");
    }
}
