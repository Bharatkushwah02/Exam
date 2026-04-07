package com.hospital;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RoomDAO {
    public void insertRoom(Room room) {
        String sql = "INSERT INTO rooms(room_number, ward_id, occupied) VALUES(?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, room.getRoomNumber());
            pstmt.setInt(2, room.getWardId());
            pstmt.setBoolean(3, room.isOccupied());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateRoom(Room room) {
        String sql = "UPDATE rooms SET room_number=?, ward_id=?, occupied=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, room.getRoomNumber());
            pstmt.setInt(2, room.getWardId());
            pstmt.setBoolean(3, room.isOccupied());
            pstmt.setInt(4, room.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Room searchRoom(int id) {
        String sql = "SELECT * FROM rooms WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Room(rs.getInt("id"), rs.getString("room_number"), rs.getInt("ward_id"), rs.getBoolean("occupied"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Room> getAllRooms() {
        List<Room> rooms = new ArrayList<>();
        String sql = "SELECT * FROM rooms";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                rooms.add(new Room(rs.getInt("id"), rs.getString("room_number"), rs.getInt("ward_id"), rs.getBoolean("occupied")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rooms;
    }
}