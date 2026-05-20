package com.lsbs.controller.user;

import com.lsbs.model.Booking;
import com.lsbs.model.User;
import com.lsbs.service.BookingService;
import com.lsbs.service.impl.BookingServiceImpl;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    private BookingService bookingService = new BookingServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        User user = (User) request.getSession().getAttribute("user");
        if (user == null) {
            response.sendRedirect("login");
            return;
        }

        String action = request.getParameter("action");
        if ("cancel".equals(action)) {
            String bookingIdParam = request.getParameter("id");
            if (bookingIdParam != null) {
                int bookingId = Integer.parseInt(bookingIdParam);
                Booking booking = bookingService.getBookingById(bookingId);
                // Verify ownership and status before cancelling
                if (booking != null && booking.getUserId() == user.getId() && "PENDING".equals(booking.getStatus())) {
                    bookingService.updateStatus(bookingId, "CANCELLED");
                    request.getSession().setAttribute("successMsg", "Booking cancelled successfully.");
                }
            }
            response.sendRedirect("dashboard");
            return;
        }

        List<Booking> myBookings = bookingService.getMyBookings(user.getId());
        request.setAttribute("bookings", myBookings);
        request.setAttribute("pageTitle", "My Dashboard");
        request.getRequestDispatcher("/WEB-INF/views/user/dashboard.jsp").forward(request, response);
    }
}
