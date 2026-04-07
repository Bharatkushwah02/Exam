package com.hospital;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PatientDAO {
    public void insertPatient(Patient patient) {
        String sql = "INSERT INTO patients(name, age, gender, doctor_id, ward_id, room_id, department_id) VALUES(?,?,?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, patient.getName());
            pstmt.setInt(2, patient.getAge());
            pstmt.setString(3, patient.getGender());
            pstmt.setInt(4, patient.getDoctorId());
            pstmt.setInt(5, patient.getWardId());
            pstmt.setInt(6, patient.getRoomId());
            pstmt.setInt(7, patient.getDepartmentId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updatePatient(Patient patient) {
        String sql = "UPDATE patients SET name=?, age=?, gender=?, doctor_id=?, ward_id=?, room_id=?, department_id=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, patient.getName());
            pstmt.setInt(2, patient.getAge());
            pstmt.setString(3, patient.getGender());
            pstmt.setInt(4, patient.getDoctorId());
            pstmt.setInt(5, patient.getWardId());
            pstmt.setInt(6, patient.getRoomId());
            pstmt.setInt(7, patient.getDepartmentId());
            pstmt.setInt(8, patient.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Patient searchPatient(int id) {
        String sql = "SELECT * FROM patients WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Patient(rs.getInt("id"), rs.getString("name"), rs.getInt("age"), rs.getString("gender"),
                        rs.getInt("doctor_id"), rs.getInt("ward_id"), rs.getInt("room_id"), rs.getInt("department_id"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Patient> getAllPatients() {
        List<Patient> patients = new ArrayList<>();
        String sql = "SELECT * FROM patients";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                patients.add(new Patient(rs.getInt("id"), rs.getString("name"), rs.getInt("age"), rs.getString("gender"),
                        rs.getInt("doctor_id"), rs.getInt("ward_id"), rs.getInt("room_id"), rs.getInt("department_id")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return patients;
    }
}