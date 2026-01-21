package DAO;

import Model.Doctor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAO {
    private static final String DB_URL = "jdbc:mysql://127.0.0.1:8889/hospital_management";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "root";

    public Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found.", e);
        }
    }

    public boolean addDoctor(Doctor doctor) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO doctors (user_id, department_id, specialization, qualification, experience, consultation_fee) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, doctor.getUserId());
            pstmt.setInt(2, doctor.getDepartmentId());
            pstmt.setString(3, doctor.getSpecialization());
            pstmt.setString(4, doctor.getQualification());
            pstmt.setInt(5, doctor.getExperience());
            pstmt.setDouble(6, doctor.getConsultationFee());

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        }
    }

    public Doctor getDoctorById(int doctorId) throws SQLException, ClassNotFoundException {
        String sql = "SELECT d.*, u.name, u.email, u.phone, dept.name as department_name " +
                    "FROM doctors d " +
                    "JOIN users u ON d.user_id = u.user_id " +
                    "JOIN departments dept ON d.department_id = dept.department_id " +
                    "WHERE d.doctor_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, doctorId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Doctor doctor = new Doctor();
                    doctor.setDoctorId(rs.getInt("doctor_id"));
                    doctor.setUserId(rs.getInt("user_id"));
                    doctor.setDepartmentId(rs.getInt("department_id"));
                    doctor.setSpecialization(rs.getString("specialization"));
                    doctor.setQualification(rs.getString("qualification"));
                    doctor.setExperience(rs.getInt("experience"));
                    doctor.setConsultationFee(rs.getDouble("consultation_fee"));
                    return doctor;
                }
            }
        }
        return null;
    }

    public boolean updateDoctor(Doctor doctor) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE doctors SET department_id = ?, specialization = ?, qualification = ?, " +
                    "experience = ?, consultation_fee = ? WHERE doctor_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, doctor.getDepartmentId());
            pstmt.setString(2, doctor.getSpecialization());
            pstmt.setString(3, doctor.getQualification());
            pstmt.setInt(4, doctor.getExperience());
            pstmt.setDouble(5, doctor.getConsultationFee());
            pstmt.setInt(6, doctor.getDoctorId());

            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0;
        }
    }

    public boolean deleteDoctor(int doctorId) throws SQLException, ClassNotFoundException {
        String sql = "DELETE FROM doctors WHERE doctor_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, doctorId);
            int rowsDeleted = pstmt.executeUpdate();
            return rowsDeleted > 0;
        }
    }

    public List<Doctor> getAllDoctors() throws SQLException, ClassNotFoundException {
        List<Doctor> doctors = new ArrayList<>();
        String sql = "SELECT d.*, u.name, u.email, u.phone, dept.name as department_name " +
                    "FROM doctors d " +
                    "JOIN users u ON d.user_id = u.user_id " +
                    "JOIN departments dept ON d.department_id = dept.department_id";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Doctor doctor = new Doctor();
                doctor.setDoctorId(rs.getInt("doctor_id"));
                doctor.setUserId(rs.getInt("user_id"));
                doctor.setDepartmentId(rs.getInt("department_id"));
                doctor.setSpecialization(rs.getString("specialization"));
                doctor.setQualification(rs.getString("qualification"));
                doctor.setExperience(rs.getInt("experience"));
                doctor.setConsultationFee(rs.getDouble("consultation_fee"));
                doctors.add(doctor);
            }
        }
        return doctors;
    }

    public List<Doctor> getDoctorsByDepartment(int departmentId) throws SQLException, ClassNotFoundException {
        List<Doctor> doctors = new ArrayList<>();
        String sql = "SELECT d.*, u.name, u.email, u.phone, dept.name as department_name " +
                    "FROM doctors d " +
                    "JOIN users u ON d.user_id = u.user_id " +
                    "JOIN departments dept ON d.department_id = dept.department_id " +
                    "WHERE d.department_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, departmentId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Doctor doctor = new Doctor();
                    doctor.setDoctorId(rs.getInt("doctor_id"));
                    doctor.setUserId(rs.getInt("user_id"));
                    doctor.setDepartmentId(rs.getInt("department_id"));
                    doctor.setSpecialization(rs.getString("specialization"));
                    doctor.setQualification(rs.getString("qualification"));
                    doctor.setExperience(rs.getInt("experience"));
                    doctor.setConsultationFee(rs.getDouble("consultation_fee"));
                    doctors.add(doctor);
                }
            }
        }
        return doctors;
    }

    public Doctor getDoctorByUserId(int userId) throws SQLException {
        String sql = "SELECT d.*, u.name, u.email, u.phone, dept.name as department_name " +
                    "FROM doctors d " +
                    "JOIN users u ON d.user_id = u.user_id " +
                    "JOIN departments dept ON d.department_id = dept.department_id " +
                    "WHERE d.user_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Doctor doctor = new Doctor();
                    doctor.setDoctorId(rs.getInt("doctor_id"));
                    doctor.setUserId(rs.getInt("user_id"));
                    doctor.setDepartmentId(rs.getInt("department_id"));
                    doctor.setSpecialization(rs.getString("specialization"));
                    doctor.setQualification(rs.getString("qualification"));
                    doctor.setExperience(rs.getInt("experience"));
                    doctor.setConsultationFee(rs.getDouble("consultation_fee"));
                    doctor.setDepartmentName(rs.getString("department_name"));
                    return doctor;
                }
            }
        }
        return null;
    }
}