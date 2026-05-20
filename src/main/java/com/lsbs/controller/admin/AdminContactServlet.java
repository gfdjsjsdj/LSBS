package com.lsbs.controller.admin;

import com.lsbs.dao.ContactDAO;
import com.lsbs.dao.impl.ContactDAOImpl;
import com.lsbs.model.Contact;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/contacts")
public class AdminContactServlet extends HttpServlet {

    private ContactDAO contactDAO = new ContactDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            contactDAO.delete(id);
            response.sendRedirect(request.getContextPath() + "/admin/contacts?msg=deleted");
            return;
        }

        List<Contact> contacts = contactDAO.findAll();
        request.setAttribute("contacts", contacts);
        request.setAttribute("pageTitle", "Inquiries");
        request.getRequestDispatcher("/WEB-INF/views/admin/listContacts.jsp").forward(request, response);
    }
}
