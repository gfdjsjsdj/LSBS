<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<% request.setAttribute("activePage", "services"); %>
<jsp:include page="sidebar.jsp" />

    <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 1.5rem;">
        <p style="color: #64748b;">Manage your platform's service offerings.</p>
        <a href="${pageContext.request.contextPath}/admin/services?action=new" class="btn btn-primary">+ Add New Service</a>
    </div>

    <div class="alert alert-success" style="display: ${param.msg == 'added' ? 'block' : 'none'}">Service added successfully!</div>
    <div class="alert alert-success" style="display: ${param.msg == 'updated' ? 'block' : 'none'}">Service updated successfully!</div>
    <div class="alert alert-success" style="display: ${param.msg == 'deleted' ? 'block' : 'none'}">Service deleted successfully!</div>

    <div class="admin-card">
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Service Name</th>
                    <th>Category</th>
                    <th>Price</th>
                    <th style="text-align: center;">Image</th>
                    <th style="text-align: right;">Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="svc" items="${services}">
                    <tr>
                        <td style="font-weight: 600;">#${svc.id}</td>
                        <td>
                            <div style="font-weight: 600; color: #0f172a;">${svc.name}</div>
                            <div style="font-size: 0.8rem; color: #94a3b8; max-width: 300px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap;">${svc.description}</div>
                        </td>
                        <td>
                            <span style="background: #e0f2fe; color: #0369a1; padding: 0.25rem 0.75rem; border-radius: 999px; font-size: 0.75rem; font-weight: 600;">${svc.categoryName}</span>
                        </td>
                        <td style="font-weight: 700; color: #0f172a;">$${svc.price}</td>
                        <td style="text-align: center;">
                            <c:if test="${not empty svc.imagePath}">
                                <img src="${pageContext.request.contextPath}/${svc.imagePath}" 
                                     alt="${svc.name}" 
                                     style="width: 60px; height: 60px; object-fit: cover; border-radius: 8px; cursor: pointer;"
                                     onclick="window.open('${pageContext.request.contextPath}/${svc.imagePath}', '_blank')"
                                     title="Click to view full image">
                            </c:if>
                            <c:if test="${empty svc.imagePath}">
                                <span style="color: #94a3b8; font-size: 0.75rem;">No image</span>
                            </c:if>
                        </td>
                        <td style="text-align: right;">
                            <a href="${pageContext.request.contextPath}/admin/services?action=edit&id=${svc.id}" class="btn btn-secondary" style="padding: 0.4rem 1rem;">Edit</a>
                            <a href="${pageContext.request.contextPath}/admin/services?action=delete&id=${svc.id}" 
                               onclick="return confirm('Are you sure?')" class="btn btn-danger" style="padding: 0.4rem 1rem;">Delete</a>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty services}">
                    <tr><td colspan="6" style="padding: 3rem; text-align: center; color: #94a3b8;">No services found. Start by adding one!</td></tr>
                </c:if>
            </tbody>
        </table>
    </div>

<jsp:include page="admin-footer.jsp" />
