<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="../common/header.jsp" />

<div style="background: var(--primary); padding: 4rem 5%; color: var(--white); text-align: center;">
    <h1 style="font-size: 2.5rem; margin-bottom: 1rem;">Professional Local Services</h1>
    <p style="font-size: 1.1rem; opacity: 0.9; max-width: 600px; margin: 0 auto;">Book trusted professionals for your Office and home needs in just a few clicks.</p>
    
    <div style="margin-top: 2.5rem; max-width: 700px; margin-left: auto; margin-right: auto;">
        <form action="${pageContext.request.contextPath}/services" method="GET" style="display: flex; gap: 0.5rem; background: var(--white); padding: 0.5rem; border-radius: 999px;">
            <input type="text" name="search" placeholder="What service are you looking for?" 
                   style="flex: 1; border: none; padding: 0.5rem 1.5rem; outline: none; border-radius: 999px; font-size: 1rem;"
                   value="${param.search}">
            <button type="submit" class="btn btn-primary" style="border-radius: 999px; padding: 0.7rem 2rem;">Search</button>
        </form>
    </div>
</div>

<div style="padding: 3rem 5%;">
    <div style="display: flex; gap: 2rem; align-items: flex-start;">
        ///Sidebar Categories
        <div style="width: 250px; flex-shrink: 0; background: var(--white); padding: 1.5rem; border-radius: var(--radius); box-shadow: var(--shadow); position: sticky; top: 100px;">
            <h3 style="margin-bottom: 1.2rem; font-size: 1.1rem;">Categories</h3>
            <ul style="list-style: none;">
                <li style="margin-bottom: 0.5rem;">
                    <a href="${pageContext.request.contextPath}/services" 
                       style="text-decoration: none; color: ${empty param.category ? 'var(--primary)' : 'var(--secondary)'}; font-weight: ${empty param.category ? '700' : '500'};">All Services</a>
                </li>
                <c:forEach var="cat" items="${categories}">
                    <li style="margin-bottom: 0.5rem;">
                        <a href="${pageContext.request.contextPath}/services?category=${cat.id}" 
                           style="text-decoration: none; color: ${param.category == cat.id ? 'var(--primary)' : 'var(--secondary)'}; font-weight: ${param.category == cat.id ? '700' : '500'};">${cat.name}</a>
                    </li>
                </c:forEach>
            </ul>
        </div>

        <!-- Service Grid -->
        <div style="flex: 1;">
            <h2 style="margin-bottom: 1.5rem;">${not empty param.search ? 'Search Results' : (not empty param.category ? 'Category Services' : 'Available Services')}</h2>
            
            <div style="display: grid; grid-template-columns: repeat(auto-fill, minmax(300px, 1fr)); gap: 1.5rem;">
                <c:forEach var="svc" items="${services}">
                    <div style="background: var(--white); border-radius: var(--radius); box-shadow: var(--shadow); overflow: hidden; display: flex; flex-direction: column; transition: transform 0.3s;" onmouseover="this.style.transform='translateY(-5px)'" onmouseout="this.style.transform='translateY(0)'">
                        <div style="height: 180px; background: #e2e8f0; display: flex; align-items: center; justify-content: center; overflow: hidden;">
                            <c:choose>
                                <c:when test="${not empty svc.imagePath}">
                                    <img src="${svc.imagePath}" alt="${svc.name}" style="width: 100%; height: 100%; object-fit: cover;">
                                </c:when>
                                <c:otherwise>
                                    <span style="color: var(--secondary); font-weight: 600;"> Image not Available</span>
                                </c:otherwise>
                            </c:choose>
                        </div>
                        <div style="padding: 1.5rem; flex: 1; display: flex; flex-direction: column;">
                            <div style="font-size: 0.75rem; color: var(--primary); font-weight: 700; text-transform: uppercase; letter-spacing: 0.5px; margin-bottom: 0.5rem;">${svc.categoryName}</div>
                            <h3 style="margin-bottom: 0.75rem; font-size: 1.25rem;">${svc.name}</h3>
                            <p style="color: var(--secondary); font-size: 0.9rem; margin-bottom: 1.5rem; flex: 1;">${svc.description}</p>
                            
                            <div style="display: flex; justify-content: space-between; align-items: center; margin-top: auto; padding-top: 1rem; border-top: 1px solid #f1f5f9;">
                                <div style="font-size: 1.25rem; font-weight: 800; color: var(--dark);">$${svc.price}</div>
                                <div style="display: flex; gap: 0.5rem; align-items: center;">
                                    <a href="${pageContext.request.contextPath}/wishlist?action=add&id=${svc.id}" title="Add to Wishlist" style="text-decoration: none; color: #cbd5e1; transition: color 0.3s; display: flex; align-items: center;" onmouseover="this.style.color='var(--danger)'" onmouseout="this.style.color='#cbd5e1'">
                                        <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor" style="width: 24px; height: 24px;">
                                            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z" /> ///
                                        </svg>
                                    </a>
                                    <a href="${pageContext.request.contextPath}/book?id=${svc.id}" class="btn btn-primary" style="padding: 0.5rem 1.2rem; font-size: 0.9rem;">Book now</a>
                                </div>
                            </div>
                        </div>
                    </div>
                </c:forEach>
            </div>

            <c:if test="${empty services}">
                <div style="text-align: center; padding: 4rem 2rem; background: var(--white); border-radius: var(--radius);">
                    <div style="font-size: 3rem; margin-bottom: 1rem;">
                        🔍</div>
                    <h3>Services notfound</h3>
                    <p style="color: var(--secondary);">Try adjusting for your search or category filters.</p>
                </div>
            </c:if>
        </div>
    </div>
</div>

<jsp:include page="../common/footer.jsp" />

