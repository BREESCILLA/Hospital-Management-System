package Controller;

import DAO.AppointmentDAO;
import DAO.DoctorDAO;
import Model.Appointment;
import Model.Doctor;
import Model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/doctor/appointments")
public class DoctorAppointmentController extends HttpServlet {
    private AppointmentDAO appointmentDAO;
    private DoctorDAO doctorDAO;

    @Override
    public void init() throws ServletException {
        appointmentDAO = new AppointmentDAO();
        doctorDAO = new DoctorDAO();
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
            List<Appointment> appointments = appointmentDAO.getAppointmentsByDoctor(doctor.getDoctorId());
            request.setAttribute("appointments", appointments);
            request.getRequestDispatcher("/doctor/appointments.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "An error occurred while loading appointments.");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }
}
