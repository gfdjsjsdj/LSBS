<jsp:include page="header.jsp" />

<div style="text-align: center; padding: 6rem 5%;">
    <div style="font-size: 5rem; margin-bottom: 1rem;">⚠️</div>
    <h1 style="font-size: 2.5rem; color: var(--dark); margin-bottom: 1rem;">Oops! Something went wrong.</h1>
    <p style="color: var(--secondary); max-width: 500px; margin: 0 auto 2rem;">
        The page you are looking for might have been moved or doesn't exist, or there was a server-side error.
    </p>
    <a href="${pageContext.request.contextPath}/" class="btn btn-primary" style="padding: 1rem 2.5rem;">Return to Homepage</a>
</div>

<jsp:include page="footer.jsp" />
