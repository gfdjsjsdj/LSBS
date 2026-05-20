package com.lsbs.controller;

import com.lsbs.dao.ContactDAO;
import com.lsbs.dao.impl.ContactDAOImpl;
import com.lsbs.model.Contact;
import com.lsbs.util.InputValidator;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/contact")
public class ContactServlet extends HttpServlet {

    private ContactDAO contactDAO = new ContactDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setAttribute("pageTitle", "Contact Us");
        request.getRequestDispatcher("/WEB-INF/views/public/contact.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String subject = request.getParameter("subject");
        String message = request.getParameter("message");

        // Validation
        if (InputValidator.isEmpty(name) || InputValidator.isEmpty(email) || 
            InputValidator.isEmpty(subject) || InputValidator.isEmpty(message)) {
            request.setAttribute("errorMsg", "All fields are required.");
            doGet(request, response);
            return;
        }

        if (!InputValidator.isValidEmail(email)) {
            request.setAttribute("errorMsg", "Please enter a valid email address.");
            doGet(request, response);
            return;
        }

        if (!InputValidator.hasMaxLength(subject, 255) || !InputValidator.hasMaxLength(message, 2000)) {
            request.setAttribute("errorMsg", "Input exceeds maximum length.");
            doGet(request, response);
            return;
        }

        Contact contact = new Contact();
        contact.setName(InputValidator.sanitizeInput(name.trim()));
        contact.setEmail(email.trim().toLowerCase());
        contact.setSubject(InputValidator.sanitizeInput(subject.trim()));
        contact.setMessage(InputValidator.sanitizeInput(message.trim()));

        boolean saved = contactDAO.save(contact);
        if (saved) {
            request.setAttribute("successMsg", "Thank you! Your message has been sent. We'll get back to you soon.");
        } else {
            request.setAttribute("errorMsg", "Oops! Something went wrong. Please try again.");
        }
        doGet(request, response);
    }
}
