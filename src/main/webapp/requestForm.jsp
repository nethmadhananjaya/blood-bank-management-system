<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<c:set var="activePage" value="requests"/>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>${request != null ? 'Edit' : 'Add'} Blood Request | Blood Bank System</title>
    <%@ include file="/WEB-INF/jspf/head.jspf" %>
    <script>
        function validateRequestForm() {
            const name = document.getElementById("recipientName").value.trim();
            const quantity = document.getElementById("quantity").value;
            if (name === "") {
                alert("Recipient Name is required.");
                return false;
            }
            if (quantity === "" || quantity <= 0) {
                alert("Please enter a valid quantity.");
                return false;
            }
            return true;
        }
    </script>
</head>
<body class="app">
    <%@ include file="/WEB-INF/jspf/header.jspf" %>

    <main class="container">
        <div class="card form-card">
            <h2>${request != null ? 'Edit' : 'Add'} Blood Request</h2>
            <c:if test="${not empty error}"><div class="alert alert-error"><c:out value="${error}"/></div></c:if>
            <form class="form-stack" action="${pageContext.request.contextPath}/request" method="post" onsubmit="return validateRequestForm()">
                <input type="hidden" name="action" value="${request != null ? 'update' : 'add'}">
                <input type="hidden" name="id" value="${request != null ? request.id : ''}">
                <label for="recipientName">Recipient Name</label>
                <input type="text" id="recipientName" name="recipientName" value="<c:out value='${request != null ? request.recipientName : ""}'/>" required>
                <label for="bloodGroup">Blood Group</label>
                <select name="bloodGroup" id="bloodGroup" required>
                    <c:forEach var="group" items="<%= com.bloodbank.util.Constants.BLOOD_GROUPS %>">
                        <option value="${group}" ${request != null && request.bloodGroup == group ? 'selected' : ''}> ${group} </option>
                    </c:forEach>
                </select>
                <label for="quantity">Quantity (in units)</label>
                <input type="number" id="quantity" name="quantity" value="${request != null ? request.quantity : ''}" required>
                <label for="requestDate">Request Date</label>
                <input type="date" id="requestDate" name="requestDate" value="${request != null ? request.requestDate : ''}">
                <label for="status">Status</label>
                <select name="status" id="status">
                    <option value="Pending" ${request != null && request.status == 'Pending' ? 'selected' : ''}>Pending</option>
                    <option value="Approved" ${request != null && request.status == 'Approved' ? 'selected' : ''}>Approved</option>
                    <option value="Rejected" ${request != null && request.status == 'Rejected' ? 'selected' : ''}>Rejected</option>
                </select>
                <input type="submit" value="Submit Request">
            </form>
            <div class="back-link">
                <a href="${pageContext.request.contextPath}/request?action=list">⬅ Back to Request List</a>
            </div>
        </div>
    </main>

    <%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>
