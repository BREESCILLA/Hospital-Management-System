<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Appointment Details</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-4">
    <h2>Appointment Details</h2>
    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>
    <c:if test="${not empty appointment}">
        <div class="card">
            <div class="card-body">
                <p><strong>ID:</strong> ${appointment.appointmentId}</p>
                <p><strong>Doctor:</strong> ${appointment.doctorName}</p>
                <p><strong>Date:</strong> ${appointment.appointmentDate}</p>
                <p><strong>Time:</strong> ${appointment.appointmentTime}</p>
                <p><strong>Status:</strong> ${appointment.status}</p>
                <p><strong>Notes:</strong> ${appointment.notes}</p>
                <a href="${pageContext.request.contextPath}/appointment/list" class="btn btn-secondary">Back to List</a>
            </div>
        </div>
    </c:if>
</div>
</body>
</html> 