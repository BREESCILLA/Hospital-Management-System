<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin - Doctor Management</title>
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
                        <a class="nav-link" href="${pageContext.request.contextPath}/admin/users">Users</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link active" href="${pageContext.request.contextPath}/admin/doctors">Doctors</a>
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
                            <i class="fas fa-user ">${sessionScope.user.name}</i> 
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
        <h2>Doctor Management</h2>
        <c:if test="${not empty error}">
            <div class="alert alert-danger">${error}</div>
        </c:if>
        <!-- List Doctors -->
        <c:if test="${empty formAction}">
            <a href="${pageContext.request.contextPath}/admin/doctors/add" class="btn btn-success mb-3">Add Doctor</a>
            <table class="table table-bordered table-hover">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>User ID</th>
                        <th>Department ID</th>
                        <th>Specialization</th>
                        <th>Qualification</th>
                        <th>Experience</th>
                        <th>Consultation Fee</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${doctors}" var="doctor">
                        <tr>
                            <td>${doctor.doctorId}</td>
                            <td>${doctor.userId}</td>
                            <td>${doctor.departmentId}</td>
                            <td>${doctor.specialization}</td>
                            <td>${doctor.qualification}</td>
                            <td>${doctor.experience}</td>
                            <td>${doctor.consultationFee}</td>
                            <td>
                                <a href="${pageContext.request.contextPath}/admin/doctors/view?id=${doctor.doctorId}" class="btn btn-sm btn-info">View</a>
                                <a href="${pageContext.request.contextPath}/admin/doctors/edit?id=${doctor.doctorId}" class="btn btn-sm btn-warning">Edit</a>
                                <a href="${pageContext.request.contextPath}/admin/doctors/delete?id=${doctor.doctorId}" class="btn btn-sm btn-danger" onclick="return confirm('Are you sure?');">Delete</a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:if>
        <!-- Add/Edit Doctor Form -->
        <c:if test="${formAction == 'add' || formAction == 'edit'}">
            <form method="post" action="${pageContext.request.contextPath}/admin/doctors/${formAction}${formAction == 'edit' ? '?id=' + editDoctor.doctorId : ''}">
                <div class="mb-3">
                    <label class="form-label">User ID</label>
                    <input type="number" class="form-control" name="userId" value="${editDoctor.userId}" required />
                </div>
                <div class="mb-3">
                    <label class="form-label">Department ID</label>
                    <input type="number" class="form-control" name="departmentId" value="${editDoctor.departmentId}" required />
                </div>
                <div class="mb-3">
                    <label class="form-label">Specialization</label>
                    <input type="text" class="form-control" name="specialization" value="${editDoctor.specialization}" required />
                </div>
                <div class="mb-3">
                    <label class="form-label">Qualification</label>
                    <input type="text" class="form-control" name="qualification" value="${editDoctor.qualification}" required />
                </div>
                <div class="mb-3">
                    <label class="form-label">Experience (years)</label>
                    <input type="number" class="form-control" name="experience" value="${editDoctor.experience}" required />
                </div>
                <div class="mb-3">
                    <label class="form-label">Consultation Fee</label>
                    <input type="number" step="0.01" class="form-control" name="consultationFee" value="${editDoctor.consultationFee}" required />
                </div>
                <button type="submit" class="btn btn-success">${formAction == 'add' ? 'Add' : 'Update'} Doctor</button>
                <a href="${pageContext.request.contextPath}/admin/doctors" class="btn btn-secondary">Cancel</a>
            </form>
        </c:if>
        <!-- View Doctor Details -->
        <c:if test="${formAction == 'view'}">
            <div class="card">
                <div class="card-header">Doctor Details</div>
                <div class="card-body">
                    <p><strong>ID:</strong> ${viewDoctor.doctorId}</p>
                    <p><strong>User ID:</strong> ${viewDoctor.userId}</p>
                    <p><strong>Department ID:</strong> ${viewDoctor.departmentId}</p>
                    <p><strong>Specialization:</strong> ${viewDoctor.specialization}</p>
                    <p><strong>Qualification:</strong> ${viewDoctor.qualification}</p>
                    <p><strong>Experience:</strong> ${viewDoctor.experience}</p>
                    <p><strong>Consultation Fee:</strong> ${viewDoctor.consultationFee}</p>
                    <a href="${pageContext.request.contextPath}/admin/doctors" class="btn btn-secondary">Back to List</a>
                </div>
            </div>
        </c:if>
    </div>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html> 