<jsp:include page="../common/header.jsp" />
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div class="auth-container">
    <h2 style="margin-bottom: 0.5rem; color: var(--dark);">Create an Account</h2>
    <p style="margin-bottom: 2rem; color: var(--secondary); font-size: 0.9rem;">Join LSBS to book local services easily.</p>

    <c:if test="${not empty errorMsg}">
        <div class="alert alert-error">${errorMsg}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/register" method="POST">
        <div class="form-group">
            <label for="fullName">Full Name *</label>
            <input type="text" id="fullName" name="fullName" class="form-control" placeholder="Enter your full name" required minlength="2">
            <small style="color: var(--secondary); font-size: 0.75rem;">At least 2 characters</small>
        </div>
        
        <div class="form-group">
            <label for="email">Email Address *</label>
            <input type="email" id="email" name="email" class="form-control" placeholder="name@example.com" required>
            <small style="color: var(--secondary); font-size: 0.75rem;">Valid email format required</small>
        </div>

        <div       type="tel"
                    id="phone"
                    name="phone"
                    required
                    pattern="[0-9]{10,15}" placeholder="e.g. 98XXXXXXXX" required pattern="[0-9]{10,15}">
            <small style="color: var(--secondary); font-size: 0.75rem;">10-15 digits only</small>
        </div>

        <div class="form-group">
            <label for="password">Password *</label>
            <input type="password" id="password" name="password" class="form-control" placeholder="Create a strong password" required minlength="8">
            <small style="color: var(--secondary); font-size: 0.75rem;">
                Password must contain:
                <ul style="margin: 0.5rem 0 0 1.5rem; font-size: 0.75rem;">
                    <li>At least 8 characters</li>
                    <li>1 uppercase letter (A-Z)</li>
                    <li>1 lowercase letter (a-z)</li>
                    <li>1 digit (0-9)</li>
                    <li>1 special character (!@#$%^&*)</li>
                </ul>
            </small>
        </div>

        <div class="form-group">
            <label for="address">Address</label>
            <textarea id="address" name="address" class="form-control" rows="3" placeholder="Enter your home address"></textarea>
        </div>

        <button type="submit" class="btn btn-primary" style="width: 100%; padding: 0.8rem; margin-top: 1rem;">Register Now</button>
    </form>

    <p style="margin-top: 1.5rem; text-align: center; font-size: 0.9rem;">
        Already have an account? <a href="${pageContext.request.contextPath}/login" style="color: var(--primary); font-weight: 600; text-decoration: none;">Login here</a>
    </p>
</div>

<jsp:include page="../common/footer.jsp" />

