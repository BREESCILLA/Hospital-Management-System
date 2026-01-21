package DAO;

import Model.Appointment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAO {
    private static final String DB_URL = "jdbc:mysql://127.0.0.1:8889/hospital_management";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "root";

    public Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    public boolean addAppointment(Appointment appointment) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO appointments (patient_id, doctor_id, appointment_date, appointment_time, status, notes) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, appointment.getPatientId());
            pstmt.setInt(2, appointment.getDoctorId());
            pstmt.setDate(3, appointment.getAppointmentDate());
            pstmt.setTime(4, appointment.getAppointmentTime());
            pstmt.setString(5, appointment.getStatus());
            pstmt.setString(6, appointment.getNotes());

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        }
    }

    public Appointment getAppointmentById(int appointmentId) throws SQLException, ClassNotFoundException {
        String sql = "SELECT a.*, p.user_id as patient_user_id, d.user_id as doctor_user_id, " +
                    "u1.name as patient_name, u1.email as patient_email, u1.phone as patient_phone, " +
                    "u2.name as doctor_name, u2.email as doctor_email, u2.phone as doctor_phone " +
                    "FROM appointments a " +
                    "JOIN patients p ON a.patient_id = p.patient_id " +
                    "JOIN doctors d ON a.doctor_id = d.doctor_id " +
                    "JOIN users u1 ON p.user_id = u1.user_id " +
                    "JOIN users u2 ON d.user_id = u2.user_id " +
                    "WHERE a.appointment_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, appointmentId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Appointment appointment = new Appointment();
                    appointment.setAppointmentId(rs.getInt("appointment_id"));
                    appointment.setPatientId(rs.getInt("patient_id"));
                    appointment.setDoctorId(rs.getInt("doctor_id"));
                    appointment.setAppointmentDate(rs.getDate("appointment_date"));
                    appointment.setAppointmentTime(rs.getTime("appointment_time"));
                    appointment.setStatus(rs.getString("status"));
                    appointment.setNotes(rs.getString("notes"));
                    appointment.setCreatedAt(rs.getString("created_at"));
                    appointment.setDoctorName(rs.getString("doctor_name"));
                    appointment.setPatientName(rs.getString("patient_name"));
                    return appointment;
                }
            }
        }
        return null;
    }

    public boolean updateAppointment(Appointment appointment) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE appointments SET appointment_date = ?, appointment_time = ?, " +
                    "status = ?, notes = ? WHERE appointment_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDate(1, appointment.getAppointmentDate());
            pstmt.setTime(2, appointment.getAppointmentTime());
            pstmt.setString(3, appointment.getStatus());
            pstmt.setString(4, appointment.getNotes());
            pstmt.setInt(5, appointment.getAppointmentId());

            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0;
        }
    }

    public boolean deleteAppointment(int appointmentId) throws SQLException, ClassNotFoundException {
        String sql = "DELETE FROM appointments WHERE appointment_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, appointmentId);
            int rowsDeleted = pstmt.executeUpdate();
            return rowsDeleted > 0;
        }
    }

    public List<Appointment> getAllAppointments() throws SQLException, ClassNotFoundException {
        List<Appointment> appointments = new ArrayList<>();
        String sql = "SELECT a.*, p.user_id as patient_user_id, d.user_id as doctor_user_id, " +
                    "u1.name as patient_name, u1.email as patient_email, u1.phone as patient_phone, " +
                    "u2.name as doctor_name, u2.email as doctor_email, u2.phone as doctor_phone " +
                    "FROM appointments a " +
                    "JOIN patients p ON a.patient_id = p.patient_id " +
                    "JOIN doctors d ON a.doctor_id = d.doctor_id " +
                    "JOIN users u1 ON p.user_id = u1.user_id " +
                    "JOIN users u2 ON d.user_id = u2.user_id";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Appointment appointment = new Appointment();
                appointment.setAppointmentId(rs.getInt("appointment_id"));
                appointment.setPatientId(rs.getInt("patient_id"));
                appointment.setDoctorId(rs.getInt("doctor_id"));
                appointment.setAppointmentDate(rs.getDate("appointment_date"));
                appointment.setAppointmentTime(rs.getTime("appointment_time"));
                appointment.setStatus(rs.getString("status"));
                appointment.setNotes(rs.getString("notes"));
                appointment.setCreatedAt(rs.getString("created_at"));
                appointment.setDoctorName(rs.getString("doctor_name"));
                appointment.setPatientName(rs.getString("patient_name"));
                appointments.add(appointment);
            }
        }
        return appointments;
    }

    public List<Appointment> getAppointmentsByPatient(int patientId) throws SQLException, ClassNotFoundException {
        List<Appointment> appointments = new ArrayList<>();
        String sql = "SELECT a.*, p.user_id as patient_user_id, d.user_id as doctor_user_id, " +
                    "u1.name as patient_name, u1.email as patient_email, u1.phone as patient_phone, " +
                    "u2.name as doctor_name, u2.email as doctor_email, u2.phone as doctor_phone " +
                    "FROM appointments a " +
                    "JOIN patients p ON a.patient_id = p.patient_id " +
                    "JOIN doctors d ON a.doctor_id = d.doctor_id " +
                    "JOIN users u1 ON p.user_id = u1.user_id " +
                    "JOIN users u2 ON d.user_id = u2.user_id " +
                    "WHERE a.patient_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, patientId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Appointment appointment = new Appointment();
                    appointment.setAppointmentId(rs.getInt("appointment_id"));
                    appointment.setPatientId(rs.getInt("patient_id"));
                    appointment.setDoctorId(rs.getInt("doctor_id"));
                    appointment.setAppointmentDate(rs.getDate("appointment_date"));
                    appointment.setAppointmentTime(rs.getTime("appointment_time"));
                    appointment.setStatus(rs.getString("status"));
                    appointment.setNotes(rs.getString("notes"));
                    appointment.setCreatedAt(rs.getString("created_at"));
                    appointment.setDoctorName(rs.getString("doctor_name"));
                    appointment.setPatientName(rs.getString("patient_name"));
                    appointments.add(appointment);
                }
            }
        }
        return appointments;
    }

    public List<Appointment> getAppointmentsByDoctor(int doctorId) throws SQLException, ClassNotFoundException {
        List<Appointment> appointments = new ArrayList<>();
        String sql = "SELECT a.*, p.user_id as patient_user_id, d.user_id as doctor_user_id, " +
                    "u1.name as patient_name, u1.email as patient_email, u1.phone as patient_phone, " +
                    "u2.name as doctor_name, u2.email as doctor_email, u2.phone as doctor_phone " +
                    "FROM appointments a " +
                    "JOIN patients p ON a.patient_id = p.patient_id " +
                    "JOIN doctors d ON a.doctor_id = d.doctor_id " +
                    "JOIN users u1 ON p.user_id = u1.user_id " +
                    "JOIN users u2 ON d.user_id = u2.user_id " +
                    "WHERE a.doctor_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, doctorId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Appointment appointment = new Appointment();
                    appointment.setAppointmentId(rs.getInt("appointment_id"));
                    appointment.setPatientId(rs.getInt("patient_id"));
                    appointment.setDoctorId(rs.getInt("doctor_id"));
                    appointment.setAppointmentDate(rs.getDate("appointment_date"));
                    appointment.setAppointmentTime(rs.getTime("appointment_time"));
                    appointment.setStatus(rs.getString("status"));
                    appointment.setNotes(rs.getString("notes"));
                    appointment.setCreatedAt(rs.getString("created_at"));
                    appointment.setDoctorName(rs.getString("doctor_name"));
                    appointment.setPatientName(rs.getString("patient_name"));
                    appointments.add(appointment);
                }
            }
        }
        return appointments;
    }

    public List<Appointment> getTodayAppointmentsByDoctor(int doctorId) throws SQLException, ClassNotFoundException {
        List<Appointment> appointments = new ArrayList<>();
        String sql = "SELECT a.*, p.user_id as patient_user_id, d.user_id as doctor_user_id, " +
                     "u1.name as patient_name, u1.email as patient_email, u1.phone as patient_phone, " +
                     "u2.name as doctor_name, u2.email as doctor_email, u2.phone as doctor_phone " +
                     "FROM appointments a " +
                     "JOIN patients p ON a.patient_id = p.patient_id " +
                     "JOIN doctors d ON a.doctor_id = d.doctor_id " +
                     "JOIN users u1 ON p.user_id = u1.user_id " +
                     "JOIN users u2 ON d.user_id = u2.user_id " +
                     "WHERE a.doctor_id = ? AND a.appointment_date = CURDATE()";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, doctorId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Appointment appointment = new Appointment();
                    appointment.setAppointmentId(rs.getInt("appointment_id"));
                    appointment.setPatientId(rs.getInt("patient_id"));
                    appointment.setDoctorId(rs.getInt("doctor_id"));
                    appointment.setAppointmentDate(rs.getDate("appointment_date"));
                    appointment.setAppointmentTime(rs.getTime("appointment_time"));
                    appointment.setStatus(rs.getString("status"));
                    appointment.setNotes(rs.getString("notes"));
                    appointment.setCreatedAt(rs.getString("created_at"));
                    appointment.setDoctorName(rs.getString("doctor_name"));
                    appointment.setPatientName(rs.getString("patient_name"));
                    appointments.add(appointment);
                }
            }
        }
        return appointments;
    }

    public List<Appointment> getUpcomingAppointmentsByDoctor(int doctorId) throws SQLException, ClassNotFoundException {
        List<Appointment> appointments = new ArrayList<>();
        String sql = "SELECT a.*, p.user_id as patient_user_id, d.user_id as doctor_user_id, " +
                     "u1.name as patient_name, u1.email as patient_email, u1.phone as patient_phone, " +
                     "u2.name as doctor_name, u2.email as doctor_email, u2.phone as doctor_phone " +
                     "FROM appointments a " +
                     "JOIN patients p ON a.patient_id = p.patient_id " +
                     "JOIN doctors d ON a.doctor_id = d.doctor_id " +
                     "JOIN users u1 ON p.user_id = u1.user_id " +
                     "JOIN users u2 ON d.user_id = u2.user_id " +
                     "WHERE a.doctor_id = ? AND a.appointment_date > CURDATE() " +
                     "ORDER BY a.appointment_date, a.appointment_time";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, doctorId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Appointment appointment = new Appointment();
                    appointment.setAppointmentId(rs.getInt("appointment_id"));
                    appointment.setPatientId(rs.getInt("patient_id"));
                    appointment.setDoctorId(rs.getInt("doctor_id"));
                    appointment.setAppointmentDate(rs.getDate("appointment_date"));
                    appointment.setAppointmentTime(rs.getTime("appointment_time"));
                    appointment.setStatus(rs.getString("status"));
                    appointment.setNotes(rs.getString("notes"));
                    appointment.setCreatedAt(rs.getString("created_at"));
                    appointment.setDoctorName(rs.getString("doctor_name"));
                    appointment.setPatientName(rs.getString("patient_name"));
                    appointments.add(appointment);
                }
            }
        }
        return appointments;
    }


    public int getTotalAppointmentsByDoctor(int doctorId) throws SQLException, ClassNotFoundException {
        String sql = "SELECT COUNT(*) as total FROM appointments WHERE doctor_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, doctorId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total");
                }
            }
        }
        return 0;
    }

    public int getCompletedAppointmentsByDoctor(int doctorId) throws SQLException, ClassNotFoundException {
        String sql = "SELECT COUNT(*) as completed FROM appointments WHERE doctor_id = ? AND status = 'Completed'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, doctorId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("completed");
                }
            }
        }
        return 0;
    }

    
    public int getPendingAppointmentsByDoctor(int doctorId) throws SQLException, ClassNotFoundException {
        String sql = "SELECT COUNT(*) as pending FROM appointments WHERE doctor_id = ? AND status = 'Pending'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, doctorId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("pending");
                }
            }
        }
        return 0;
    }
    
    
    
    
}