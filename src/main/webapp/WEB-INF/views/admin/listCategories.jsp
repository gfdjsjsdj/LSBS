<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<% request.setAttribute("activePage", "categories"); %>
<jsp:include page="sidebar.jsp" />

    <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 1.5rem;">
        <p style="color: #64748b;">Manage service categories to organize your offerings.</p>
        <a href="${pageContext.request.contextPath}/admin/categories?action=new" class="btn btn-primary">+ Add New Category</a>
    </div>

    <div class="alert alert-success" style="display: ${param.msg == 'added' ? 'block' : 'none'}">Category added successfully!</div>
    <div class="alert alert-success" style="display: ${param.msg == 'updated' ? 'block' : 'none'}">Category updated successfully!</div>
    <div class="alert alert-success" style="display: ${param.msg == 'deleted' ? 'block' : 'none'}">Category deleted successfully!</div>

    <div class="admin-card">
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Category Name</th>
                    <th>Description</th>
                    <th style="text-align: center;">Image</th>
                    <th style="text-align: right;">Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="cat" items="${categories}">
                    <tr>
                        <td style="font-weight: 600;">#${cat.id}</td>
                        <td style="font-weight: 700; color: #0f172a;">${cat.name}</td>
                        <td style="font-size: 0.85rem; color: #64748b; max-width: 400px;">${cat.description}</td>
                        <td style="text-align: center;">
                            <c:if test="${not empty cat.imagePath}">
                                <img src="${pageContext.request.contextPath}/${cat.imagePath}" 
                                     alt="${cat.name}" 
                                     style="width: 60px; height: 60px; object-fit: cover; border-radius: 8px; cursor: pointer;"
                                     onclick="window.open('${pageContext.request.contextPath}/${cat.imagePath}', '_blank')"
                                     title="Click to view full image">
                            </c:if>
                            <c:if test="${empty cat.imagePath}">
                                <span style="color: #94a3b8; font-size: 0.75rem;">No image</span>
                            </c:if>
                        </td>
                        <td style="text-align: right;">
                            <a href="${pageContext.request.contextPath}/admin/categories?action=edit&id=${cat.id}" class="btn btn-secondary" style="padding: 0.4rem 1rem;">Edit</a>
                            <a href="${pageContext.request.contextPath}/admin/categories?action=delete&id=${cat.id}" 
                               onclick="return confirm('Are you sure? All services in this category will be affected.')" class="btn btn-danger" style="padding: 0.4rem 1rem;">Delete</a>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty categories}">
                    <tr><td colspan="5" style="padding: 3rem; text-align: center; color: #94a3b8;">No categories found.</td></tr>
                </c:if>
            </tbody>
        </table>
    </div>

<jsp:include page="admin-footer.jsp" />
