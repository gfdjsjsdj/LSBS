package com.lsbs.controller.user;

import com.lsbs.model.Booking;
import com.lsbs.model.Service;
import com.lsbs.model.User;
import com.lsbs.service.BookingService;
import com.lsbs.service.ServiceService;
import com.lsbs.service.impl.BookingServiceImpl;
import com.lsbs.service.impl.ServiceServiceImpl;
import com.lsbs.util.InputValidator;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;
import java.sql.Time;
import java.time.LocalDate;

@WebServlet("/book")
public class BookingServlet extends HttpServlet {

    private BookingService bookingService = new BookingServiceImpl();
    private ServiceService serviceService = new ServiceServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            String serviceIdParam = request.getParameter("id");
            if (serviceIdParam == null || serviceIdParam.isEmpty()) {
                response.sendRedirect("services");
                return;
            }

            int serviceId = Integer.parseInt(serviceIdParam);
            Service service = serviceService.getServiceById(serviceId);

            if (service == null) {
                response.sendRedirect("services");
                return;
            }

            request.setAttribute("service", service);
            request.setAttribute("pageTitle", "Confirm Booking");
            request.setAttribute("minDate", LocalDate.now().toString());
            request.getRequestDispatcher("/WEB-INF/views/user/bookingForm.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            response.sendRedirect("services?error=invalid_service");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("services?error=internal_error");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        try {
            User user = (User) request.getSession().getAttribute("user");
            if (user == null) {
                response.sendRedirect("login");
                return;
            }

            String serviceIdParam = request.getParameter("serviceId");
            String dateStr = request.getParameter("date");
            String timeStr = request.getParameter("time");
            String notes = request.getParameter("notes");

            // Validation
            if (InputValidator.isEmpty(serviceIdParam) || InputValidator.isEmpty(dateStr) || 
                InputValidator.isEmpty(timeStr)) {
                request.setAttribute("errorMsg", "Service, date, and time are required.");
                doGet(request, response);
                return;
            }

            int serviceId = Integer.parseInt(serviceIdParam);
            LocalDate bookingDate = LocalDate.parse(dateStr);

            // Prevent past date bookings
            if (bookingDate.isBefore(LocalDate.now())) {
                request.setAttribute("errorMsg", "Booking date cannot be in the past.");
                doGet(request, response);
                return;
            }

            // Validate time format (HH:mm)
            if (!timeStr.matches("^([01]?[0-9]|2[0-3]):[0-5][0-9]$")) {
                request.setAttribute("errorMsg", "Invalid time format. Please use HH:mm.");
                doGet(request, response);
                return;
            }

            Booking booking = new Booking();
            booking.setUserId(user.getId());
            booking.setServiceId(serviceId);
            booking.setBookingDate(Date.valueOf(dateStr));
            booking.setBookingTime(Time.valueOf(timeStr + ":00"));
            booking.setSpecialNotes(notes != null && !notes.isEmpty() ? InputValidator.sanitizeInput(notes.trim()) : "");

            String result = bookingService.placeBooking(booking);

            if (result.startsWith("Success")) {
                request.getSession().setAttribute("successMsg", result);
                response.sendRedirect(request.getContextPath() + "/dashboard");
            } else {
                request.setAttribute("errorMsg", result);
                doGet(request, response);
            }
        } catch (NumberFormatException e) {
            request.setAttribute("errorMsg", "Invalid input format.");
            doGet(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMsg", "An error occurred. Please try again.");
            doGet(request, response);
        }
    }
}
