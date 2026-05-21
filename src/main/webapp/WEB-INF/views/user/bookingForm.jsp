<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="../common/header.jsp" />
<style>
    .booking-container { max-width: 900px; margin: 3rem auto; padding: 0 1rem; display: grid; grid-template-columns: 1fr 1.5fr; gap: 2rem; }
    @media (max-width: 768px) { .booking-container { grid-template-columns: 1fr; } }
</style>

<div class="booking-container">
    ///Service Summary
    <div style="background: var(--white); padding: 2rem; border-radius: var(--radius); box-shadow: var(--shadow); height: fit-content;">
        <h2 style="margin-bottom: 1.5rem; font-size: 1.25rem;">Booking Summary</h2>
        <div style="display: flex; flex-direction: column; gap: 1rem;">
            <div>
                <div style="font-size: 0.8rem; color: var(--secondary); text-transform: uppercase;">Service</div>
                <div style="font-weight: 700; font-size: 1.1rem; color: var(--dark);">${service.name}</div>
            </div>
            <div>
                <div style="font-size: 0.8rem; color: var(--secondary); text-transform: uppercase;">Category</div>
                <div style="font-weight: 600;">${service.categoryName}</div>
            </div>
            <div style="padding-top: 1rem; border-top: 1px solid #f1f5f9; display: flex; justify-content: space-between; align-items: center;">
                <div style="font-size: 0.9rem; font-weight: 600;">Total Price</div>
                <div style="font-size: 1.5rem; font-weight: 800; color: var(--primary);">$${service.price}</div>
            </div>
        </div>
    </div>

    /// Booking Form
    <div style="background: var(--white); padding: 2.5rem; border-radius: var(--radius); box-shadow: var(--shadow);">
        <h2 style="margin-bottom: 2rem;">Schedule Your Service</h2>

        <div class="alert alert-error" style="display: ${not empty errorMsg ? 'block' : 'none'}">${errorMsg}</div>

        <form action="${pageContext.request.contextPath}/book" method="POST">
            <input type="hidden" name="serviceId" value="${service.id}">

            <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 1.5rem;">
                <div class="form-group">
                    <label for="date">Preferred Date *</label>
                    <input type="date" id="date" name="date" class="form-control" required min="${minDate}">
                </div>
                <div class="form-group">
                    <label for="time">Preferred Time *</label>
                    <input type="time" id="time" name="time" class="form-control" required>
                </div>
            </div>

            <div class="form-group">
                <label for="notes">Any special Notes (Optional)
                </label>
                <textarea id="notes" name="notes" class="form-control" rows="4"
                          placeholder="e.g. Please bring extra cleaning supplies or specific instructions.">
                    </textarea>
            </div>

            <div style="margin-top: 2rem;">
                <button type="submit" class="btn btn-primary" style="width: 100%; padding: 1rem; font-size: 1rem;">Confirm & Book Now</button>
                <p style="text-align: center; margin-top: 1rem; font-size: 0.85rem; color: var(--secondary);">
                    You dont have to pay until the service is completed.
                </p>
            </div>
        </form>
    </div>
</div>

<jsp:include page="../common/footer.jsp" />

