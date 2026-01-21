<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Department Management</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .action-buttons .btn {
            margin: 0 2px;
        }
        .form-container {
            max-width: 600px;
            margin: 20px auto;
            padding: 20px;
            border-radius: 8px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }
    </style>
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
                        <a class="nav-link" href="${pageContext.request.contextPath}/admin/users">Users</a>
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
                        <a class="nav-link active" href="${pageContext.request.contextPath}/admin/departments">Departments</a>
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
        <h2 class="mb-4">Department Management</h2>

        <!-- Error Message Display -->
        <c:if test="${not empty error}">
            <div class="alert alert-danger" role="alert">
                ${error}
            </div>
        </c:if>

        <!-- Success Message Display -->
        <c:if test="${not empty success}">
            <div class="alert alert-success" role="alert">
                ${success}
            </div>
        </c:if>

        <!-- Department Form (Add/Edit) -->
        <c:if test="${formAction == 'add' || formAction == 'edit'}">
            <div class="form-container">
                <h3>${formAction == 'add' ? 'Add New Department' : 'Edit Department'}</h3>
                <form action="${pageContext.request.contextPath}/admin/departments/${formAction}" method="POST">
                    <c:if test="${formAction == 'edit'}">
                        <input type="hidden" name="id" value="${editDepartment.departmentId}">
                    </c:if>
                    
                    <div class="mb-3">
                        <label for="name" class="form-label">Department Name</label>
                        <input type="text" class="form-control" id="name" name="name" 
                               value="${editDepartment.name}" required>
                    </div>
                    
                    <div class="mb-3">
                        <label for="description" class="form-label">Description</label>
                        <textarea class="form-control" id="description" name="description" 
                                  rows="3">${editDepartment.description}</textarea>
                    </div>
                    
                    <div class="d-flex justify-content-between">
                        <button type="submit" class="btn btn-primary">
                            ${formAction == 'add' ? 'Add Department' : 'Update Department'}
                        </button>
                        <a href="${pageContext.request.contextPath}/admin/departments" 
                           class="btn btn-secondary">Cancel</a>
                    </div>
                </form>
            </div>
        </c:if>

        <!-- View Department Details -->
        <c:if test="${formAction == 'view'}">
            <div class="form-container">
                <h3>Department Details</h3>
                <div class="card">
                    <div class="card-body">
                        <h5 class="card-title">${viewDepartment.name}</h5>
                        <p class="card-text">${viewDepartment.description}</p>
                        <a href="${pageContext.request.contextPath}/admin/departments" 
                           class="btn btn-primary">Back to List</a>
                    </div>
                </div>
            </div>
        </c:if>

        <!-- Department List -->
        <c:if test="${empty formAction || formAction == 'list'}">
            <div class="d-flex justify-content-between mb-3">
                <a href="${pageContext.request.contextPath}/admin/departments/add" 
                   class="btn btn-secondary">Add New Department</a>
            </div>

            <div class="table-responsive">
                <table class="table table-striped table-hover">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Description</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${departments}" var="dept">
                            <tr>
                                <td>${dept.departmentId}</td>
                                <td>${dept.name}</td>
                                <td>${dept.description}</td>
                                <td class="action-buttons">
                                    <a href="${pageContext.request.contextPath}/admin/departments/view?id=${dept.departmentId}" 
                                       class="btn btn-info btn-sm">View</a>
                                    <a href="${pageContext.request.contextPath}/admin/departments/edit?id=${dept.departmentId}" 
                                       class="btn btn-warning btn-sm">Edit</a>
                                    <a href="${pageContext.request.contextPath}/admin/departments/delete?id=${dept.departmentId}" 
                                       class="btn btn-danger btn-sm" 
                                       onclick="return confirm('Are you sure you want to delete this department?')">Delete</a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </c:if>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html> 