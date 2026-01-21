package Controller;

import DAO.AppointmentDAO;

import DAO.DoctorDAO;
import Model.Appointment;
import Model.Doctor;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/doctor/dashboard/*")
public class DoctorDashboardController extends HttpServlet {
    
	private static final long serialVersionUID = 1L;
	private DoctorDAO doctorDAO;
    private AppointmentDAO appointmentDAO;

    @Override
    public void init() throws ServletException {
        doctorDAO = new DoctorDAO();
        appointmentDAO = new AppointmentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/Login.jsp");
            return;
        }

        String action = request.getPathInfo();
        if (action == null || action.equals("/")) {
            showDashboard(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void showDashboard(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            // Get doctor information
            int userId = ((Model.User) request.getSession().getAttribute("user")).getUserId();
            Doctor doctor = doctorDAO.getDoctorByUserId(userId);
            
          
            
            if (doctor == null) {
                request.setAttribute("error", "Doctor profile not found. Please contact administrator.");
                request.getRequestDispatcher("/error.jsp").forward(request, response);
                return;
            }
            
            
            request.setAttribute("doctor", doctor);

            // Get today's appointments
            List<Appointment> todayAppointments = appointmentDAO.getTodayAppointmentsByDoctor(doctor.getDoctorId());
           

            // Get upcoming appointments
            List<Appointment> upcomingAppointments = appointmentDAO.getUpcomingAppointmentsByDoctor(doctor.getDoctorId());
           

            // Get appointment statistics
            int totalAppointments = appointmentDAO.getTotalAppointmentsByDoctor(doctor.getDoctorId());
            int completedAppointments = appointmentDAO.getCompletedAppointmentsByDoctor(doctor.getDoctorId());
            int pendingAppointments = appointmentDAO.getPendingAppointmentsByDoctor(doctor.getDoctorId());

            request.setAttribute("totalAppointments", totalAppointments);
            request.setAttribute("completedAppointments", completedAppointments);
            request.setAttribute("pendingAppointments", pendingAppointments);
            request.setAttribute("todayAppointments", todayAppointments);
            request.setAttribute("upcomingAppointments", upcomingAppointments);

            // Forward to dashboard view
            request.getRequestDispatcher("/views/doctor/dashboard.jsp").forward(request, response);
        } catch (Exception e) {
        	 e.printStackTrace();
            request.setAttribute("error", "An error occurred: " + e.getMessage());
         //   request.getRequestDispatcher("/views/doctor/dashboard.jsp").forward(request, response);
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }
} 