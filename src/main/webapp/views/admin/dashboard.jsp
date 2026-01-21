<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard - HMS</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .stat-card {
            border-radius: 10px;
            padding: 20px;
            margin-bottom: 20px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
            cursor: pointer;
        }
        .stat-card h3 {
            margin-bottom: 0;
        }
        
    </style>
</head>
<body>

	<!-- Add more admin quick links or tables here 

    <nav class="navbar navbar-expand-lg navbar-dark bg-primary">
        <div class="container">
            <a class="navbar-brand" href="#">HMS Admin</a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav me-auto">
                    <li class="nav-item">
                        <a class="nav-link active" href="${pageContext.request.contextPath}/admin/dashboard">Dashboard</a>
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
    
    -->
    
    
    
    <jsp:include page="../../includes/header.jsp" />
    
    <div class="container mt-4">
        <h2>Welcome, Admin ${sessionScope.user.name}</h2>
        <p class="text-muted">Manage users, doctors, patients, appointments, and departments dashboard.</p>
        <div class="row mb-4">
            <div class="col-md-2">
              <a href="${pageContext.request.contextPath}/admin/users" class="text-decoration-none">
                <div class="stat-card bg-primary text-white text-center">
                    <h3>${totalUsers}</h3>
                    <p>Users</p>
                </div>
                </a>
            </div>
            
            <div class="col-md-2">
               <a href="${pageContext.request.contextPath}/admin/doctors" class="text-decoration-none">
                <div class="stat-card bg-success text-white text-center">
                    <h3>${totalDoctors}</h3>
                    <p>Doctors</p>
                </div>
               </a>
            </div>
            <div class="col-md-2">
               <a href="${pageContext.request.contextPath}/admin/patients" class="text-decoration-none">
                <div class="stat-card bg-info text-white text-center">
                    <h3>${totalPatients}</h3>
                    <p>Patients</p>
                </div>
               </a>
            </div>
            <div class="col-md-3">
              <a href="${pageContext.request.contextPath}/admin/appointments" class="text-decoration-none">
                <div class="stat-card bg-warning text-white text-center">
                    <h3>${totalAppointments}</h3>
                    <p>Appointments</p>
                </div>
               </a>
            </div>
            <div class="col-md-3">
              <a href="${pageContext.request.contextPath}/admin/departments" class="text-decoration-none">
                <div class="stat-card bg-secondary text-white text-center">
                    <h3>${totalDepartments}</h3>
                    <p>Departments</p>
                </div>
               </a>
            </div>
        </div>
        <!-- Add more admin quick links or tables here -->
    </div>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
    
</body>
</html> 