<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Profile</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-4">
    <h2>Edit Profile</h2>
    <form method="post" action="${pageContext.request.contextPath}/profile">
        <div class="mb-3">
            <label class="form-label">Name</label>
            <input type="text" class="form-control" name="name" value="${user.name}" required>
        </div>
        <div class="mb-3">
            <label class="form-label">Email</label>
            <input type="email" class="form-control" name="email" value="${user.email}" required>
        </div>
        <div class="mb-3">
            <label class="form-label">Phone</label>
            <input type="text" class="form-control" name="phone" value="${user.phone}" required>
        </div>
        <div class="mb-3">
            <label class="form-label">New Password</label>
            <input type="password" class="form-control" id="password" name="password" autocomplete="new-password">
            <div id="passwordStrength" class="password-strength"></div>
        </div>
        <div class="mb-3">
            <label class="form-label">Confirm New Password</label>
            <input type="password" class="form-control" name="confirmPassword" autocomplete="new-password">
        </div>
        <!-- Add more fields as needed -->
        <button type="submit" class="btn btn-primary">Update</button>
        <c:choose>
            <c:when test="${user.role == 'admin'}">
                <a href="${pageContext.request.contextPath}/admin/dashboard" class="btn btn-secondary">Cancel</a>
            </c:when>
            <c:when test="${user.role == 'doctor'}">
                <a href="${pageContext.request.contextPath}/doctor/dashboard" class="btn btn-secondary">Cancel</a>
            </c:when>
            <c:when test="${user.role == 'patient'}">
                <a href="${pageContext.request.contextPath}/patient/dashboard" class="btn btn-secondary">Cancel</a>
            </c:when>
        </c:choose>
    </form>
</div>

<script>
        const passwordInput = document.getElementById('password');
        const passwordStrength = document.getElementById('passwordStrength');
       

        passwordInput.addEventListener('input', () => {
            const password = passwordInput.value;
            if (password.length < 5) {
                passwordStrength.textContent = 'Password must be at least 5 characters';
            } else if (!/[A-Z]/.test(password) || !/[a-z]/.test(password) || !/[0-9]/.test(password)) {
                passwordStrength.textContent = 'Weak password (add uppercase, lowercase, and numbers)';
            } else {
                passwordStrength.textContent = 'Strong password';
                passwordStrength.style.color = 'green';
            }
        });

    </script>



</body>
</html>