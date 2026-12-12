<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>Error | Blood Bank System</title>
    <%@ include file="/WEB-INF/jspf/head.jspf" %>
</head>
<body class="app">
    <%@ include file="/WEB-INF/jspf/header.jspf" %>
    <main class="container narrow">
        <section class="card form-card">
            <h2>Something went wrong</h2>
            <div class="alert alert-error mt"><c:out value="${error}"/></div>
            <div class="back-link"><a href="${pageContext.request.contextPath}/dashboard">⬅ Back to Dashboard</a></div>
        </section>
    </main>
    <%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>
