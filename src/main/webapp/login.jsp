<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>Login - Blood Bank Donation Management</title>
    <%@ include file="/WEB-INF/jspf/head.jspf" %>
</head>
<body class="app">
    <header class="site-header">
        <div class="hero">
            <div class="hero-inner">
                <span class="brand-mark" aria-hidden="true">
                    <svg viewBox="0 0 24 24" width="26" height="26"><path fill="currentColor" d="M12 2C12 2 5 10.2 5 15a7 7 0 0 0 14 0C19 10.2 12 2 12 2z"/></svg>
                </span>
                <h1>Blood Bank Donation Management System</h1>
            </div>
        </div>
    </header>

    <main class="auth-main">
        <div class="card auth-card">
            <h2>Login</h2>
            <p class="sub">Sign in to manage donors, requests and inventory.</p>
            <form class="form-stack" action="${pageContext.request.contextPath}/login" method="post">
                <input type="text" name="username" placeholder="Username" required>
                <input type="password" name="password" placeholder="Password" required>
                <input type="submit" value="Login">
            </form>
            <c:if test="${not empty error}"><div class="alert alert-error"><c:out value="${error}"/></div></c:if>
            <c:if test="${not empty param.message}"><div class="alert alert-success"><c:out value="${param.message}"/></div></c:if>
            <p class="foot"><a href="register.jsp">Register New Account</a></p>
        </div>
    </main>

    <%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>
