package com.lsbs.controller.auth;

import com.lsbs.model.User;
import com.lsbs.service.UserService;
import com.lsbs.service.impl.UserServiceImpl;
import com.lsbs.util.InputValidator;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setAttribute("pageTitle", "Create Account");
        request.getRequestDispatcher("/WEB-INF/views/auth/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");

        // Comprehensive Validation
        if (!validateRegistration(fullName, email, password, phone, request)) {
            doGet(request, response);
            return;
        }

        User user = new User();
        user.setFullName(fullName.trim());
        user.setEmail(email.trim().toLowerCase());
        user.setPassword(password);
        user.setPhone(phone.trim());
        user.setAddress(address != null ? address.trim() : "");

        String result = userService.registerUser(user);

        if (result.contains("Successful")) {
            request.getSession().setAttribute("successMsg", result);
            response.sendRedirect(request.getContextPath() + "/login");
        } else {
            request.setAttribute("errorMsg", result);
            doGet(request, response);
        }
    }

    private boolean validateRegistration(String fullName, String email, String password, 
                                         String phone, HttpServletRequest request) {
        
        // Check empty fields
        if (InputValidator.isEmpty(fullName) || InputValidator.isEmpty(email) || 
            InputValidator.isEmpty(password) || InputValidator.isEmpty(phone)) {
            request.setAttribute("errorMsg", "All required fields must be filled.");
            return false;
        }

        // Validate full name
        if (!InputValidator.isValidFullName(fullName)) {
            request.setAttribute("errorMsg", "Full name must be at least 2 characters long.");
            return false;
        }

        // Validate email
        if (!InputValidator.isValidEmail(email)) {
            request.setAttribute("errorMsg", "Please enter a valid email address.");
            return false;
        }

        // Validate phone
        if (!InputValidator.isValidPhone(phone)) {
            request.setAttribute("errorMsg", "Phone number must contain 10-15 digits only.");
            return false;
        }

        // Validate password strength
        if (!InputValidator.isStrongPassword(password)) {
            String error = InputValidator.getPasswordStrengthError(password);
            request.setAttribute("errorMsg", error);
            return false;
        }

        return true;
    }
}
