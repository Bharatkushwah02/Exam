package com.hospital;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseSetup {
    public static void createTables() {
        String createPatients = "CREATE TABLE IF NOT EXISTS patients (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "name VARCHAR(255) NOT NULL," +
                "age INT," +
                "gender VARCHAR(10)," +
                "doctor_id INT," +
                "ward_id INT," +
                "room_id INT," +
                "department_id INT)";

        String createDoctors = "CREATE TABLE IF NOT EXISTS doctors (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "name VARCHAR(255) NOT NULL," +
                "specialization VARCHAR(255)," +
                "department_id INT)";

        String createWards = "CREATE TABLE IF NOT EXISTS wards (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "name VARCHAR(255) NOT NULL," +
                "capacity INT)";

        String createRooms = "CREATE TABLE IF NOT EXISTS rooms (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "room_number VARCHAR(50) NOT NULL," +
                "ward_id INT," +
                "occupied TINYINT(1))";

        String createDepartments = "CREATE TABLE IF NOT EXISTS departments (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "name VARCHAR(255) NOT NULL," +
                "head VARCHAR(255))";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(createPatients);
            stmt.execute(createDoctors);
            stmt.execute(createWards);
            stmt.execute(createRooms);
            stmt.execute(createDepartments);
            insertSampleDataIfEmpty(conn);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void insertSampleDataIfEmpty(Connection conn) throws SQLException {
        if (tableHasRows(conn, "departments") || tableHasRows(conn, "doctors") ||
                tableHasRows(conn, "wards") || tableHasRows(conn, "rooms") ||
                tableHasRows(conn, "patients")) {
            return;
        }

        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("INSERT INTO departments(name, head) VALUES('Cardiology', 'Dr. Kumar')");
            stmt.executeUpdate("INSERT INTO departments(name, head) VALUES('Neurology', 'Dr. Singh')");
            stmt.executeUpdate("INSERT INTO doctors(name, specialization, department_id) VALUES('Dr. Amit', 'Cardiologist', 1)");
            stmt.executeUpdate("INSERT INTO doctors(name, specialization, department_id) VALUES('Dr. Neha', 'Neurologist', 2)");
            stmt.executeUpdate("INSERT INTO wards(name, capacity) VALUES('General Ward', 20)");
            stmt.executeUpdate("INSERT INTO wards(name, capacity) VALUES('ICU Ward', 10)");
            stmt.executeUpdate("INSERT INTO rooms(room_number, ward_id, occupied) VALUES('G101', 1, 0)");
            stmt.executeUpdate("INSERT INTO rooms(room_number, ward_id, occupied) VALUES('I201', 2, 1)");
            stmt.executeUpdate("INSERT INTO patients(name, age, gender, doctor_id, ward_id, room_id, department_id) " +
                    "VALUES('Ravi', 30, 'Male', 1, 1, 1, 1)");
            stmt.executeUpdate("INSERT INTO patients(name, age, gender, doctor_id, ward_id, room_id, department_id) " +
                    "VALUES('Sita', 25, 'Female', 2, 2, 2, 2)");
        }
    }

    private static boolean tableHasRows(Connection conn, String tableName) throws SQLException {
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM " + tableName)) {
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        }
        return false;
    }
}