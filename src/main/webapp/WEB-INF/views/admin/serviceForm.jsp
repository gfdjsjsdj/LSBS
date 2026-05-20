<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<% request.setAttribute("activePage", "services"); %>
<jsp:include page="sidebar.jsp" />

    <a href="${pageContext.request.contextPath}/admin/services" style="color: #64748b; text-decoration: none; font-size: 0.9rem;">&larr; Back to List</a>

    <div style="max-width: 700px; margin-top: 1.5rem;">
        <div class="admin-card" style="padding: 2.5rem;">
            <form action="${pageContext.request.contextPath}/admin/services" method="POST" enctype="multipart/form-data">
                <input type="hidden" name="action" value="${not empty service ? 'update' : 'insert'}">
                <c:if test="${not empty service}">
                    <input type="hidden" name="id" value="${service.id}">
                </c:if>

                <div class="form-group">
                    <label for="name">Service Name *</label>
                    <input type="text" id="name" name="name" class="form-control" 
                           value="${service.name}" placeholder="e.g. Deep Home Cleaning" required>
                </div>

                <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 1.5rem;">
                    <div class="form-group">
                        <label for="categoryId">Category *</label>
                        <select id="categoryId" name="categoryId" class="form-control" required>
                            <option value="">Select Category</option>
                            <c:forEach var="cat" items="${categories}">
                                <option value="${cat.id}" ${service.categoryId == cat.id ? 'selected' : ''}>${cat.name}</option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="form-group">
                        <label for="price">Price ($) *</label>
                        <input type="number" id="price" name="price" class="form-control" step="0.01"
                               value="${service.price}" placeholder="0.00" required>
                    </div>
                </div>

                <div class="form-group">
                    <label for="description">Detailed Description</label>
                    <textarea id="description" name="description" class="form-control" rows="5" 
                              placeholder="Describe the service details, what's included, etc.">${service.description}</textarea>
                </div>

                <div class="form-group">
                    <label for="image">Upload Service Image</label>
                    <input type="file" id="image" name="image" class="form-control" 
                           accept=".jpg,.jpeg,.png,.gif,.webp,image/*">
                    <p style="font-size: 0.75rem; color: #94a3b8; margin-top: 0.4rem;">
                        Choose a JPG, PNG, GIF, or WebP image (max 5MB)
                    </p>
                </div>

                <c:if test="${not empty service && not empty service.imagePath}">
                    <div class="form-group">
                        <p style="font-size: 0.85rem; color: #64748b;">
                            <strong>Current Image:</strong> 
                            <a href="${pageContext.request.contextPath}/${service.imagePath}" target="_blank" style="color: #0ea5e9;">
                                View Image
                            </a>
                        </p>
                    </div>
                </c:if>

                <div style="margin-top: 2rem; display: flex; gap: 1rem;">
                    <button type="submit" class="btn btn-primary" style="padding: 0.8rem 2rem;">
                        ${not empty service ? 'Update Service' : 'Save Service'}
                    </button>
                    <a href="${pageContext.request.contextPath}/admin/services" class="btn btn-secondary" style="padding: 0.8rem 2rem;">Cancel</a>
                </div>
            </form>
        </div>
    </div>

<jsp:include page="admin-footer.jsp" />
