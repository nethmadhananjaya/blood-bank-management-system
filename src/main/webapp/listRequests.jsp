<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<c:set var="activePage" value="requests"/>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>Blood Requests | Blood Bank System</title>
    <%@ include file="/WEB-INF/jspf/head.jspf" %>
</head>
<body class="app">
    <%@ include file="/WEB-INF/jspf/header.jspf" %>

    <main class="container">
        <div class="page-title center"><h2>Blood Requests</h2></div>

        <div class="table-container">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Recipient</th>
                        <th>Blood Group</th>
                        <th>Quantity</th>
                        <th>Request Date</th>
                        <th>Status</th>
                        <th class="num">Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="req" items="${requests}">
                        <tr>
                            <td>${req.id}</td>
                            <td><c:out value="${req.recipientName}"/></td>
                            <td><span class="blood-badge"><c:out value="${req.bloodGroup}"/></span></td>
                            <td>${req.quantity}</td>
                            <td><fmt:formatDate value="${req.requestDate}" pattern="yyyy-MM-dd"/></td>
                            <td><span class="status ${req.status}"><c:out value="${req.status}"/></span></td>
                            <td class="actions-cell">
                                <div class="row-actions">
                                    <a class="btn btn-sm btn-edit" href="${pageContext.request.contextPath}/request?action=edit&id=${req.id}">✏️ Edit</a>
                                    <a class="btn btn-sm btn-delete" href="${pageContext.request.contextPath}/request?action=delete&id=${req.id}" onclick="return confirm('Are you sure you want to delete this request?')">🗑️ Delete</a>
                                </div>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty requests}">
                        <tr><td colspan="7" class="empty">No blood requests found.</td></tr>
                    </c:if>
                </tbody>
            </table>
        </div>
        <div class="center mt">
            <a href="${pageContext.request.contextPath}/request?action=new" class="btn">➕ Add New Request</a>
        </div>
    </main>

    <%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>
