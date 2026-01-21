package Controller;

import DAO.DoctorDAO;
import DAO.PatientDAO;
import Model.Doctor;
import Model.Patient;
import Model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/doctor/patients")
public class DoctorPatientsController extends HttpServlet {
    private DoctorDAO doctorDAO;
    private PatientDAO patientDAO;

    @Override
    public void init() throws ServletException {
        doctorDAO = new DoctorDAO();
        patientDAO = new PatientDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null || !"doctor".equals(user.getRole())) {
            response.sendRedirect(request.getContextPath() + "/Login.jsp");
            return;
        }

        try {
            Doctor doctor = doctorDAO.getDoctorByUserId(user.getUserId());
            if (doctor == null) {
                request.setAttribute("error", "Doctor profile not found.");
                request.getRequestDispatcher("/error.jsp").forward(request, response);
                return;
            }
            // You need a method like this in your PatientDAO:
            List<Patient> patients = patientDAO.getPatientsByDoctor(doctor.getDoctorId());
            request.setAttribute("patients", patients);
            request.getRequestDispatcher("/doctor/patients.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "An error occurred while loading patients.");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }
}