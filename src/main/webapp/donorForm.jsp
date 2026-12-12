<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<c:set var="activePage" value="donors"/>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>Donor Form | Blood Bank System</title>
    <%@ include file="/WEB-INF/jspf/head.jspf" %>
    <script src="${pageContext.request.contextPath}/js/validate.js"></script>
</head>
<body class="app">
    <%@ include file="/WEB-INF/jspf/header.jspf" %>

    <main class="container">
        <div class="card form-card">
            <h2>
                <c:choose>
                    <c:when test="${donor != null}">Edit Donor</c:when>
                    <c:otherwise>Add New Donor</c:otherwise>
                </c:choose>
            </h2>
            <c:if test="${not empty error}"><div class="alert alert-error"><c:out value="${error}"/></div></c:if>
            <form class="form-stack" action="${pageContext.request.contextPath}/donor" method="post" onsubmit="return validateDonorForm()">
                <input type="hidden" name="action" value="${donor != null ? 'update' : 'add'}" />
                <input type="hidden" name="id" value="${donor != null ? donor.id : ''}" />
                <label for="name">Full Name</label>
                <input type="text" id="name" name="name" value="<c:out value='${donor != null ? donor.name : ""}'/>" required />
                <label for="age">Age</label>
                <input type="number" id="age" name="age" value="${donor != null ? donor.age : ''}" required />
                <label for="bloodGroup">Blood Group</label>
                <select name="bloodGroup" id="bloodGroup" required>
                    <c:forEach var="group" items="<%= com.bloodbank.util.Constants.BLOOD_GROUPS %>">
                        <option value="${group}" ${donor != null && donor.bloodGroup == group ? 'selected' : ''}> ${group} </option>
                    </c:forEach>
                </select>
                <label for="phone">Phone</label>
                <input type="text" id="phone" name="phone" value="<c:out value='${donor != null ? donor.phone : ""}'/>" />
                <label for="email">Email</label>
                <input type="email" id="email" name="email" value="<c:out value='${donor != null ? donor.email : ""}'/>" required />
                <label for="address">Address</label>
                <input type="text" id="address" name="address" value="<c:out value='${donor != null ? donor.address : ""}'/>" />
                <c:if test="${donor != null && donor.lastDonation != null}">
                    <fmt:formatDate value="${donor.lastDonation}" pattern="yyyy-MM-dd" var="lastDonationVal"/>
                </c:if>
                <label for="lastDonation">Last Donation Date</label>
                <input type="date" id="lastDonation" name="lastDonation" value="${lastDonationVal != null ? lastDonationVal : ''}" />
                <input type="submit" value="Save Donor">
            </form>
            <div class="back-link"><a href="${pageContext.request.contextPath}/donor?action=list">⬅ Back to Donor List</a></div>
        </div>
    </main>

    <%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>
