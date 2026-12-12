<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>Register | Blood Bank System</title>
    <%@ include file="/WEB-INF/jspf/head.jspf" %>
    <script>
        function validateRegisterForm() {
            var username = document.getElementById("username").value.trim();
            var password = document.getElementById("password").value;
            var confirmPassword = document.getElementById("confirmPassword").value;

            if (username === "") {
                alert("Username is required");
                return false;
            }
            if (password.length < 6) {
                alert("Password must be at least 6 characters long");
                return false;
            }
            if (password !== confirmPassword) {
                alert("Passwords do not match");
                return false;
            }
            return true;
        }
    </script>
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
            <h2>Register New Account</h2>
            <p class="sub">Create an account to get started.</p>
            <form class="form-stack" action="register" method="post" onsubmit="return validateRegisterForm()">
                <label for="username">Username</label>
                <input type="text" id="username" name="username" placeholder="Enter your username" required>

                <label for="password">Password</label>
                <input type="password" id="password" name="password" placeholder="Create a password" required>

                <label for="confirmPassword">Confirm Password</label>
                <input type="password" id="confirmPassword" name="confirmPassword" placeholder="Re-enter password" required>

                <label for="role">Role</label>
                <select name="role" id="role">
                    <option value="<%= com.bloodbank.util.Constants.ROLE_USER %>">User</option>
                    <option value="<%= com.bloodbank.util.Constants.ROLE_ADMIN %>">Admin</option>
                </select>

                <input type="submit" value="Register">
            </form>
            <c:if test="${not empty error}"><div class="alert alert-error"><c:out value="${error}"/></div></c:if>
            <p class="foot"><a href="index.jsp">⬅ Back to Login</a></p>
        </div>
    </main>

    <%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>
