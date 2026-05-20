package com.lsbs.controller.user;

import com.lsbs.model.Service;
import com.lsbs.service.ServiceService;
import com.lsbs.service.impl.ServiceServiceImpl;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/services")
public class UserServiceServlet extends HttpServlet {

    private ServiceService serviceService = new ServiceServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String categoryIdParam = request.getParameter("category");
        String keyword = request.getParameter("search");
        
        List<Service> services;
        
        if (keyword != null && !keyword.isEmpty()) {
            services = serviceService.searchServices(keyword);
        } else if (categoryIdParam != null && !categoryIdParam.isEmpty()) {
            services = serviceService.getServicesByCategory(Integer.parseInt(categoryIdParam));
        } else {
            services = serviceService.getAllServices();
        }

        request.setAttribute("services", services);
        request.setAttribute("categories", serviceService.getAllCategories());
        request.setAttribute("pageTitle", "Our Services");
        request.getRequestDispatcher("/WEB-INF/views/user/services.jsp").forward(request, response);
    }
}
