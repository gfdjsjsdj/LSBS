package com.lsbs.controller.user;

import com.lsbs.model.User;
import com.lsbs.service.UserService;
import com.lsbs.service.impl.UserServiceImpl;
import com.lsbs.util.InputValidator;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/user/profile")
public class UserProfileServlet extends HttpServlet {

    private UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        // Refresh user data from DB to ensure it's up to date
        User updatedUser = userService.getUserById(user.getId());
        session.setAttribute("user", updatedUser);
        
        request.setAttribute("pageTitle", "My Profile");
        request.getRequestDispatcher("/WEB-INF/views/user/profile.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String fullName = request.getParameter("fullName");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");

        // Validation
        if (InputValidator.isEmpty(fullName) || InputValidator.isEmpty(phone)) {
            request.setAttribute("errorMsg", "Full name and phone are required.");
            doGet(request, response);
            return;
        }

        if (!InputValidator.isValidFullName(fullName)) {
            request.setAttribute("errorMsg", "Full name must be at least 2 characters long.");
            doGet(request, response);
            return;
        }

        if (!InputValidator.isValidPhone(phone)) {
            request.setAttribute("errorMsg", "Phone number must contain 10-15 digits only.");
            doGet(request, response);
            return;
        }

        User profileToUpdate = new User();
        profileToUpdate.setId(user.getId());
        profileToUpdate.setFullName(fullName.trim());
        profileToUpdate.setPhone(phone.trim());
        profileToUpdate.setAddress(address != null ? address.trim() : "");

        boolean success = userService.updateProfile(profileToUpdate);
        
        if (success) {
            // Refresh session with updated user
            User updatedUser = userService.getUserById(user.getId());
            session.setAttribute("user", updatedUser);
            response.sendRedirect(request.getContextPath() + "/user/profile?msg=success");
        } else {
            request.setAttribute("errorMsg", "Failed to update profile. Please try again.");
            doGet(request, response);
        }
    }
}
