<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${pageTitle} | LSBS</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700;800&display=swap" rel="stylesheet">
</head>
<body>
    <nav>
        <a href="${pageContext.request.contextPath}/" class="logo">LSBS</a>
        <ul class="nav-links">
            <li><a href="${pageContext.request.contextPath}/">Home</a></li>
            <li><a href="${pageContext.request.contextPath}/services">Services</a></li>
            <li><a href="${pageContext.request.contextPath}/about">About</a></li>
            <li><a href="${pageContext.request.contextPath}/contact">Contact</a></li>
            <c:if test="${empty sessionScope.user}">
                <li><a href="${pageContext.request.contextPath}/login">Login</a></li>
                <li><a href="${pageContext.request.contextPath}/register" class="btn btn-primary">Register</a></li>
            </c:if>
            <c:if test="${not empty sessionScope.user}">
                <c:choose>
                    <c:when test="${sessionScope.user.roleName == 'ADMIN'}">
                        <li><a href="${pageContext.request.contextPath}/admin/dashboard" style="color: var(--primary); font-weight: 700;">Admin Panel</a></li>
                    </c:when>
                    <c:otherwise>
                        <li><a href="${pageContext.request.contextPath}/dashboard">Dashboard</a></li>
                        <li>
                            <a href="${pageContext.request.contextPath}/wishlist" style="display: flex; align-items: center; position: relative; padding: 0.5rem;" title="Wishlist">
                                <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor" style="width: 22px; height: 22px;">
                                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4.318 6.318a4.5 4.5 0 000 6.364L12 20.364l7.682-7.682a4.5 4.5 0 00-6.364-6.364L12 7.636l-1.318-1.318a4.5 4.5 0 00-6.364 0z" />
                                </svg>
                                <c:if test="${not empty sessionScope.wishlistCount and sessionScope.wishlistCount > 0}">
                                    <span style="background: var(--danger); color: white; border-radius: 999px; padding: 0.1rem 0.4rem; font-size: 0.7rem; font-weight: bold; position: absolute; top: 0; right: 0;">
                                        ${sessionScope.wishlistCount}
                                    </span>
                                </c:if>
                            </a>
                        </li>
                        <li><a href="${pageContext.request.contextPath}/user/profile">My Profile</a></li>
                    </c:otherwise>
                </c:choose>
                <li><a href="${pageContext.request.contextPath}/logout" class="btn btn-primary" style="margin-left: 1rem;">Logout</a></li>
            </c:if>
        </ul>
    </nav>
    <main>
