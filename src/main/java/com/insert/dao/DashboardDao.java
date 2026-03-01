package com.insert.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DashboardDao {
	// Today check-ins
    public int getTodayCheckIns() {
        int count = 0;
        String sql = "SELECT COUNT(*) FROM reservations WHERE check_in = CURDATE()";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) count = rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }

    // Total reservations
    public int getTotalReservations() {
        int count = 0;
        String sql = "SELECT COUNT(*) FROM reservations";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) count = rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }

    // Available rooms by type
    public int getAvailableRoomsByType(String roomType) {
        int count = 0;
        String sql = "SELECT available_rooms FROM rooms WHERE room_type=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, roomType);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                count = rs.getInt("available_rooms");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return count;
    }

}
