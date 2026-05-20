package com.lsbs.controller.user;

import com.lsbs.dao.WishlistDAO;
import com.lsbs.dao.impl.WishlistDAOImpl;
import com.lsbs.model.User;
import com.lsbs.model.Wishlist;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/wishlist")
public class WishlistServlet extends HttpServlet {

    private WishlistDAO wishlistDAO = new WishlistDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        User user = (User) request.getSession().getAttribute("user");
        if (user == null) {
            response.sendRedirect("login");
            return;
        }

        String action = request.getParameter("action");
        int serviceId = request.getParameter("id") != null ? Integer.parseInt(request.getParameter("id")) : 0;

        if ("add".equals(action)) {
            wishlistDAO.save(user.getId(), serviceId);
            request.getSession().setAttribute("wishlistCount", wishlistDAO.findByUserId(user.getId()).size());
            response.sendRedirect("services?msg=wishlist_added");
            return;
        } else if ("remove".equals(action)) {
            wishlistDAO.delete(user.getId(), serviceId);
            request.getSession().setAttribute("wishlistCount", wishlistDAO.findByUserId(user.getId()).size());
            response.sendRedirect("wishlist");
            return;
        }

        List<Wishlist> wishlist = wishlistDAO.findByUserId(user.getId());
        request.setAttribute("wishlist", wishlist);
        request.setAttribute("pageTitle", "My Wishlist");
        request.getRequestDispatcher("/WEB-INF/views/user/wishlist.jsp").forward(request, response);
    }
}
