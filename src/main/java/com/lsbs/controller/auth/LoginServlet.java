package com.lsbs.controller.auth;

import com.lsbs.model.User;
import com.lsbs.service.UserService;
import com.lsbs.service.impl.UserServiceImpl;
import com.lsbs.util.InputValidator;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

import com.lsbs.dao.WishlistDAO;
import com.lsbs.dao.impl.WishlistDAOImpl;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setAttribute("pageTitle", "Login");
        request.getRequestDispatcher("/WEB-INF/views/auth/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // Validation
        if (InputValidator.isEmpty(email) || InputValidator.isEmpty(password)) {
            request.setAttribute("errorMsg", "Email and Password are required.");
            doGet(request, response);
            return;
        }

        if (!InputValidator.isValidEmail(email)) {
            request.setAttribute("errorMsg", "Please enter a valid email address.");
            doGet(request, response);
            return;
        }

        User user = userService.loginUser(email.trim().toLowerCase(), password);

        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("user", user);

            WishlistDAO wishlistDAO = new WishlistDAOImpl();
            session.setAttribute("wishlistCount", wishlistDAO.findByUserId(user.getId()).size());

            // "Remember Me" logic with security flags
            String rememberMe = request.getParameter("rememberMe");
            if (rememberMe != null) {
                Cookie cookie = new Cookie("userEmail", user.getEmail());
                cookie.setMaxAge(60 * 60 * 24 * 7); // 7 days
                cookie.setHttpOnly(true);  // Prevent XSS attacks
                cookie.setSecure(request.isSecure()); // Only send over HTTPS in production
                cookie.setPath("/");
                response.addCookie(cookie);
            }
            
            // Role-based redirection
            if (user.getRoleName().equalsIgnoreCase("ADMIN")) {
                response.sendRedirect(request.getContextPath() + "/admin/dashboard");
            } else {
                response.sendRedirect(request.getContextPath() + "/dashboard");
            }
        } else {
            request.setAttribute("errorMsg", "Invalid Email or Password.");
            doGet(request, response);
        }
    }
}
