<jsp:include page="../common/header.jsp" />
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div class="auth-container">
    <h2 style="margin-bottom: 0.5rem; color: var(--dark);">Welcome Back</h2>
    <p style="margin-bottom: 2rem; color: var(--secondary); font-size: 0.9rem;">Please enter your details to sign in.</p>

    <c:if test="${not empty param.msg && param.msg == 'logged_out'}">
        <div class="alert alert-success">You have been logged out successfully.</div>
    </c:if>
    <c:if test="${not empty successMsg}">
        <div class="alert alert-success">${successMsg}</div>
        <% session.removeAttribute("successMsg"); %>
    </c:if>
    <c:if test="${not empty errorMsg}">
        <div class="alert alert-error">${errorMsg}</div>
    </c:if>
    <c:if test="${not empty param.error && param.error == 'unauthorized'}">
        <div class="alert alert-error">You don't have permission to access that page.</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/login" method="POST">
        <div class="form-group">
            <label for="email">Email Address</label>
            <input type="email" id="email" name="email" class="form-control" placeholder="name@example.com" required>
        </div>

        <div class="form-group">
            <label for="password">Password</label>
            <input type="password" id="password" name="password" class="form-control" placeholder="••••••••" required>
        </div>

        <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 1.5rem;">
            <label style="display: flex; align-items: center; gap: 0.5rem; font-size: 0.85rem; cursor: pointer;">
                <input type="checkbox" name="rememberMe"> Remember me for 7 days
            </label>
            <a href="#" style="font-size: 0.85rem; color: var(--primary); text-decoration: none;">Forgot password?</a>
        </div>

        <button type="submit" class="btn btn-primary" style="width: 100%; padding: 0.8rem;">Login</button>
    </form>

    <p style="margin-top: 1.5rem; text-align: center; font-size: 0.9rem;">
        Don't have an account? <a href="${pageContext.request.contextPath}/register" style="color: var(--primary); font-weight: 600; text-decoration: none;">Register for free</a>
    </p>
</div>

<jsp:include page="../common/footer.jsp" />

