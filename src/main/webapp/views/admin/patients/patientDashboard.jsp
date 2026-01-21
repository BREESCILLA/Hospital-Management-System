<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin - Patient Management</title>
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
                        <a class="nav-link" href="${pageContext.request.contextPath}/admin/doctors">Doctors</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link active" href="${pageContext.request.contextPath}/admin/patients">Patients</a>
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
        <h2>Patient Management</h2>
        <c:if test="${not empty error}">
            <div class="alert alert-danger">${error}</div>
        </c:if>
        <!-- List Patients -->
        <c:if test="${empty formAction}">
            <a href="${pageContext.request.contextPath}/admin/patients/add" class="btn btn-info mb-3">Add Patient</a>
            <table class="table table-bordered table-hover">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>User ID</th>
                        <th>Date of Birth</th>
                        <th>Gender</th>
                        <th>Blood Group</th>
                        <th>Address</th>
                        <th>Medical History</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${patients}" var="patient">
                        <tr>
                            <td>${patient.patientId}</td>
                            <td>${patient.userId}</td>
                            <td>${patient.dateOfBirth}</td>
                            <td>${patient.gender}</td>
                            <td>${patient.bloodGroup}</td>
                            <td>${patient.address}</td>
                            <td>${patient.medicalHistory}</td>
                            <td>
                                <a href="${pageContext.request.contextPath}/admin/patients/view?id=${patient.patientId}" class="btn btn-sm btn-info">View</a>
                                <a href="${pageContext.request.contextPath}/admin/patients/edit?id=${patient.patientId}" class="btn btn-sm btn-warning">Edit</a>
                                <a href="${pageContext.request.contextPath}/admin/patients/delete?id=${patient.patientId}" class="btn btn-sm btn-danger" onclick="return confirm('Are you sure?');">Delete</a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:if>
        <!-- Add/Edit Patient Form -->
        <c:if test="${formAction == 'add' || formAction == 'edit'}">
            <form method="post" action="${pageContext.request.contextPath}/admin/patients/${formAction}${formAction == 'edit' ? ('?id=').concat(editPatient.patientId) : ''}">
            
                <div class="mb-3">
                    <label class="form-label">User ID</label>
                    <input type="number" class="form-control" name="userId" value="${editPatient.userId}" required />
                </div>
                <div class="mb-3">
                    <label class="form-label">Date of Birth</label>
                    <input type="date" class="form-control" name="dateOfBirth" value="${editPatient.dateOfBirth}" required />
                </div>
                <div class="mb-3">
                    <label class="form-label">Gender</label>
                    <select class="form-control" name="gender" required>
                        <option value="Male" ${editPatient.gender == 'Male' ? 'selected' : ''}>Male</option>
                        <option value="Female" ${editPatient.gender == 'Female' ? 'selected' : ''}>Female</option>
                        <option value="Other" ${editPatient.gender == 'Other' ? 'selected' : ''}>Other</option>
                    </select>
                </div>
                <div class="mb-3">
                    <label class="form-label">Blood Group</label>
                    <input type="text" class="form-control" name="bloodGroup" value="${editPatient.bloodGroup}" />
                </div>
                <div class="mb-3">
                    <label class="form-label">Address</label>
                    <input type="text" class="form-control" name="address" value="${editPatient.address}" />
                </div>
                <div class="mb-3">
                    <label class="form-label">Medical History</label>
                    <textarea class="form-control" name="medicalHistory">${editPatient.medicalHistory}</textarea>
                </div>
                <button type="submit" class="btn btn-info">${formAction == 'add' ? 'Add' : 'Update'} Patient</button>
                <a href="${pageContext.request.contextPath}/admin/patients" class="btn btn-secondary">Cancel</a>
            </form>
        </c:if>
        <!-- View Patient Details -->
        <c:if test="${formAction == 'view'}">
            <div class="card">
                <div class="card-header">Patient Details</div>
                <div class="card-body">
                    <p><strong>ID:</strong> ${viewPatient.patientId}</p>
                    <p><strong>User ID:</strong> ${viewPatient.userId}</p>
                    <p><strong>Date of Birth:</strong> ${viewPatient.dateOfBirth}</p>
                    <p><strong>Gender:</strong> ${viewPatient.gender}</p>
                    <p><strong>Blood Group:</strong> ${viewPatient.bloodGroup}</p>
                    <p><strong>Address:</strong> ${viewPatient.address}</p>
                    <p><strong>Medical History:</strong> ${viewPatient.medicalHistory}</p>
                    <a href="${pageContext.request.contextPath}/admin/patients" class="btn btn-secondary">Back to List</a>
                </div>
            </div>
        </c:if>
    </div>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html> 