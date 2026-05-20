<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<% request.setAttribute("activePage", "dashboard"); %>
<jsp:include page="sidebar.jsp" />

<style>
    .stats-grid { display: grid; grid-template-columns: repeat(4, 1fr); gap: 1.5rem; margin-bottom: 2rem; }
    .stat-card {
        background: white; border-radius: 16px; padding: 1.5rem; box-shadow: 0 1px 3px rgba(0,0,0,0.06);
        display: flex; align-items: center; gap: 1.2rem; transition: transform 0.2s, box-shadow 0.2s;
    }
    .stat-card:hover { transform: translateY(-4px); box-shadow: 0 10px 25px rgba(0,0,0,0.08); }
    .stat-icon {
        width: 52px; height: 52px; border-radius: 14px; display: flex; align-items: center; justify-content: center;
    }
    .stat-icon svg { width: 26px; height: 26px; }
    .stat-info .stat-label { font-size: 0.8rem; color: #64748b; font-weight: 600; text-transform: uppercase; letter-spacing: 0.5px; }
    .stat-info .stat-value { font-size: 1.8rem; font-weight: 800; color: #0f172a; margin-top: 2px; }
    .charts-grid { display: grid; grid-template-columns: 1.5fr 1fr; gap: 1.5rem; margin-bottom: 2rem; }
    .chart-card { background: white; border-radius: 16px; padding: 1.5rem; box-shadow: 0 1px 3px rgba(0,0,0,0.06); }
    .chart-card h3 { font-size: 1.1rem; color: #0f172a; margin-bottom: 1.2rem; font-weight: 700; }
    .actions-grid { display: grid; grid-template-columns: repeat(4, 1fr); gap: 1.5rem; }
    .action-card {
        background: white; border-radius: 16px; padding: 1.8rem 1.5rem; text-align: center;
        text-decoration: none; color: #1e293b; box-shadow: 0 1px 3px rgba(0,0,0,0.06);
        transition: transform 0.2s, box-shadow 0.2s; border-top: 4px solid transparent;
    }
    .action-card:hover { transform: translateY(-6px); box-shadow: 0 12px 25px rgba(0,0,0,0.1); }
    .action-card.svc { border-top-color: #3b82f6; }
    .action-card.bkg { border-top-color: #10b981; }
    .action-card.usr { border-top-color: #8b5cf6; }
    .action-card.msg { border-top-color: #f59e0b; }
    .action-card svg { width: 40px; height: 40px; margin: 0 auto 1rem; display: block; }
    .action-card h4 { font-size: 1rem; margin-bottom: 0.3rem; }
    .action-card p { font-size: 0.8rem; color: #64748b; }
    .action-card .badge { display: inline-block; background: #3b82f6; color: white; padding: 2px 10px; border-radius: 999px; font-size: 0.75rem; font-weight: 700; }
</style>

    <!-- Stat Cards -->
    <div class="stats-grid">
        <div class="stat-card">
            <div class="stat-icon" style="background: #eff6ff; color: #3b82f6;">
                <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 4.354a4 4 0 110 5.292M15 21H3v-1a6 6 0 0112 0v1zm0 0h6v-1a6 6 0 00-9-5.197M13 7a4 4 0 11-8 0 4 4 0 018 0z"/></svg>
            </div>
            <div class="stat-info"><div class="stat-label">Total Users</div><div class="stat-value">${totalUsers}</div></div>
        </div>
        <div class="stat-card">
            <div class="stat-icon" style="background: #ecfdf5; color: #10b981;">
                <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8 7V3m8 4V3m-9 8h10M5 21h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z"/></svg>
            </div>
            <div class="stat-info"><div class="stat-label">Total Bookings</div><div class="stat-value">${totalBookings}</div></div>
        </div>
        <div class="stat-card">
            <div class="stat-icon" style="background: #f5f3ff; color: #8b5cf6;">
                <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10.325 4.317c.426-1.756 2.924-1.756 3.35 0a1.724 1.724 0 002.573 1.066c1.543-.94 3.31.826 2.37 2.37a1.724 1.724 0 001.065 2.572c1.756.426 1.756 2.924 0 3.35a1.724 1.724 0 00-1.066 2.573c.94 1.543-.826 3.31-2.37 2.37a1.724 1.724 0 00-2.572 1.065c-.426 1.756-2.924 1.756-3.35 0a1.724 1.724 0 00-2.573-1.066c-1.543.94-3.31-.826-2.37-2.37a1.724 1.724 0 00-1.065-2.572c-1.756-.426-1.756-2.924 0-3.35a1.724 1.724 0 001.066-2.573c-.94-1.543.826-3.31 2.37-2.37.996.608 2.296.07 2.572-1.065z"/><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"/></svg>
            </div>
            <div class="stat-info"><div class="stat-label">Active Services</div><div class="stat-value">${totalServices}</div></div>
        </div>
        <div class="stat-card">
            <div class="stat-icon" style="background: #fef3c7; color: #f59e0b;">
                <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8c-1.657 0-3 .895-3 2s1.343 2 3 2 3 .895 3 2-1.343 2-3 2m0-8c1.11 0 2.08.402 2.599 1M12 8V7m0 1v8m0 0v1m0-1c-1.11 0-2.08-.402-2.599-1M21 12a9 9 0 11-18 0 9 9 0 0118 0z"/></svg>
            </div>
            <div class="stat-info"><div class="stat-label">Revenue</div><div class="stat-value">$${totalRevenue}</div></div>
        </div>
    </div>

    <!-- Charts -->
    <div class="charts-grid" style="grid-template-columns: 1fr 1fr; max-width: 900px;">
        <div class="chart-card" style="padding: 1rem;">
            <h3 style="font-size: 0.95rem; margin-bottom: 0.8rem;">Services by Category</h3>
            <div style="height: 220px;">
                <canvas id="barChart"></canvas>
            </div>
        </div>
        <div class="chart-card" style="padding: 1rem;">
            <h3 style="font-size: 0.95rem; margin-bottom: 0.8rem;">Booking Status</h3>
            <div style="height: 220px;">
                <canvas id="pieChart"></canvas>
            </div>
        </div>
    </div>

    <!-- Quick Actions -->
    <h3 style="margin-bottom: 1rem; font-size: 1.1rem; font-weight: 700; color: #0f172a;">Quick Actions</h3>
    <div class="actions-grid" style="grid-template-columns: repeat(auto-fill, minmax(180px, 1fr));">
        <a href="${pageContext.request.contextPath}/admin/services" class="action-card svc">
            <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="#3b82f6"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M10.325 4.317c.426-1.756 2.924-1.756 3.35 0a1.724 1.724 0 002.573 1.066c1.543-.94 3.31.826 2.37 2.37a1.724 1.724 0 001.065 2.572c1.756.426 1.756 2.924 0 3.35a1.724 1.724 0 00-1.066 2.573c.94 1.543-.826 3.31-2.37 2.37a1.724 1.724 0 00-2.572 1.065c-.426 1.756-2.924 1.756-3.35 0a1.724 1.724 0 00-2.573-1.066c-1.543.94-3.31-.826-2.37-2.37a1.724 1.724 0 00-1.065-2.572c-1.756-.426-1.756-2.924 0-3.35a1.724 1.724 0 001.066-2.573c-.94-1.543.826-3.31 2.37-2.37.996.608 2.296.07 2.572-1.065z"/><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"/></svg>
            <h4>Services</h4><p>Manage catalog</p>
        </a>
        <a href="${pageContext.request.contextPath}/admin/bookings" class="action-card bkg">
            <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="#10b981"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M8 7V3m8 4V3m-9 8h10M5 21h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v12a2 2 0 002 2z"/></svg>
            <h4>Bookings</h4><p>Approve & update</p>
        </a>
        <a href="${pageContext.request.contextPath}/admin/users" class="action-card usr">
            <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="#8b5cf6"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 4.354a4 4 0 110 5.292M15 21H3v-1a6 6 0 0112 0v1zm0 0h6v-1a6 6 0 00-9-5.197M13 7a4 4 0 11-8 0 4 4 0 018 0z"/></svg>
            <h4>Users</h4><p>Manage accounts</p>
        </a>
        <a href="${pageContext.request.contextPath}/admin/contacts" class="action-card msg">
            <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="#f59e0b"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M3 8l7.89 5.26a2 2 0 002.22 0L21 8M5 19h14a2 2 0 002-2V7a2 2 0 00-2-2H5a2 2 0 00-2 2v10a2 2 0 002 2z"/></svg>
            <h4>Messages</h4><p><span class="badge">${totalMessages}</span> Inquiries</p>
        </a>
        <a href="${pageContext.request.contextPath}/logout" class="action-card logout-action" style="border-top-color: #ef4444;">
            <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="#ef4444"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 16l4-4m0 0l-4-4m4 4H7m6 4v1a3 3 0 01-3 3H6a3 3 0 01-3-3V7a3 3 0 013-3h4a3 3 0 013 3v1"/></svg>
            <h4>Logout</h4><p>End session</p>
        </a>
    </div>

<script>
window.addEventListener('load', function() {
    // Bar Chart - Services by Category
    var barCtx = document.getElementById('barChart');
    if (barCtx) {
        var labels = [${catNames}];
        var data = [${catCounts}];
        
        if (labels.length === 0) {
            barCtx.parentElement.innerHTML += '<div style="height:220px; display:flex; align-items:center; justify-content:center; color:#64748b; font-size:0.8rem;">No category data</div>';
            barCtx.style.display = 'none';
        } else {
            new Chart(barCtx.getContext('2d'), {
                type: 'bar',
                data: {
                    labels: labels,
                    datasets: [{
                        label: 'Services',
                        data: data,
                        backgroundColor: ['#3b82f6', '#10b981', '#8b5cf6', '#f59e0b', '#ef4444', '#ec4899'],
                        borderRadius: 6, barPercentage: 0.5
                    }]
                },
                options: {
                    responsive: true, maintainAspectRatio: false,
                    plugins: { legend: { display: false } },
                    scales: {
                        y: { beginAtZero: true, ticks: { stepSize: 1, font: { family: 'Inter', size: 10 } }, grid: { color: '#f1f5f9' } },
                        x: { ticks: { font: { family: 'Inter', weight: '600', size: 10 } }, grid: { display: false } }
                    }
                }
            });
        }
    }

    // Doughnut Chart - Booking Status
    var pieCtx = document.getElementById('pieChart');
    if (pieCtx) {
        var bData = [${pendingBookings}, ${approvedBookings}, ${completedBookings}, ${cancelledBookings}];
        var totalB = bData.reduce((a, b) => a + b, 0);
        
        if (totalB === 0) {
            pieCtx.parentElement.innerHTML += '<div style="height:220px; display:flex; align-items:center; justify-content:center; color:#64748b; font-size:0.8rem;">No booking data</div>';
            pieCtx.style.display = 'none';
        } else {
            new Chart(pieCtx.getContext('2d'), {
                type: 'doughnut',
                data: {
                    labels: ['Pending', 'Approved', 'Completed', 'Cancelled'],
                    datasets: [{
                        data: bData,
                        backgroundColor: ['#f59e0b', '#3b82f6', '#10b981', '#ef4444'],
                        borderWidth: 0, hoverOffset: 6
                    }]
                },
                options: {
                    responsive: true, maintainAspectRatio: false, cutout: '70%',
                    plugins: {
                        legend: { position: 'bottom', labels: { padding: 12, font: { family: 'Inter', size: 10 }, usePointStyle: true, pointStyle: 'circle' } }
                    }
                }
            });
        }
    }
});
</script>

<jsp:include page="admin-footer.jsp" />
