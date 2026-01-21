<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Patient Dashboard - Hospital Management System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <style>
        .dashboard-card {
            border-radius: 10px;
            box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
            transition: transform 0.2s;
        }
        .dashboard-card:hover {
            transform: translateY(-5px);
        }
        .stat-card {
            background: linear-gradient(45deg, #4e73df, #224abe);
            color: white;
        }
    </style>
</head>
<body>
    <jsp:include page="../includes/header.jsp" />

    <div class="container mt-4">
        <h2 class="mb-4">Welcome, ${user.name}</h2>

        <!-- Statistics Cards -->
        <div class="row mb-4">
            <div class="col-md-4">
                <div class="card dashboard-card stat-card">
                    <div class="card-body">
                        <h5 class="card-title"><i class="fas fa-calendar-check"></i> Upcoming Appointments</h5>
                        <h2 class="card-text">${appointments.size()}</h2>
                    </div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="card dashboard-card stat-card">
                    <div class="card-body">
                        <h5 class="card-title"><i class="fas fa-file-medical"></i> Medical Records</h5>
                        <h2 class="card-text">${medicalRecords.size()}</h2>
                    </div>
                </div>
            </div>
            <div class="col-md-4">
                <div class="card dashboard-card stat-card">
                    <div class="card-body">
                        <h5 class="card-title"><i class="fas fa-user-md"></i> Doctors Consulted</h5>
                        <h2 class="card-text">${medicalRecords.stream().distinct().count()}</h2>
                    </div>
                </div>
            </div>
        </div>

        <!-- Upcoming Appointments -->
        <div class="card dashboard-card mb-4">
            <div class="card-header">
                <h4 class="mb-0">Upcoming Appointments</h4>
            </div>
            <div class="card-body">
                <c:if test="${empty appointments}">
                    <p class="text-muted">No upcoming appointments.</p>
                </c:if>
                <c:if test="${not empty appointments}">
                    <div class="table-responsive">
                        <table class="table table-hover">
                            <thead>
                                <tr>
                                    <th>Date</th>
                                    <th>Time</th>
                                    <th>Doctor</th>
                                    <th>Status</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach items="${appointments}" var="appointment">
                                    <tr>
                                        <td>${appointment.appointmentDate}</td>
                                        <td>${appointment.appointmentTime}</td>
                                        <td>${appointment.doctorName}</td>
                                        <td>
                                            <span class="badge bg-${appointment.status == 'Scheduled' ? 'primary' : 
                                                                   appointment.status == 'Completed' ? 'success' : 
                                                                   appointment.status == 'Cancelled' ? 'danger' : 'secondary'}">
                                                ${appointment.status}
                                            </span>
                                        </td>
                                        <td>
                                            <a href="${pageContext.request.contextPath}/appointment/view?id=${appointment.appointmentId}" 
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

        <!-- Recent Medical Records -->
        <div class="card dashboard-card">
            <div class="card-header">
                <h4 class="mb-0">Recent Medical Records</h4>
            </div>
            <div class="card-body">
                <c:if test="${empty medicalRecords}">
                    <p class="text-muted">No medical records found.</p>
                </c:if>
                <c:if test="${not empty medicalRecords}">
                    <div class="table-responsive">
                        <table class="table table-hover">
                            <thead>
                                <tr>
                                    <th>Date</th>
                                    <th>Doctor</th>
                                    <th>Diagnosis</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach items="${medicalRecords}" var="record">
                                    <tr>
                                        <td>${record.createdAt}</td>
                                        <td>${record.doctorName}</td>
                                        <td>${record.diagnosis}</td>
                                        <td>
                                            <a href="${pageContext.request.contextPath}/medical-record/view?id=${record.recordId}" 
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

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>