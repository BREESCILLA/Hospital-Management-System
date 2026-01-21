<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Hospital Management System - Sign Up</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
        }
        .signup-container {
            max-width: 500px;
            margin: 50px auto;
            padding: 20px;
            background-color: white;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }
        .hospital-logo {
            text-align: center;
            margin-bottom: 30px;
        }
        .hospital-logo h1 {
            color: #0d6efd;
            font-size: 2.5rem;
        }
        .patient-fields, .doctor-fields {
            display: none;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="signup-container">
            <div class="hospital-logo">
                <h1>Hospital MS</h1>
            </div>
            
            <% if (request.getAttribute("error") != null) { %>
                <div class="alert alert-danger" role="alert">
                    <%= request.getAttribute("error") %>
                </div>
            <% } %>
          
            
            <form action="${pageContext.request.contextPath}/auth/showSignup/register" method="post">
                <div class="mb-3">
                    <label for="name" class="form-label">Full Name</label>
                    <input type="text" class="form-control" id="name" name="name" required>
                </div>
                <div class="mb-3">
                    <label for="email" class="form-label">Email address</label>
                    <input type="email" class="form-control" id="email" name="email" required>
                </div>
                <div class="mb-3">
                    <label for="password" class="form-label">Password</label>
                     <input type="password" class="form-control" id="password" name="password" required>
                    <div id="passwordStrength" class="password-strength"></div>
                </div>
                <div class="mb-3">
                    <label for="phone" class="form-label">Phone Number</label>
                    <input type="tel" class="form-control" id="phone" name="phone" required>
                </div>
                <div class="mb-3">
                    <label for="role" class="form-label">Role</label>
                    <select class="form-select" id="role" name="role" required onchange="toggleFields()">
                        <option value="">Select Role</option>
                        <option value="patient">Patient</option>
                        <option value="doctor">Doctor</option>
                        <option value="admin">Admin</option>
                    </select>
                </div>

                <!-- Patient-specific fields -->
                <div id="patientFields" class="patient-fields">
                    <div class="mb-3">
                        <label for="dateOfBirth" class="form-label">Date of Birth</label>
                        <input type="date" class="form-control" id="dateOfBirth" name="dateOfBirth">
                    </div>
                    <div class="mb-3">
                        <label for="gender" class="form-label">Gender</label>
                        <select class="form-select" id="gender" name="gender">
                            <option value="">Select Gender</option>
                            <option value="Male">Male</option>
                            <option value="Female">Female</option>
                            <option value="Other">Other</option>
                        </select>
                    </div>
                    <div class="mb-3">
                        <label for="bloodGroup" class="form-label">Blood Group</label>
                        <select class="form-select" id="bloodGroup" name="bloodGroup">
                            <option value="">Select Blood Group</option>
                            <option value="A+">A+</option>
                            <option value="A-">A-</option>
                            <option value="B+">B+</option>
                            <option value="B-">B-</option>
                            <option value="AB+">AB+</option>
                            <option value="AB-">AB-</option>
                            <option value="O+">O+</option>
                            <option value="O-">O-</option>
                        </select>
                    </div>
                    <div class="mb-3">
                        <label for="address" class="form-label">Address</label>
                        <textarea class="form-control" id="address" name="address" rows="3"></textarea>
                    </div>
                    <div class="mb-3">
                        <label for="medicalHistory" class="form-label">Medical History</label>
                        <textarea class="form-control" id="medicalHistory" name="medicalHistory" rows="3"></textarea>
                    </div>
                </div>

                <!-- Doctor-specific fields -->
                <div id="doctorFields" class="doctor-fields">
                    <div class="mb-3">
                        <label for="departmentId" class="form-label">Department</label>
                        <select class="form-select" id="departmentId" name="departmentId">
                            <option value="">Select Department</option>
                            <c:forEach items="${departments}" var="dept">
                                <option value="${dept.departmentId}">${dept.name}</option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="mb-3">
                        <label for="specialization" class="form-label">Specialization</label>
                        <input type="text" class="form-control" id="specialization" name="specialization">
                    </div>
                    <div class="mb-3">
                        <label for="qualification" class="form-label">Qualification</label>
                        <input type="text" class="form-control" id="qualification" name="qualification">
                    </div>
                    <div class="mb-3">
                        <label for="experience" class="form-label">Years of Experience</label>
                        <input type="number" class="form-control" id="experience" name="experience" min="0">
                    </div>
                    <div class="mb-3">
                        <label for="consultationFee" class="form-label">Consultation Fee</label>
                        <input type="number" class="form-control" id="consultationFee" name="consultationFee" min="0">
                    </div>
                </div>

                <div class="d-grid gap-2">
                    <button type="submit" class="btn btn-primary">Sign Up</button>
                </div>
            </form>
            
            <div class="text-center mt-3">
                <p>Already have an account? <a href="${pageContext.request.contextPath}/Login.jsp">Login</a></p>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
    
    		const passwordInput = document.getElementById('password');
    		const passwordStrength = document.getElementById('passwordStrength');
    		const phoneInput = document.getElementById('phone');
    		
    		passwordInput.addEventListener('input', () => {
                const password = passwordInput.value;
                if (password.length < 5) {
                    passwordStrength.textContent = 'Password must be at least 5 characters';
                } else if (!/[A-Z]/.test(password) || !/[a-z]/.test(password) || !/[0-9]/.test(password)) {
                    passwordStrength.textContent = 'Weak password (add uppercase, lowercase, and numbers)';
                } else {
                    passwordStrength.textContent = 'Strong password';
                    passwordStrength.style.color = 'green';
                }
            });
    
    		 phoneInput.addEventListener('input', () => {
    	            const phone = phoneInput.value;
    	            const phonePattern = /^[0-9]{10}$/;
    	            if (!phonePattern.test(phone)) {
    	                phoneInput.setCustomValidity('Phone number must be 10 digits');
    	            } else {
    	                phoneInput.setCustomValidity('');
    	            }
    	        });
    
    
        function toggleFields() {
            const roleSelect = document.getElementById('role');
            const patientFields = document.getElementById('patientFields');
            const doctorFields = document.getElementById('doctorFields');
            
            // Hide all role-specific fields first
            patientFields.style.display = 'none';
            doctorFields.style.display = 'none';
            
            // Remove required attributes from all fields
            const patientInputs = patientFields.getElementsByTagName('input');
            const patientSelects = patientFields.getElementsByTagName('select');
            const patientTextareas = patientFields.getElementsByTagName('textarea');
            const doctorInputs = doctorFields.getElementsByTagName('input');
            const doctorSelects = doctorFields.getElementsByTagName('select');
            
            // Remove required from patient fields
            for (let input of patientInputs) input.required = false;
            for (let select of patientSelects) select.required = false;
            for (let textarea of patientTextareas) textarea.required = false;
            
            // Remove required from doctor fields
            for (let input of doctorInputs) input.required = false;
            for (let select of doctorSelects) select.required = false;
            
            // Show and set required fields based on role
            if (roleSelect.value === 'patient') {
                patientFields.style.display = 'block';
                for (let input of patientInputs) input.required = true;
                for (let select of patientSelects) select.required = true;
                for (let textarea of patientTextareas) textarea.required = true;
            } else if (roleSelect.value === 'doctor') {
                doctorFields.style.display = 'block';
                for (let input of doctorInputs) input.required = true;
                for (let select of doctorSelects) select.required = true;
            }
        }
        
    </script>
</body>
</html>