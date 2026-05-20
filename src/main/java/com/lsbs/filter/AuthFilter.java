package com.lsbs.filter;

import com.lsbs.dao.UserDAO;
import com.lsbs.dao.impl.UserDAOImpl;
import com.lsbs.model.User;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Filter to protect private routes from unauthenticated access.
 */
@WebFilter("/*")
public class AuthFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        HttpSession session = httpRequest.getSession(true);

        String path = httpRequest.getRequestURI().substring(httpRequest.getContextPath().length());

        // Auto-login via Cookie
        if (session.getAttribute("user") == null) {
            Cookie[] cookies = httpRequest.getCookies();
            if (cookies != null) {
                for (Cookie c : cookies) {
                    if ("userEmail".equals(c.getName())) {
                        UserDAO userDAO = new UserDAOImpl();
                        User user = userDAO.findByEmail(c.getValue());
                        if (user != null) {
                            session.setAttribute("user", user);
                        }
                    }
                }
            }
        }

        // Define public paths
        boolean isPublicPath = path.equals("/") || 
                               path.equals("/login") || 
                               path.equals("/register") || 
                               path.startsWith("/assets/") ||
                               path.startsWith("/about") ||
                               path.startsWith("/contact") ||
                               path.startsWith("/book") ||
                               path.startsWith("/services"); 

        boolean isLoggedIn = (session != null && session.getAttribute("user") != null);

        if (isLoggedIn || isPublicPath) {
            // Role Based Access Control
            if (path.startsWith("/admin")) {
                User user = (User) session.getAttribute("user");
                if (user != null && user.getRoleName().equalsIgnoreCase("ADMIN")) {
                    chain.doFilter(request, response);
                } else {
                    httpResponse.sendRedirect(httpRequest.getContextPath() + "/login?error=unauthorized");
                }
            } else if (path.startsWith("/user")) {
                if (isLoggedIn) {
                    chain.doFilter(request, response);
                } else {
                    httpResponse.sendRedirect(httpRequest.getContextPath() + "/login");
                }
            } else {
                chain.doFilter(request, response);
            }
        } else {
            // Redirect to login if trying to access private page while logged out
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login");
        }
    }

    @Override
    public void destroy() {}
}
