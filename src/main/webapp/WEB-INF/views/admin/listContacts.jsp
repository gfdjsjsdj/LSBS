<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<% request.setAttribute("activePage", "messages"); %>
<jsp:include page="sidebar.jsp" />

    <p style="color: #64748b; margin-bottom: 1.5rem;">Messages received via the contact form.</p>

    <div class="alert alert-success" style="display: ${not empty param.msg ? 'block' : 'none'}">Message has been deleted successfully.</div>

    <div style="display: grid; gap: 1.5rem;">
        <c:forEach var="contact" items="${contacts}">
            <div class="admin-card" style="padding: 1.8rem; border-left: 4px solid #3b82f6;">
                <div style="display: flex; justify-content: space-between; align-items: flex-start; margin-bottom: 1rem;">
                    <div>
                        <h4 style="color: #0f172a; margin-bottom: 0.25rem;">${contact.subject}</h4>
                        <div style="font-size: 0.85rem; color: #94a3b8;">
                            From: <strong style="color: #475569;">${contact.name}</strong> (${contact.email}) | ${contact.createdAt}
                        </div>
                    </div>
                    <a href="${pageContext.request.contextPath}/admin/contacts?action=delete&id=${contact.id}" 
                       onclick="return confirm('Delete this message?')"
                       class="btn btn-danger" style="padding: 0.4rem 1rem; font-size: 0.8rem;">Remove</a>
                </div>
                <div style="padding: 1rem; background: #f8fafc; border-radius: 10px; color: #334155; font-size: 0.95rem; line-height: 1.6;">
                    ${contact.message}
                </div>
            </div>
        </c:forEach>

        <c:if test="${empty contacts}">
            <div class="admin-card" style="padding: 4rem; text-align: center; color: #94a3b8;">
                <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor" style="width: 48px; height: 48px; color: #cbd5e1; margin: 0 auto 1rem; display: block;">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="1.5" d="M3 8l7.89 5.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"/>
                </svg>
                <p style="font-size: 1.1rem;">No messages yet.</p>
                <p style="font-size: 0.9rem; opacity: 0.7; margin-top: 0.5rem;">Messages from the contact form will appear here.</p>
            </div>
        </c:if>
    </div>

<jsp:include page="admin-footer.jsp" />
