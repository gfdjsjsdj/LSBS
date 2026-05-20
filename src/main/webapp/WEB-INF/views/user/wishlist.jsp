<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="../common/header.jsp" />

<div style="padding: 3rem 5%;">
    <div style="margin-bottom: 2.5rem; display: flex; justify-content: space-between; align-items: center;">
        <div>
            <h1 style="color: var(--dark);">My Wishlist</h1>
            <p style="color: var(--secondary);">Services you've saved for later.</p>
        </div>
        <a href="${pageContext.request.contextPath}/services" class="btn" style="background: #f1f5f9; color: var(--dark); font-weight: 600;">Browse More Services</a>
    </div>

    <div style="background: var(--white); border-radius: var(--radius); box-shadow: var(--shadow); overflow: hidden;">
        <table style="width: 100%; border-collapse: collapse; text-align: left;">
            <thead style="background: #f1f5f9; border-bottom: 1px solid #e2e8f0;">
                <tr>
                    <th style="padding: 1.2rem;">Service</th>
                    <th style="padding: 1.2rem;">Category</th>
                    <th style="padding: 1.2rem;">Price</th>
                    <th style="padding: 1.2rem;">Date Added</th>
                    <th style="padding: 1.2rem;">Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="item" items="${wishlist}">
                    <tr style="border-bottom: 1px solid #f1f5f9;">
                        <td style="padding: 1.2rem;">
                            <div style="font-weight: 700; color: var(--dark);">${item.serviceName}</div>
                        </td>
                        <td style="padding: 1.2rem;">
                            <span style="font-size: 0.85rem; color: var(--secondary);">${item.categoryName}</span>
                        </td>
                        <td style="padding: 1.2rem;">
                            <div style="font-weight: 800; color: var(--primary);">$${item.servicePrice}</div>
                        </td>
                        <td style="padding: 1.2rem; font-size: 0.85rem; color: var(--secondary);">
                            ${item.addedAt}
                        </td>
                        <td style="padding: 1.2rem;">
                            <div style="display: flex; gap: 1rem;">
                                <a href="${pageContext.request.contextPath}/book?id=${item.serviceId}" class="btn btn-primary" style="padding: 0.4rem 1rem; font-size: 0.8rem;">Book Now</a>
                                <a href="${pageContext.request.contextPath}/wishlist?action=remove&id=${item.serviceId}" 
                                   style="color: var(--danger); text-decoration: none; font-size: 0.85rem; font-weight: 600;">Remove</a>
                            </div>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty wishlist}">
                    <tr>
                        <td colspan="5" style="padding: 5rem 2rem; text-align: center; color: var(--secondary);">
                            <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor" style="width: 48px; height: 48px; color: #cbd5e1; margin-bottom: 1rem;">
                                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="1.5" d="M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z" />
                            </svg>
                            <p style="font-size: 1.1rem; margin-bottom: 0;">Your wishlist is currently empty.</p>
                            <p style="font-size: 0.9rem; opacity: 0.8; margin-top: 0.5rem;">Save your favorite services here to book them later.</p>
                        </td>
                    </tr>
                </c:if>
            </tbody>
        </table>
    </div>
</div>

<jsp:include page="../common/footer.jsp" />

