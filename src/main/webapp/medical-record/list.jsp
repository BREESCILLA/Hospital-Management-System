<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Medical Records</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-4">
    <h2>Medical Records</h2>
    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>
    <c:if test="${empty medicalRecords}">
        <div class="alert alert-info">No medical records found.</div>
    </c:if>
    <c:if test="${not empty medicalRecords}">
        <table class="table table-bordered table-hover">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Appointment ID</th>
                    <th>Diagnosis</th>
                    <th>Prescription</th>
                    <th>Notes</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${medicalRecords}" var="record">
                    <tr>
                        <td>${record.recordId}</td>
                        <td>${record.appointmentId}</td>
                        <td>${record.diagnosis}</td>
                        <td>${record.prescription}</td>
                        <td>${record.notes}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/medical-record/view?id=${record.recordId}" class="btn btn-sm btn-info">View</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </c:if>
    <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-secondary">Back to Dashboard</a>
</div>
</body>
</html> 