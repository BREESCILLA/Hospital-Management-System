package Controller;

import DAO.AppointmentDAO;
import DAO.DoctorDAO;
import DAO.PatientDAO;
import Model.Appointment;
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
import java.sql.Date;
import java.sql.Time;
import java.util.List;

@WebServlet("/appointment/*")
public class AppointmentController extends HttpServlet {
    
	private static final long serialVersionUID = 1L;
	private AppointmentDAO appointmentDAO;
    private DoctorDAO doctorDAO;
    private PatientDAO patientDAO;

    @Override
    public void init() throws ServletException {
        appointmentDAO = new AppointmentDAO();
        doctorDAO = new DoctorDAO();
        patientDAO = new PatientDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getPathInfo();
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/Login.jsp");
            return;
        }

        try {
            switch (action) {
                case "/new":
                    showNewAppointmentForm(request, response, user);
                    break;
                case "/list":
                    showAppointments(request, response, user);
                    break;
                case "/view":
                    showAppointmentDetails(request, response);
                    break;
                default:
                    response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            request.setAttribute("error", "An error occurred");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getPathInfo();
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/Login.jsp");
            return;
        }

        try {
            switch (action) {
                case "/create":
                    createAppointment(request, response, user);
                    break;
                case "/update":
                    updateAppointment(request, response);
                    break;
                case "/cancel":
                    cancelAppointment(request, response);
                    break;
                default:
                    response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            request.setAttribute("error", "An error occurred");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }

    private void showNewAppointmentForm(HttpServletRequest request, HttpServletResponse response, User user) 
            throws ServletException, IOException {
        try {
            List<Doctor> doctors = doctorDAO.getAllDoctors();
            request.setAttribute("doctors", doctors);
            request.getRequestDispatcher("/appointment/new.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    private void showAppointments(HttpServletRequest request, HttpServletResponse response, User user) 
            throws ServletException, IOException {
        try {
            List<Appointment> appointments;
            if (user.getRole().equals("doctor")) {
                Doctor doctor = doctorDAO.getDoctorByUserId(user.getUserId());
                appointments = appointmentDAO.getAppointmentsByDoctor(doctor.getDoctorId());
            } else if (user.getRole().equals("patient")) {
                Patient patient = patientDAO.getPatientByUserId(user.getUserId());
                appointments = appointmentDAO.getAppointmentsByPatient(patient.getPatientId());
            } else {
                appointments = appointmentDAO.getAllAppointments();
            }
            request.setAttribute("appointments", appointments);
            request.getRequestDispatcher("/appointment/list.jsp").forward(request, response);
        } catch (Exception e) {
        	e.printStackTrace();
            throw new ServletException(e);
        }
    }

    private void showAppointmentDetails(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            int appointmentId = Integer.parseInt(request.getParameter("id"));
            Appointment appointment = appointmentDAO.getAppointmentById(appointmentId);
            if (appointment != null) {
                request.setAttribute("appointment", appointment);
                request.getRequestDispatcher("/appointment/view.jsp").forward(request, response);
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
        	e.printStackTrace();
            throw new ServletException(e);
        }
    }

    private void createAppointment(HttpServletRequest request, HttpServletResponse response, User user) 
            throws ServletException, IOException {
        try {
            Patient patient = patientDAO.getPatientByUserId(user.getUserId());
            int doctorId = Integer.parseInt(request.getParameter("doctorId"));
            Date appointmentDate = Date.valueOf(request.getParameter("appointmentDate"));
            Time appointmentTime = Time.valueOf(request.getParameter("appointmentTime"));
            String notes = request.getParameter("notes");

            Appointment appointment = new Appointment();
            appointment.setPatientId(patient.getPatientId());
            appointment.setDoctorId(doctorId);
            appointment.setAppointmentDate(appointmentDate);
            appointment.setAppointmentTime(appointmentTime);
            appointment.setStatus("Scheduled");
            appointment.setNotes(notes);

            if (appointmentDAO.addAppointment(appointment)) {
                response.sendRedirect(request.getContextPath() + "/appointment/list");
            } else {
                request.setAttribute("error", "Failed to create appointment");
                request.getRequestDispatcher("/appointment/new.jsp").forward(request, response);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    private void updateAppointment(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            int appointmentId = Integer.parseInt(request.getParameter("id"));
            Appointment appointment = appointmentDAO.getAppointmentById(appointmentId);
            
            if (appointment != null) {
                appointment.setAppointmentDate(Date.valueOf(request.getParameter("appointmentDate")));
                appointment.setAppointmentTime(Time.valueOf(request.getParameter("appointmentTime")));
                appointment.setNotes(request.getParameter("notes"));

                if (appointmentDAO.updateAppointment(appointment)) {
                    response.sendRedirect(request.getContextPath() + "/appointment/list");
                } else {
                    request.setAttribute("error", "Failed to update appointment");
                    request.getRequestDispatcher("/appointment/view.jsp").forward(request, response);
                }
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    private void cancelAppointment(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            int appointmentId = Integer.parseInt(request.getParameter("id"));
            Appointment appointment = appointmentDAO.getAppointmentById(appointmentId);
            
            if (appointment != null) {
                appointment.setStatus("Cancelled");
                if (appointmentDAO.updateAppointment(appointment)) {
                    response.sendRedirect(request.getContextPath() + "/appointment/list");
                } else {
                    request.setAttribute("error", "Failed to cancel appointment");
                    request.getRequestDispatcher("/appointment/view.jsp").forward(request, response);
                }
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}