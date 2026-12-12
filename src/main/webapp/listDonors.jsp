<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<c:set var="activePage" value="donors"/>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>Donors List | Blood Bank System</title>
    <%@ include file="/WEB-INF/jspf/head.jspf" %>
</head>
<body class="app">
    <%@ include file="/WEB-INF/jspf/header.jspf" %>

    <main class="container">
        <div class="page-title center"><h2>Donor List</h2></div>

        <form class="search-form" action="${pageContext.request.contextPath}/donor" method="get">
            <input type="hidden" name="action" value="search">
            <label for="bloodGroup">Search by Blood Group:</label>
            <input type="text" id="bloodGroup" name="bloodGroup" placeholder="e.g. A+, O-, B+" required>
            <input type="submit" value="Search">
        </form>

        <div class="table-container">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Age</th>
                        <th>Blood Group</th>
                        <th>Phone</th>
                        <th>Email</th>
                        <th>Address</th>
                        <th>Last Donation</th>
                        <th class="num">Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="donor" items="${donors}">
                        <tr>
                            <td>${donor.id}</td>
                            <td><c:out value="${donor.name}"/></td>
                            <td>${donor.age}</td>
                            <td><span class="blood-badge"><c:out value="${donor.bloodGroup}"/></span></td>
                            <td><c:out value="${donor.phone}"/></td>
                            <td><c:out value="${donor.email}"/></td>
                            <td><c:out value="${donor.address}"/></td>
                            <td><fmt:formatDate value="${donor.lastDonation}" pattern="yyyy-MM-dd"/></td>
                            <td class="actions-cell">
                                <div class="row-actions">
                                    <a class="btn btn-sm btn-edit" href="${pageContext.request.contextPath}/donor?action=edit&id=${donor.id}">✏️ Edit</a>
                                    <a class="btn btn-sm btn-delete" href="${pageContext.request.contextPath}/donor?action=delete&id=${donor.id}" onclick="return confirm('Are you sure you want to delete this donor?')">🗑️ Delete</a>
                                </div>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty donors}">
                        <tr><td colspan="9" class="empty">No donors found.</td></tr>
                    </c:if>
                </tbody>
            </table>
        </div>
        <div class="center mt">
            <a href="${pageContext.request.contextPath}/donor?action=new" class="btn">➕ Add New Donor</a>
        </div>
    </main>

    <%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>
