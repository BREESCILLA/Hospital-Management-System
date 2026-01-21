<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin - User Management</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
	   <nav class="navbar navbar-expand-lg navbar-dark bg-primary">
        <div class="container">
            <a class="navbar-brand" href="#">HMS Admin</a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav me-auto">
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/admin/dashboard">Dashboard</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link active" href="${pageContext.request.contextPath}/admin/users">Users</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/admin/doctors">Doctors</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/admin/patients">Patients</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/admin/appointments">Appointments</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/admin/departments">Departments</a>
                    </li>
                </ul>
                <ul class="navbar-nav">
                    <li class="nav-item dropdown">
                        <a class="nav-link dropdown-toggle" href="#" id="navbarDropdown" role="button" data-bs-toggle="dropdown">
                            <i class="fas fa-user">${sessionScope.user.name}</i> 
                        </a>
                        <ul class="dropdown-menu dropdown-menu-end">
                            <li><a class="dropdown-item" href="${pageContext.request.contextPath}/profile">Profile</a></li>
                            <li><hr class="dropdown-divider"></li>
                            <li><a class="dropdown-item" href="${pageContext.request.contextPath}/auth/logout">Logout</a></li>
                        </ul>
                    </li>
                </ul>
            </div>
        </div>
    </nav>
	



    <div class="container mt-4">
        <h2>User Management</h2>
        <c:if test="${not empty error}">
            <div class="alert alert-danger">${error}</div>
        </c:if>
        <!-- List Users -->
        <c:if test="${empty formAction}">
            <a href="${pageContext.request.contextPath}/admin/users/add" class="btn btn-primary mb-3">Add User</a>
            <table class="table table-bordered table-hover">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Email</th>
                        <th>Role</th>
                        <th>Phone</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${users}" var="user">
                        <tr>
                            <td>${user.userId}</td>
                            <td>${user.name}</td>
                            <td>${user.email}</td>
                            <td>${user.role}</td>
                            <td>${user.phone}</td>
                            <td>
                                <a href="${pageContext.request.contextPath}/admin/users/view?id=${user.userId}" class="btn btn-sm btn-info">View</a>
                                <a href="${pageContext.request.contextPath}/admin/users/edit?id=${user.userId}" class="btn btn-sm btn-warning">Edit</a>
                                <a href="${pageContext.request.contextPath}/admin/users/delete?id=${user.userId}" class="btn btn-sm btn-danger" onclick="return confirm('Are you sure?');">Delete</a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:if>
        <!-- Add/Edit User Form -->
        <c:if test="${formAction == 'add' || formAction == 'edit'}">
            
            <form method="post" action="${pageContext.request.contextPath}/admin/users/${formAction}${formAction == 'edit' ? ('?id=').concat(editUser.userId) : ''}">
            
                <div class="mb-3">
                    <label class="form-label">Name</label>
                    <input type="text" class="form-control" name="name" value="${editUser.name}" required />
                </div>
                <div class="mb-3">
                    <label class="form-label">Email</label>
                    <input type="email" class="form-control" name="email" value="${editUser.email}" required />
                </div>
                <div class="mb-3">
                    <label class="form-label">Password</label>
                    <input type="password" class="form-control" name="password" value="" ${formAction == 'add' ? 'required' : ''}/>
                </div>
                <div class="mb-3">
                    <label class="form-label">Role</label>
                    <select class="form-control" name="role" required>
                        <option value="admin" ${editUser.role == 'admin' ? 'selected' : ''}>Admin</option>
                        <option value="doctor" ${editUser.role == 'doctor' ? 'selected' : ''}>Doctor</option>
                        <option value="patient" ${editUser.role == 'patient' ? 'selected' : ''}>Patient</option>
                    </select>
                </div>
                <div class="mb-3">
                    <label class="form-label">Phone</label>
                    <input type="text" class="form-control" name="phone" value="${editUser.phone}" required />
                </div>
                <button type="submit" class="btn btn-success">${formAction == 'add' ? 'Add' : 'Update'} User</button>
                <a href="${pageContext.request.contextPath}/admin/users" class="btn btn-secondary">Cancel</a>
            </form>
        </c:if>
        <!-- View User Details -->
        <c:if test="${formAction == 'view'}">
            <div class="card">
                <div class="card-header">User Details</div>
                <div class="card-body">
                    <p><strong>ID:</strong> ${viewUser.userId}</p>
                    <p><strong>Name:</strong> ${viewUser.name}</p>
                    <p><strong>Email:</strong> ${viewUser.email}</p>
                    <p><strong>Role:</strong> ${viewUser.role}</p>
                    <p><strong>Phone:</strong> ${viewUser.phone}</p>
                    <a href="${pageContext.request.contextPath}/admin/users" class="btn btn-secondary">Back to List</a>
                </div>
            </div>
        </c:if>
    </div>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
 
</body>
</html> 