<jsp:include page="../common/header.jsp" />
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div style="padding: 5rem 10%; background: #f8fafc; min-height: 80vh; display: grid; grid-template-columns: 1fr 1.2fr; gap: 4rem;">
    <div>
        <h1 style="font-size: 2.5rem; color: var(--dark); margin-bottom: 1.5rem;">Get in Touch</h1>
        <p style="color: var(--secondary); margin-bottom: 3rem; font-size: 1.1rem;">Have a question about our services or need help you with a booking? Our team is here to support you.</p>
        
        <div style="display: flex; flex-direction: column; gap: 2rem;">
            <div style="display: flex; gap: 1.5rem; align-items: flex-start;">
                <div style="width: 50px; height: 50px; background: white; border-radius: 12px; display: flex; align-items: center; justify-content: center; box-shadow: var(--shadow); font-size: 1.2rem;">
                    <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor" style="width: 24px; height: 24px; color: var(--primary);">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z" />
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 11a3 3 0 11-6 0 3 3 0 016 0z" />
                    </svg>
                </div>
                <div>
                    <h4 style="margin-bottom: 0.5rem;">Office Address</h4>
                    <p style="color: var(--secondary); font-size: 0.95rem;">123 Service Lane, Tech City,<br>State 53719, Country</p>
                </div>
            </div>
            <div style="display: flex; gap: 1.5rem; align-items: flex-start;">
                <div style="width: 50px; height: 50px; background: white; border-radius: 12px; display: flex; align-items: center; justify-content: center; box-shadow: var(--shadow); font-size: 1.2rem;">
                    <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor" style="width: 24px; height: 24px; color: var(--primary);">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 8l7.89 5.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z" />
                    </svg>
                </div>
                <div>
                    <h4 style="margin-bottom: 0.5rem;">Email Us</h4>
                    <p style="color: var(--secondary); font-size: 0.95rem;">support@lsbs.com<br>info@lsbs.com</p>
                </div>
            </div>
            <div style="display: flex; gap: 1.5rem; align-items: flex-start;">
                <div style="width: 50px; height: 50px; background: white; border-radius: 12px; display: flex; align-items: center; justify-content: center; box-shadow: var(--shadow); font-size: 1.2rem;">
                    <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor" style="width: 24px; height: 24px; color: var(--primary);">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 5a2 2 0 012-2h3.28a1 1 0 01.948.684l1.498 4.493a1 1 0 01-.502 1.21l-2.257 1.13a11.042 11.042 0 005.516 5.516l1.13-2.257a1 1 0 011.21-.502l4.493 1.498a1 1 0 01.684.949V19a2 2 0 01-2 2h-1C9.716 21 3 14.284 3 6V5z" />
                    </svg>
                </div>
                <div>
                    <h4 style="margin-bottom: 0.5rem;">Call Us</h4>
                    <p style="color: var(--secondary); font-size: 0.95rem;">+1 (234) 567-890<br>Mon-Fri, 9am - 6pm</p>
                </div>
            </div>
        </div>
    </div>

    <div style="background: white; padding: 3rem; border-radius: var(--radius); box-shadow: var(--shadow);">
        <h3 style="margin-bottom: 2rem;">Send us a message</h3>

        <c:if test="${not empty successMsg}">
            <div class="alert alert-success">${SuccessMsg}</div>
        </c:if>
        <c:if test="${not empty errorMsg}">
            <div class="alert alert-error">${ErrorMsg}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/contact" method="POST">
            <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 1.5rem;">
                <div class="form-group">
                    <label for="name">Your Name</label>
                    <input type="text" id="name" name="name" class="form-control" placeholder="John Doe" required>
                </div>
                <div class="form-group">
                    <label for="email">Email Address</label>
                    <input type="email" id="email" name="email" class="form-control" placeholder="john@example.com" required>
                </div>
            </div>
            <div class="form-group">
                <label for="subject">Subject</label>
                <input type="text" id="subject" name="subject" class="form-control" placeholder="How can we help?" required>
            </div>
            <div class="form-group">
                <label for="message">Your Message</label>
                <textarea id="message" name="message" class="form-control" rows="6" placeholder="Tell us more about your inquiry..." required></textarea>
            </div>
            <button type="submit" class="btn btn-primary" style="width: 100%; padding: 1rem; margin-top: 1rem;">Send message</button>
        </form>
    </div>
</div>

<jsp:include page="../common/footer.jsp" />

