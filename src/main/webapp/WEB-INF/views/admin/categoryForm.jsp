<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<% request.setAttribute("activePage", "categories"); %>
<jsp:include page="sidebar.jsp" />

    <a href="${pageContext.request.contextPath}/admin/categories" style="color: #64748b; text-decoration: none; font-size: 0.9rem;">&larr; Back to List</a>

    <div style="max-width: 600px; margin-top: 1.5rem;">
        <div class="admin-card" style="padding: 2.5rem;">
            <form action="${pageContext.request.contextPath}/admin/categories" method="POST" enctype="multipart/form-data">
                <input type="hidden" name="action" value="${not empty category ? 'update' : 'insert'}">
                <c:if test="${not empty category}">
                    <input type="hidden" name="id" value="${category.id}">
                </c:if>

                <div class="form-group">
                    <label for="name">Category Name *</label>
                    <input type="text" id="name" name="name" class="form-control" 
                           value="${category.name}" placeholder="e.g. Plumbing" required>
                </div>

                <div class="form-group">
                    <label for="description">Description</label>
                    <textarea id="description" name="description" class="form-control" rows="4" 
                              placeholder="Brief description of the category">${category.description}</textarea>
                </div>

                <div class="form-group">
                    <label for="image">Upload Category Icon/Image</label>
                    <input type="file" id="image" name="image" class="form-control" 
                           accept=".jpg,.jpeg,.png,.gif,.webp,image/*">
                    <p style="font-size: 0.75rem; color: #94a3b8; margin-top: 0.4rem;">
                        Choose a JPG, PNG, GIF, or WebP image (max 5MB)
                    </p>
                </div>

                <c:if test="${not empty category && not empty category.imagePath}">
                    <div class="form-group">
                        <p style="font-size: 0.85rem; color: #64748b;">
                            <strong>Current Image:</strong> 
                            <a href="${pageContext.request.contextPath}/${category.imagePath}" target="_blank" style="color: #0ea5e9;">
                                View Image
                            </a>
                        </p>
                    </div>
                </c:if>

                <div style="margin-top: 2rem; display: flex; gap: 1rem;">
                    <button type="submit" class="btn btn-primary" style="padding: 0.8rem 2rem;">
                        ${not empty category ? 'Update Category' : 'Create Category'}
                    </button>
                    <a href="${pageContext.request.contextPath}/admin/categories" class="btn btn-secondary" style="padding: 0.8rem 2rem;">Cancel</a>
                </div>
            </form>
        </div>
    </div>

<jsp:include page="admin-footer.jsp" />
