package Controller;

import DAO.AppointmentDAO;
import DAO.PatientDAO;
import Model.Appointment;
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

@WebServlet("/patient/appointments")
public class PatientAppointmentController extends HttpServlet {
    private AppointmentDAO appointmentDAO;
    private PatientDAO patientDAO;

    @Override
    public void init() throws ServletException {
        appointmentDAO = new AppointmentDAO();
        patientDAO = new PatientDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null || !"patient".equals(user.getRole())) {
            response.sendRedirect(request.getContextPath() + "/Login.jsp");
            return;
        }

        try {
            Patient patient = patientDAO.getPatientByUserId(user.getUserId());
            if (patient == null) {
                request.setAttribute("error", "Patient profile not found.");
                request.getRequestDispatcher("/error.jsp").forward(request, response);
                return;
            }
            List<Appointment> appointments = appointmentDAO.getAppointmentsByPatient(patient.getPatientId());
            request.setAttribute("appointments", appointments);
            request.getRequestDispatcher("/patient/appointments.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "An error occurred while loading appointments.");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }
} 