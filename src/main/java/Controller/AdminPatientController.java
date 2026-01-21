package Controller;

import DAO.PatientDAO;
import Model.Patient;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;
import java.util.List;

@WebServlet("/admin/patients/*")
public class AdminPatientController extends HttpServlet {
   
	private static final long serialVersionUID = 1L;
	private PatientDAO patientDAO;

    @Override
    public void init() throws ServletException {
        patientDAO = new PatientDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getPathInfo();
        try {
            if (action == null || "/".equals(action) || "/list".equals(action)) {
                // List all patients
                List<Patient> patients = patientDAO.getAllPatients();
                request.setAttribute("patients", patients);
                request.getRequestDispatcher("/views/admin/patients/patientDashboard.jsp").forward(request, response);
            } else if ("/add".equals(action)) {
                // Show add patient form
                request.setAttribute("formAction", "add");
                request.getRequestDispatcher("/views/admin/patients/patientDashboard.jsp").forward(request, response);
            } else if ("/edit".equals(action)) {
                // Show edit patient form
                int patientId = Integer.parseInt(request.getParameter("id"));
                Patient patient = patientDAO.getPatientById(patientId);
                request.setAttribute("editPatient", patient);
                request.setAttribute("formAction", "edit");
                request.getRequestDispatcher("/views/admin/patients/patientDashboard.jsp").forward(request, response);
            } else if ("/view".equals(action)) {
                // View patient details
                int patientId = Integer.parseInt(request.getParameter("id"));
                Patient patient = patientDAO.getPatientById(patientId);
                request.setAttribute("viewPatient", patient);
                request.setAttribute("formAction", "view");
                request.getRequestDispatcher("/views/admin/patients/patientDashboard.jsp").forward(request, response);
            } else if ("/delete".equals(action)) {
                // Delete patient
                int patientId = Integer.parseInt(request.getParameter("id"));
                patientDAO.deletePatient(patientId);
                response.sendRedirect(request.getContextPath() + "/admin/patients");
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error handling patient operation: " + e.getMessage());
            request.getRequestDispatcher("/views/admin/patients/patientDashboard.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getPathInfo();
        try {
            if ("/add".equals(action)) {
                // Add patient
                int userId = Integer.parseInt(request.getParameter("userId"));
                Date dateOfBirth = Date.valueOf(request.getParameter("dateOfBirth"));
                String gender = request.getParameter("gender");
                String bloodGroup = request.getParameter("bloodGroup");
                String address = request.getParameter("address");
                String medicalHistory = request.getParameter("medicalHistory");
                Patient patient = new Patient(userId, dateOfBirth, gender, bloodGroup, address, medicalHistory);
                patientDAO.addPatient(patient);
                response.sendRedirect(request.getContextPath() + "/admin/patients");
            } else if ("/edit".equals(action)) {
                // Edit patient
                int patientId = Integer.parseInt(request.getParameter("id"));
                Date dateOfBirth = Date.valueOf(request.getParameter("dateOfBirth"));
                String gender = request.getParameter("gender");
                String bloodGroup = request.getParameter("bloodGroup");
                String address = request.getParameter("address");
                String medicalHistory = request.getParameter("medicalHistory");
                Patient patient = patientDAO.getPatientById(patientId);
                patient.setDateOfBirth(dateOfBirth);
                patient.setGender(gender);
                patient.setBloodGroup(bloodGroup);
                patient.setAddress(address);
                patient.setMedicalHistory(medicalHistory);
                patientDAO.updatePatient(patient);
                response.sendRedirect(request.getContextPath() + "/admin/patients");
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error handling patient operation: " + e.getMessage());
            request.getRequestDispatcher("/views/admin/patients/patientDashboard.jsp").forward(request, response);
        }
    }
} 