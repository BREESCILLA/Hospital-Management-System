package Controller;

import DAO.DoctorDAO;
import Model.Doctor;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/doctors/*")
public class AdminDoctorController extends HttpServlet {

	private static final long serialVersionUID = 1L;
	private DoctorDAO doctorDAO;

    @Override
    public void init() throws ServletException {
        doctorDAO = new DoctorDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getPathInfo();
        try {
            if (action == null || "/".equals(action) || "/list".equals(action)) {
                // List all doctors
                List<Doctor> doctors = doctorDAO.getAllDoctors();
                request.setAttribute("doctors", doctors);
                request.getRequestDispatcher("/views/admin/doctors/doctorDashboard.jsp").forward(request, response);
            } else if ("/add".equals(action)) {
                // Show add doctor form
                request.setAttribute("formAction", "add");
                request.getRequestDispatcher("/views/admin/doctors/doctorDashboard.jsp").forward(request, response);
            } else if ("/edit".equals(action)) {
                // Show edit doctor form
                int doctorId = Integer.parseInt(request.getParameter("id"));
                Doctor doctor = doctorDAO.getDoctorById(doctorId);
                request.setAttribute("editDoctor", doctor);
                request.setAttribute("formAction", "edit");
                request.getRequestDispatcher("/views/admin/doctors/doctorDashboard.jsp").forward(request, response);
            } else if ("/view".equals(action)) {
                // View doctor details
                int doctorId = Integer.parseInt(request.getParameter("id"));
                Doctor doctor = doctorDAO.getDoctorById(doctorId);
                request.setAttribute("viewDoctor", doctor);
                request.setAttribute("formAction", "view");
                request.getRequestDispatcher("/views/admin/doctors/doctorDashboard.jsp").forward(request, response);
            } else if ("/delete".equals(action)) {
                // Delete doctor
                int doctorId = Integer.parseInt(request.getParameter("id"));
                doctorDAO.deleteDoctor(doctorId);
                response.sendRedirect(request.getContextPath() + "/admin/doctors");
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error handling doctor operation: " + e.getMessage());
            request.getRequestDispatcher("/views/admin/doctors/doctorDashboard.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getPathInfo();
        try {
            if ("/add".equals(action)) {
                // Add doctor
                int userId = Integer.parseInt(request.getParameter("userId"));
                int departmentId = Integer.parseInt(request.getParameter("departmentId"));
                String specialization = request.getParameter("specialization");
                String qualification = request.getParameter("qualification");
                int experience = Integer.parseInt(request.getParameter("experience"));
                double consultationFee = Double.parseDouble(request.getParameter("consultationFee"));
                Doctor doctor = new Doctor(userId, departmentId, specialization, qualification, experience, consultationFee);
                doctorDAO.addDoctor(doctor);
                response.sendRedirect(request.getContextPath() + "/admin/doctors");
            } else if ("/edit".equals(action)) {
                // Edit doctor
                int doctorId = Integer.parseInt(request.getParameter("id"));
                int departmentId = Integer.parseInt(request.getParameter("departmentId"));
                String specialization = request.getParameter("specialization");
                String qualification = request.getParameter("qualification");
                int experience = Integer.parseInt(request.getParameter("experience"));
                double consultationFee = Double.parseDouble(request.getParameter("consultationFee"));
                Doctor doctor = doctorDAO.getDoctorById(doctorId);
                doctor.setDepartmentId(departmentId);
                doctor.setSpecialization(specialization);
                doctor.setQualification(qualification);
                doctor.setExperience(experience);
                doctor.setConsultationFee(consultationFee);
                doctorDAO.updateDoctor(doctor);
                response.sendRedirect(request.getContextPath() + "/admin/doctors");
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error handling doctor operation: " + e.getMessage());
            request.getRequestDispatcher("/views/admin/doctors/doctorDashboard.jsp").forward(request, response);
        }
    }
} 