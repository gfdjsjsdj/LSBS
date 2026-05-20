<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<% request.setAttribute("activePage", "bookings"); %>
<jsp:include page="sidebar.jsp" />

    <p style="color: #64748b; margin-bottom: 1.5rem;">Manage and process service requests from all users.</p>

    <div class="alert alert-success" style="display: ${param.msg == 'status_updated' ? 'block' : 'none'}">Booking status updated successfully!</div>

    <div class="admin-card">
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Customer</th>
                    <th>Service</th>
                    <th>Schedule</th>
                    <th>Status</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="b" items="${bookings}">
                    <tr>
                        <td style="font-weight: 600;">#${b.id}</td>
                        <td>
                            <div style="font-weight: 600; color: #0f172a;">${b.userName}</div>
                            <div style="font-size: 0.8rem; color: #94a3b8;">User ID: ${b.userId}</div>
                        </td>
                        <td>
                            <div style="font-weight: 600; color: #0f172a;">${b.serviceName}</div>
                            <div style="font-size: 0.8rem; color: #94a3b8;">$${b.totalPrice}</div>
                        </td>
                        <td>
                            <div style="color: #0f172a;">${b.bookingDate}</div>
                            <div style="font-size: 0.85rem; color: #94a3b8;">${b.bookingTime}</div>
                        </td>
                        <td>
                            <c:set var="statusBg" value="#f1f5f9" /><c:set var="statusTxt" value="#64748b" />
                            <c:if test="${b.status == 'PENDING'}"><c:set var="statusBg" value="#fef3c7" /><c:set var="statusTxt" value="#92400e" /></c:if>
                            <c:if test="${b.status == 'APPROVED'}"><c:set var="statusBg" value="#dbeafe" /><c:set var="statusTxt" value="#1e40af" /></c:if>
                            <c:if test="${b.status == 'COMPLETED'}"><c:set var="statusBg" value="#d1fae5" /><c:set var="statusTxt" value="#065f46" /></c:if>
                            <c:if test="${b.status == 'CANCELLED'}"><c:set var="statusBg" value="#fee2e2" /><c:set var="statusTxt" value="#991b1b" /></c:if>
                            <span class="status-badge" style="background: ${statusBg}; color: ${statusTxt};">${b.status}</span>
                        </td>
                        <td>
                            <form action="${pageContext.request.contextPath}/admin/bookings" method="GET" style="display: flex; gap: 0.5rem;">
                                <input type="hidden" name="action" value="updateStatus">
                                <input type="hidden" name="id" value="${b.id}">
                                <select name="status" class="form-control" style="padding: 0.3rem 0.6rem; font-size: 0.8rem; width: auto;" onchange="this.form.submit()">
                                    <option value="PENDING" ${b.status == 'PENDING' ? 'selected' : ''}>Pending</option>
                                    <option value="APPROVED" ${b.status == 'APPROVED' ? 'selected' : ''}>Approve</option>
                                    <option value="COMPLETED" ${b.status == 'COMPLETED' ? 'selected' : ''}>Complete</option>
                                    <option value="CANCELLED" ${b.status == 'CANCELLED' ? 'selected' : ''}>Cancel</option>
                                </select>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty bookings}">
                    <tr><td colspan="6" style="padding: 3rem; text-align: center; color: #94a3b8;">No bookings found.</td></tr>
                </c:if>
            </tbody>
        </table>
    </div>

<jsp:include page="admin-footer.jsp" />
