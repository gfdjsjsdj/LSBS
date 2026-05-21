<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<jsp:include page="../common/header.jsp" />
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div style="padding: 2rem 5%;">
    <div style="max-width: 800px; margin: 0 auto;">
        <div style="margin-bottom: 2rem;">
            <h1 style="color: var(--dark);">Account Settings</h1>
            <p style="color: var(--secondary);">Manage your personal information and contact details.</p>
        </div>

        <div style="padding: 1rem; border-radius: 5px; margin-bottom: 2rem; background: #d1fae5; color: #065f46; display: ${param.msg == 'success' ? 'block' : 'none'}">
            Profile updated successfully!
        </div>
        <div style="padding: 1rem; border-radius: 5px; margin-bottom: 2rem; background: #fee2e2; color: #991b1b; display: ${param.msg == 'error' ? 'block' : 'none'}">
            Failed to update profile. Please check your details.
        </div>

        <div style="background: var(--white); border-radius: var(--radius); box-shadow: var(--shadow); overflow: hidden;">
            <div style="padding: 2.5rem;">
                <form action="${pageContext.request.contextPath}/user/profile" method="POST">
                    <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 1.5rem; margin-bottom: 1.5rem;">
                        <div class="form-group">
                            <label style="display: block; margin-bottom: 0.5rem; font-weight: 600; color: var(--dark);">Full Name</label>
                            <input
                                    type="text"
                                    name="fullName"
                                    value="${user.fullName}"
                                    required>
                        </div>
                        <div class="form-group">
                            <label style="display: block; margin-bottom: 0.5rem; font-weight: 600; color: var(--dark);">Email Address</label>
                            <input type="email" value="${user.email}" disabled 
                                   style="width: 100%; padding: 0.75rem; border: 1px solid #e2e8f0; border-radius: 5px; background: #f8fafc; cursor: not-allowed;">
                            <small style="color: var(--secondary); font-size: 0.75rem;">Email cannot be changed.</small>
                        </div>
                    </div>

                    <div style="display: grid; grid-template-columns: 1fr; gap: 1.5rem; margin-bottom: 1.5rem;">
                        <div class="form-group">
                            <label style="display: block; margin-bottom: 0.5rem; font-weight: 600; color: var(--dark);">Phone Number</label>
                            <input
                                    type="text"
                                    name="phone"
                                    value="${user.phone}"
                                    required>
                        </div>
                        <div class="form-group">
                            <label style="display: block; margin-bottom: 0.5rem; font-weight: 600; color: var(--dark);">Current Address</label>
                            <textarea name="address"
                                      rows="3"
                                      required>
                                ${user.address}
                            </textarea>
                        </div>
                    </div>

                    <div style="display: flex; justify-content: flex-end; gap: 1rem; border-top: 1px solid #f1f5f9; padding-top: 2rem;">
                        <a href="${pageContext.request.contextPath}/user/dashboard" class="btn btn-secondary">Cancel</a>
                        <button type="submit" class="btn btn-primary" style="padding: 0.75rem 2rem;">Save Changes</button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</div>

<jsp:include page="../common/footer.jsp" />
