<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Medical Record Details</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-4">
    <h2>Medical Record Details</h2>
    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>
    <c:if test="${not empty medicalRecord}">
        <div class="card">
            <div class="card-body">
                <p><strong>ID:</strong> ${medicalRecord.recordId}</p>
                <p><strong>Appointment ID:</strong> ${medicalRecord.appointmentId}</p>
                <p><strong>Diagnosis:</strong> ${medicalRecord.diagnosis}</p>
                <p><strong>Prescription:</strong> ${medicalRecord.prescription}</p>
                <p><strong>Notes:</strong> ${medicalRecord.notes}</p>
                <a href="${pageContext.request.contextPath}/medical-record/list" class="btn btn-secondary">Back to List</a>
            </div>
        </div>
    </c:if>
</div>
</body>
</html> 