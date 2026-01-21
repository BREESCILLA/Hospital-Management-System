<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin - Appointment Management</title>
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
                        <a class="nav-link" href="${pageContext.request.contextPath}/admin/patients">Patients</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link active" href="${pageContext.request.contextPath}/admin/appointments">Appointments</a>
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
        <h2>Appointment Management</h2>
        <c:if test="${not empty error}">
            <div class="alert alert-danger">${error}</div>
        </c:if>
        <!-- List Appointments -->
        <c:if test="${empty formAction}">
            <a href="${pageContext.request.contextPath}/admin/appointments/add" class="btn btn-warning mb-3">Add Appointment</a>
            <table class="table table-bordered table-hover">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Patient ID</th>
                        <th>Doctor ID</th>
                        <th>Date</th>
                        <th>Time</th>
                        <th>Status</th>
                        <th>Notes</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${appointments}" var="appointment">
                        <tr>
                            <td>${appointment.appointmentId}</td>
                            <td>${appointment.patientId}</td>
                            <td>${appointment.doctorId}</td>
                            <td>${appointment.appointmentDate}</td>
                            <td>${appointment.appointmentTime}</td>
                            <td>${appointment.status}</td>
                            <td>${appointment.notes}</td>
                            <td>
                                <a href="${pageContext.request.contextPath}/admin/appointments/view?id=${appointment.appointmentId}" class="btn btn-sm btn-info">View</a>
                                <a href="${pageContext.request.contextPath}/admin/appointments/edit?id=${appointment.appointmentId}" class="btn btn-sm btn-warning">Edit</a>
                                <a href="${pageContext.request.contextPath}/admin/appointments/delete?id=${appointment.appointmentId}" class="btn btn-sm btn-danger" onclick="return confirm('Are you sure?');">Delete</a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:if>
        <!-- Add/Edit Appointment Form -->
        <c:if test="${formAction == 'add' || formAction == 'edit'}">
       
             <form method="post" action="${pageContext.request.contextPath}/admin/appointments/${formAction}${formAction == 'edit' ? ('?id=').concat(editAppointment.appointmentId) : ''}">  
            
                <div class="mb-3">
                    <label class="form-label">Patient ID</label>
                    <input type="number" class="form-control" name="patientId" value="${editAppointment.patientId}" required />
                </div>
                <div class="mb-3">
                    <label class="form-label">Doctor ID</label>
                    <input type="number" class="form-control" name="doctorId" value="${editAppointment.doctorId}" required />
                </div>
                <div class="mb-3">
                    <label class="form-label">Date</label>
                    <input type="date" class="form-control" name="appointmentDate" value="${editAppointment.appointmentDate}" required />
                </div>
                <div class="mb-3">
                    <label class="form-label">Time</label>
                    <input type="time" class="form-control" name="appointmentTime" value="${editAppointment.appointmentTime}" required />
                </div>
                <div class="mb-3">
                    <label class="form-label">Status</label>
                    <select class="form-control" name="status" required>
                        <option value="Scheduled" ${editAppointment.status == 'Scheduled' ? 'selected' : ''}>Scheduled</option>
                        <option value="Completed" ${editAppointment.status == 'Completed' ? 'selected' : ''}>Completed</option>
                        <option value="Cancelled" ${editAppointment.status == 'Cancelled' ? 'selected' : ''}>Cancelled</option>
                        <option value="No-show" ${editAppointment.status == 'No-show' ? 'selected' : ''}>No-show</option>
                    </select>
                </div>
                <div class="mb-3">
                    <label class="form-label">Notes</label>
                    <textarea class="form-control" name="notes">${editAppointment.notes}</textarea>
                </div>
                <button type="submit" class="btn btn-warning">${formAction == 'add' ? 'Add' : 'Update'} Appointment</button>
                <a href="${pageContext.request.contextPath}/admin/appointments" class="btn btn-secondary">Cancel</a>
            </form>
        </c:if>
        <!-- View Appointment Details -->
        <c:if test="${formAction == 'view'}">
            <div class="card">
                <div class="card-header">Appointment Details</div>
                <div class="card-body">
                    <p><strong>ID:</strong> ${viewAppointment.appointmentId}</p>
                    <p><strong>Patient ID:</strong> ${viewAppointment.patientId}</p>
                    <p><strong>Doctor ID:</strong> ${viewAppointment.doctorId}</p>
                    <p><strong>Date:</strong> ${viewAppointment.appointmentDate}</p>
                    <p><strong>Time:</strong> ${viewAppointment.appointmentTime}</p>
                    <p><strong>Status:</strong> ${viewAppointment.status}</p>
                    <p><strong>Notes:</strong> ${viewAppointment.notes}</p>
                    <a href="${pageContext.request.contextPath}/admin/appointments" class="btn btn-secondary">Back to List</a>
                </div>
            </div>
        </c:if>
    </div>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html> 