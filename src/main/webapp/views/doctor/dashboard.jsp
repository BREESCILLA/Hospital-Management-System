<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Doctor Dashboard - HMS</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <style>
        .stat-card {
            border-radius: 10px;
            padding: 20px;
            margin-bottom: 20px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }
        .stat-card i {
            font-size: 2rem;
            margin-bottom: 10px;
        }
        .appointment-card {
            border-left: 4px solid #0d6efd;
        }
    </style>
</head>
<body>

<!-- 

    <nav class="navbar navbar-expand-lg navbar-dark bg-primary">
        <div class="container">
            <a class="navbar-brand" href="#">HMS</a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav me-auto">
                    <li class="nav-item">
                        <a class="nav-link active" href="${pageContext.request.contextPath}/doctor/dashboard">Dashboard</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/doctor/appointments">Appointments</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/doctor/patients">Patients</a>
                    </li>
                </ul>
                <ul class="navbar-nav">
                    <li class="nav-item dropdown">
                        <a class="nav-link dropdown-toggle" href="#" id="navbarDropdown" role="button" data-bs-toggle="dropdown">
                            <i class="fas fa-user"></i> ${sessionScope.user.name}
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
        <div class="row mb-4">
            <div class="col-md-12">
                <h2>Welcome, Dr. ${user.name}</h2>
                <p class="text-muted">${doctor.specialization} - ${doctor.departmentName}</p> 
            </div>
        </div>

        <!-- Statistics Cards -->
        <div class="row mb-4">
            <div class="col-md-4">
                <div class="stat-card bg-primary text-white">
                    <i class="fas fa-calendar-check"></i>
                    <h3>${totalAppointments}</h3>
                    <p>Total Appointments</p>
                </div>
            </div>
            <div class="col-md-4">
                <div class="stat-card bg-success text-white">
                    <i class="fas fa-check-circle"></i>
                    <h3>${completedAppointments}</h3>
                    <p>Completed</p>
                </div>
            </div>
            <div class="col-md-4">
                <div class="stat-card bg-warning text-white">
                    <i class="fas fa-clock"></i>
                    <h3>${pendingAppointments}</h3>
                    <p>Pending</p>
                </div>
            </div>
        </div>

        <!-- Today's Appointments -->
        <div class="row mb-4">
            <div class="col-md-12">
                <div class="card">
                    <div class="card-header">
                        <h5 class="mb-0">Today's Appointments</h5>
                    </div>
                    <div class="card-body">
                       <c:if test="${empty todayAppointments}">
                          <p class="text-muted">No appointments yet.</p>
                        </c:if> 
                        <c:if test="${not empty todayAppointments}">
                        <div class="table-responsive">
                            <table class="table table-hover">
                                <thead>
                                    <tr>
                                        <th>Time</th>
                                        <th>Patient Name</th>
                                        <th>Status</th>
                                        <th>Actions</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach items="${todayAppointments}" var="appointment">
                                        <tr>
                                            <td>${appointment.appointmentTime}</td>
                                            <td>${appointment.patientName}</td>
                                            <td>
                                                <span class="badge bg-${
                                                					  appointment.status == 'Scheduled' ? 'primary' : 
                                                					  appointment.status == 'Completed' ? 'success' : 
                                                                      appointment.status == 'Cancelled' ? 'danger' : 
                                                                      'primary'}">
                                                    ${appointment.status}
                                                </span>
                                            </td>
                                            <td>
                                                <a href="${pageContext.request.contextPath}/doctor/appointment/view?id=${appointment.appointmentId}" 
                                                   class="btn btn-sm btn-info">
                                                    <i class="fas fa-eye">View</i>
                                                </a>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                          </div>
                       </c:if>  
                    </div>
                </div>
            </div>
        </div>

        <!-- Upcoming Appointments -->
        <div class="row">
            <div class="col-md-12">
                <div class="card">
                    <div class="card-header">
                        <h5 class="mb-0">Upcoming Appointments</h5>
                    </div>
                    <div class="card-body">
                        <c:if test="${empty upcomingAppointments}">
                          <p class="text-muted">No upcoming appointments.</p>
                        </c:if> 
                        <c:if test="${not empty upcomingAppointments}">
                        <div class="table-responsive">
                            <table class="table table-hover">
                                <thead>
                                    <tr>
                                        <th>Date</th>
                                        <th>Time</th>
                                        <th>Patient Name</th>
                                        <th>Status</th>
                                        <th>Actions</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach items="${upcomingAppointments}" var="appointment">
                                        <tr>
                                            <td>${appointment.appointmentDate}</td>
                                            <td>${appointment.appointmentTime}</td>
                                            <td>${appointment.patientName}</td>
                                            <td>
                                                <span class="badge bg-${
                                                					  appointment.status == 'Scheduled' ? 'primary' : 
                                                					  appointment.status == 'Completed' ? 'success' : 
                                                                      appointment.status == 'Cancelled' ? 'danger' : 
                                                                      'primary'
                                                                      }">
                                                    ${appointment.status}
                                                </span>
                                            </td>
                                            <td>
                                                <a href="${pageContext.request.contextPath}/doctor/appointment/view?id=${appointment.appointmentId}" 
                                                   class="btn btn-sm btn-info">
                                                    <i class="fas fa-eye">View</i>
                                                </a>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                         </div>
                      </c:if> 
                    </div>
                </div>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
     <jsp:include page="/includes/footer.jsp" />
</body>
</html> 