<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="../common/header.jsp" />

<div style="padding: 3rem 5%;">
    <div style="margin-bottom: 3rem;">
        <h1 style="color: var(--dark);">Welcome, ${sessionScope.user.fullName}!</h1>
        <p style="color: var(--secondary);">Track your bookings and manage your account here.</p>
    </div>

    <div class="alert alert-success" style="max-width: 600px; display: ${not empty successMsg ? 'block' : 'none'}">${SuccessMsg}</div>
    <% if (session.getAttribute("successMsg") != null) session.removeAttribute("successMsg"); %>

    <div style="display: grid; grid-template-columns: 300px 1fr; gap: 2rem;">
        /// INFO card for profile
        <div style="background: var(--white); padding: 2rem; border-radius: var(--radius); box-shadow: var(--shadow); height: fit-content;">
            <div style="width: 80px; height: 80px; background: var(--primary); color: white; border-radius: 50%; display: flex; align-items: center; justify-content: center; font-size: 2rem; font-weight: 700; margin-bottom: 1.5rem;">
                ${sessionScope.user.fullName.substring(0, 1)}
            </div>
            <h3 style="margin-bottom: 1rem;">Profile Details</h3>
            <div style="display: flex; flex-direction: column; gap: 0.8rem; font-size: 0.9rem;">
                <div>
                    <span style="color: var(--secondary); display: block;">Email</span>
                    <strong>${sessionScope.user.email}
                    </strong>
                </div>
                <div>
                    <span style="color: var(--secondary); display: block;">Phone</span>
                    <strong>${sessionScope.user.phone}
                    </strong>
                </div>
                <div>
                    <span style="color: var(--secondary); display: block;">Address</span>
                    <strong>${not empty sessionScope.user.address ? sessionScope.user.address : 'Not set'}
                    </strong>
                </div>
            </div>
            <a href="${pageContext.request.contextPath}/user/profile" class="btn" style="width: 100%; margin-top: 2rem; background: #f1f5f9; color: var(--dark); text-align: center;">Edit Profile</a>
        </div>

        /// History for booking
        <div style="background: var(--white); padding: 2rem; border-radius: var(--radius); box-shadow: var(--shadow);">
            <h3 style="margin-bottom: 1.5rem;">Past Bookings</h3> //

            <c:choose>
                <c:when test="${not empty bookings}">
                    <div style="display: flex; flex-direction: column; gap: 1rem;">
                        <c:forEach var="b" items="${bookings}">
                            <div style="border: 1px solid #f1f5f9; padding: 1.5rem; border-radius: var(--radius); display: flex; justify-content: space-between; align-items: center;">
                                <div>
                                    <div style="font-weight: 700; font-size: 1.1rem; margin-bottom: 0.25rem;">${b.serviceName}</div>
                                    <div style="font-size: 0.85rem; color: var(--secondary);">
                                        Scheduled for: <strong>${b.bookingDate} at ${b.bookingTime}</strong>
                                    </div>
                                    <div style="margin-top: 0.5rem; font-size: 0.8rem; font-style: italic; color: #64748b;">
                                        Total: $${b.totalPrice}
                                    </div> ///
                                </div>
                                <div style="text-align: right;">
                                    <c:set var="statusColor" value="#94a3b8" />
                                    <c:if test="${b.status == 'PENDING'}"><c:set var="statusColor" value="#eab308" /></c:if>
                                    <c:if test="${b.status == 'APPROVED'}"><c:set var="statusColor" value="#3b82f6" /></c:if>
                                    <c:if test="${b.status == 'COMPLETED'}"><c:set var="statusColor" value="#10b981" /></c:if>
                                    <c:if test="${b.status == 'CANCELLED'}"><c:set var="statusColor" value="#ef4444" /></c:if>

                                    <div style="display: flex; flex-direction: column; align-items: flex-end; gap: 0.5rem;">
                                        <span style="display: inline-block; padding: 0.4rem 1rem; border-radius: 999px; background: ${statusColor}15; color: ${statusColor}; font-size: 0.75rem; font-weight: 700; text-transform: uppercase;">
                                            ${b.status}
                                        </span>
                                        <c:if test="${b.status == 'PENDING'}">
                                            <a href="${pageContext.request.contextPath}/dashboard?action=cancel&id=${b.id}"
                                               onclick="return confirm('Are you sure you want to cancel this booking?');"
                                               style="color: #ef4444; font-size: 0.8rem; text-decoration: none; font-weight: 600;">Cancel Booking</a>
                                        </c:if>
                                    </div>
                                </div>
                            </div>
                        </c:forEach>
                    </div>
                </c:when>
                <c:otherwise>
                    <div style="text-align: center; padding: 3rem; color: var(--secondary);">
                        <p>You haven't placed any bookings yet.</p>
                        <a href="${pageContext.request.contextPath}/services" style="color: var(--primary); font-weight: 600; text-decoration: none; display: block; margin-top: 1rem;">Browse Services &rarr;</a>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</div>

<jsp:include page="../common/footer.jsp" />
