package com.lsbs.controller.admin;

import com.lsbs.dao.UserDAO;
import com.lsbs.dao.impl.UserDAOImpl;
import com.lsbs.model.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/users")
public class AdminUserServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            userDAO.delete(id);
            response.sendRedirect(request.getContextPath() + "/admin/users?msg=user_deleted");
            return;
        }

        List<User> users = userDAO.findAll();
        request.setAttribute("users", users);
        request.setAttribute("pageTitle", "Manage Users");
        request.getRequestDispatcher("/WEB-INF/views/admin/listUsers.jsp").forward(request, response);
    }
}
