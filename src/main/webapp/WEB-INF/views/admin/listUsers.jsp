<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<% request.setAttribute("activePage", "users"); %>
<jsp:include page="sidebar.jsp" />

    <p style="color: #64748b; margin-bottom: 1.5rem;">Manage all registered users and their roles.</p>

    <div class="alert alert-success" style="display: ${param.msg == 'user_deleted' ? 'block' : 'none'}">User has been successfully removed.</div>

    <div class="admin-card">
        <table>
            <thead>
                <tr>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Phone</th>
                    <th>Role</th>
                    <th>Joined</th>
                    <th style="text-align: right;">Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="user" items="${users}">
                    <tr>
                        <td style="font-weight: 600; color: #0f172a;">${user.fullName}</td>
                        <td>${user.email}</td>
                        <td>${user.phone}</td>
                        <td>
                            <span class="status-badge" style="background: ${user.roleName == 'ADMIN' ? '#fee2e2' : '#e0f2fe'}; color: ${user.roleName == 'ADMIN' ? '#991b1b' : '#075985'};">
                                ${user.roleName}
                            </span>
                        </td>
                        <td style="font-size: 0.85rem;">${user.createdAt}</td>
                        <td style="text-align: right;">
                            <c:if test="${user.roleName != 'ADMIN'}">
                                <a href="${pageContext.request.contextPath}/admin/users?action=delete&id=${user.id}" 
                                   onclick="return confirm('Are you sure you want to delete this user?')"
                                   class="btn btn-danger" style="padding: 0.4rem 1rem;">Delete</a>
                            </c:if>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty users}">
                    <tr><td colspan="6" style="padding: 3rem; text-align: center; color: #94a3b8;">No users found.</td></tr>
                </c:if>
            </tbody>
        </table>
    </div>

<jsp:include page="admin-footer.jsp" />
