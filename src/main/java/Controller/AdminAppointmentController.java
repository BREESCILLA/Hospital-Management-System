package Controller;

import DAO.AppointmentDAO;
import Model.Appointment;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;
import java.sql.Time;
import java.util.List;

@WebServlet("/admin/appointments/*")
public class AdminAppointmentController extends HttpServlet {
   
	private static final long serialVersionUID = 1L;
	private AppointmentDAO appointmentDAO;

    @Override
    public void init() throws ServletException {
        appointmentDAO = new AppointmentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getPathInfo();
        try {
            if (action == null || "/".equals(action) || "/list".equals(action)) {
                // List all appointments
                List<Appointment> appointments = appointmentDAO.getAllAppointments();
                request.setAttribute("appointments", appointments);
                request.getRequestDispatcher("/views/admin/appointments/appointmentDashboard.jsp").forward(request, response);
            } else if ("/add".equals(action)) {
                // Show add appointment form
                request.setAttribute("formAction", "add");
                request.getRequestDispatcher("/views/admin/appointments/appointmentDashboard.jsp").forward(request, response);
            } else if ("/edit".equals(action)) {
                // Show edit appointment form
                int appointmentId = Integer.parseInt(request.getParameter("id"));
                Appointment appointment = appointmentDAO.getAppointmentById(appointmentId);
                request.setAttribute("editAppointment", appointment);
                request.setAttribute("formAction", "edit");
                request.getRequestDispatcher("/views/admin/appointments/appointmentDashboard.jsp").forward(request, response);
            } else if ("/view".equals(action)) {
                // View appointment details
                int appointmentId = Integer.parseInt(request.getParameter("id"));
                Appointment appointment = appointmentDAO.getAppointmentById(appointmentId);
                request.setAttribute("viewAppointment", appointment);
                request.setAttribute("formAction", "view");
                request.getRequestDispatcher("/views/admin/appointments/appointmentDashboard.jsp").forward(request, response);
            } else if ("/delete".equals(action)) {
                // Delete appointment
                int appointmentId = Integer.parseInt(request.getParameter("id"));
                appointmentDAO.deleteAppointment(appointmentId);
                response.sendRedirect(request.getContextPath() + "/admin/appointments");
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error: " + e.getClass().getName() + " - " + e.getMessage());
            request.getRequestDispatcher("/views/admin/appointments/appointmentDashboard.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getPathInfo();
        try {
            if ("/add".equals(action)) {
                // Add appointment
                String patientIdStr = request.getParameter("patientId");
                String doctorIdStr = request.getParameter("doctorId");
                String appointmentDateStr = request.getParameter("appointmentDate");
                String appointmentTimeStr = request.getParameter("appointmentTime");

                if (patientIdStr == null || patientIdStr.isEmpty() ||
                    doctorIdStr == null || doctorIdStr.isEmpty() ||
                    appointmentDateStr == null || appointmentDateStr.isEmpty() ||
                    appointmentTimeStr == null || appointmentTimeStr.isEmpty()) {
                    throw new IllegalArgumentException("All fields are required.");
                }

                int patientId = Integer.parseInt(patientIdStr);
                int doctorId = Integer.parseInt(doctorIdStr);
                Date appointmentDate = Date.valueOf(appointmentDateStr);
                if (appointmentTimeStr != null && appointmentTimeStr.length() == 5) { // "HH:mm"
                    appointmentTimeStr += ":00";
                }
                Time appointmentTime = Time.valueOf(appointmentTimeStr);
                String status = request.getParameter("status");
                String notes = request.getParameter("notes");
                Appointment appointment = new Appointment(patientId, doctorId, appointmentDate, appointmentTime, status, notes);
                appointmentDAO.addAppointment(appointment);
                response.sendRedirect(request.getContextPath() + "/admin/appointments");
            } else if ("/edit".equals(action)) {
                // Edit appointment
                int appointmentId = Integer.parseInt(request.getParameter("id"));
                Date appointmentDate = Date.valueOf(request.getParameter("appointmentDate"));
                String appointmentTimeStr = request.getParameter("appointmentTime");
                if (appointmentTimeStr != null && appointmentTimeStr.length() == 5) { // "HH:mm"
                    appointmentTimeStr += ":00";
                }
                Time appointmentTime = Time.valueOf(appointmentTimeStr);
                String status = request.getParameter("status");
                String notes = request.getParameter("notes");
                Appointment appointment = appointmentDAO.getAppointmentById(appointmentId);
                appointment.setAppointmentDate(appointmentDate);
                appointment.setAppointmentTime(appointmentTime);
                appointment.setStatus(status);
                appointment.setNotes(notes);
                appointmentDAO.updateAppointment(appointment);
                response.sendRedirect(request.getContextPath() + "/admin/appointments");
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error: " + e.getClass().getName() + " - " + e.getMessage());
            request.getRequestDispatcher("/views/admin/appointments/appointmentDashboard.jsp").forward(request, response);
        }
    }
} 