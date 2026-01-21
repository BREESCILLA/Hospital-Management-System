package Controller;

import DAO.AppointmentDAO;

import DAO.DoctorDAO;
import DAO.MedicalRecordDAO;
import DAO.PatientDAO;
import Model.MedicalRecord;
import Model.User;
import Model.Doctor;
import Model.Patient;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/medical-record/*")
public class MedicalRecordController extends HttpServlet {
    private MedicalRecordDAO medicalRecordDAO;
    private AppointmentDAO appointmentDAO;
    private DoctorDAO doctorDAO;
    private PatientDAO patientDAO;

    @Override
    public void init() throws ServletException {
        medicalRecordDAO = new MedicalRecordDAO();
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
                    showNewMedicalRecordForm(request, response, user);
                    break;
                case "/list":
                    showMedicalRecords(request, response, user);
                    break;
                case "/view":
                    showMedicalRecordDetails(request, response);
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
                    createMedicalRecord(request, response, user);
                    break;
                case "/update":
                    updateMedicalRecord(request, response);
                    break;
                default:
                    response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            request.setAttribute("error", "An error occurred");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }

    private void showNewMedicalRecordForm(HttpServletRequest request, HttpServletResponse response, User user) 
            throws ServletException, IOException {
        try {
            int appointmentId = Integer.parseInt(request.getParameter("appointmentId"));
            request.setAttribute("appointmentId", appointmentId);
            request.getRequestDispatcher("/medical-record/new.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    private void showMedicalRecords(HttpServletRequest request, HttpServletResponse response, User user) 
            throws ServletException, IOException {
        try {
            List<MedicalRecord> medicalRecords;
            if (user.getRole().equals("doctor")) {
                Doctor doctor = doctorDAO.getDoctorByUserId(user.getUserId());
                medicalRecords = medicalRecordDAO.getMedicalRecordsByDoctor(doctor.getDoctorId());
            } else if (user.getRole().equals("patient")) {
                Patient patient = patientDAO.getPatientByUserId(user.getUserId());
                medicalRecords = medicalRecordDAO.getMedicalRecordsByPatient(patient.getPatientId());
            } else {
                medicalRecords = medicalRecordDAO.getAllMedicalRecords();
            }
            request.setAttribute("medicalRecords", medicalRecords);
            request.getRequestDispatcher("/medical-record/list.jsp").forward(request, response);
        } catch (Exception e) {
        	e.printStackTrace();
            throw new ServletException(e);
        }
    }

    private void showMedicalRecordDetails(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            int recordId = Integer.parseInt(request.getParameter("id"));
            MedicalRecord medicalRecord = medicalRecordDAO.getMedicalRecordById(recordId);
            if (medicalRecord != null) {
                request.setAttribute("medicalRecord", medicalRecord);
                request.getRequestDispatcher("/medical-record/view.jsp").forward(request, response);
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    private void createMedicalRecord(HttpServletRequest request, HttpServletResponse response, User user) 
            throws ServletException, IOException {
        try {
            int appointmentId = Integer.parseInt(request.getParameter("appointmentId"));
            String diagnosis = request.getParameter("diagnosis");
            String prescription = request.getParameter("prescription");
            String notes = request.getParameter("notes");

            MedicalRecord medicalRecord = new MedicalRecord();
            medicalRecord.setAppointmentId(appointmentId);
            medicalRecord.setDiagnosis(diagnosis);
            medicalRecord.setPrescription(prescription);
            medicalRecord.setNotes(notes);

            if (medicalRecordDAO.addMedicalRecord(medicalRecord)) {
                response.sendRedirect(request.getContextPath() + "/medical-record/list");
            } else {
                request.setAttribute("error", "Failed to create medical record");
                request.getRequestDispatcher("/medical-record/new.jsp").forward(request, response);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    private void updateMedicalRecord(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        try {
            int recordId = Integer.parseInt(request.getParameter("id"));
            MedicalRecord medicalRecord = medicalRecordDAO.getMedicalRecordById(recordId);
            
            if (medicalRecord != null) {
                medicalRecord.setDiagnosis(request.getParameter("diagnosis"));
                medicalRecord.setPrescription(request.getParameter("prescription"));
                medicalRecord.setNotes(request.getParameter("notes"));

                if (medicalRecordDAO.updateMedicalRecord(medicalRecord)) {
                    response.sendRedirect(request.getContextPath() + "/medical-record/list");
                } else {
                    request.setAttribute("error", "Failed to update medical record");
                    request.getRequestDispatcher("/medical-record/view.jsp").forward(request, response);
                }
            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}