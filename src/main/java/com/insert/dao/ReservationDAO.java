package com.insert.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.insert.model.ReservationBean;

public class ReservationDAO {

    private final String JDBC_URL = "jdbc:mysql://localhost:3306/ocean_view_resort";
    private final String JDBC_USER = "root";
    private final String JDBC_PASS = "1234";

    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASS);
    }

    public boolean addReservation(ReservationBean r) {
        boolean success = false;

        String checkSql =
            "SELECT available_rooms FROM rooms WHERE room_type = ?";

        String insertSql =
            "INSERT INTO reservations (guest_name, address, contact, room_type, check_in, check_out) " +
            "VALUES (?, ?, ?, ?, ?, ?)";

        String updateSql =
            "UPDATE rooms SET available_rooms = available_rooms - 1 " +
            "WHERE room_type = ? AND available_rooms > 0";

        try (Connection con = getConnection()) {

            con.setAutoCommit(false); //  start transaction

            // 1️ Check availability
            try (PreparedStatement psCheck = con.prepareStatement(checkSql)) {
                psCheck.setString(1, r.getRoomType());
                ResultSet rs = psCheck.executeQuery();

                if (!rs.next() || rs.getInt("available_rooms") <= 0) {
                    con.rollback();
                    return false; // no rooms available
                }
            }

            // 2️ Insert reservation
            try (PreparedStatement psInsert = con.prepareStatement(insertSql)) {
                psInsert.setString(1, r.getGuestName());
                psInsert.setString(2, r.getAddress());
                psInsert.setString(3, r.getContact());
                psInsert.setString(4, r.getRoomType());
                psInsert.setDate(5, r.getCheckIn());
                psInsert.setDate(6, r.getCheckOut());

                psInsert.executeUpdate();
            }

            // 3️ Reduce available rooms
            try (PreparedStatement psUpdate = con.prepareStatement(updateSql)) {
                psUpdate.setString(1, r.getRoomType());
                psUpdate.executeUpdate();
            }

            con.commit(); //  everything ok
            success = true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return success;
    }


   // View all reservations
    public List<ReservationBean> getAllReservations() {
        List<ReservationBean> list = new ArrayList<>();
        String sql = "SELECT * FROM reservations";
        try (
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {
            while (rs.next()) {
            	ReservationBean r = new ReservationBean();
            	r.setReservationId(rs.getInt("reservation_id"));
                r.setGuestName(rs.getString("guest_name"));
                r.setAddress(rs.getString("address"));
                r.setContact(rs.getString("contact"));
                r.setRoomType(rs.getString("room_type"));
                r.setCheckIn(rs.getDate("check_in"));
                r.setCheckOut(rs.getDate("check_out"));
                list.add(r);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    // Search Items
    public static List<ReservationBean> searchReservation(String query) {
        List<ReservationBean> items = new ArrayList<>();

        try (
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/ocean_view_resort", "root", "1234");
            PreparedStatement ps = conn.prepareStatement(
                "SELECT * FROM reservations WHERE guest_name LIKE ? OR contact LIKE ?"
            )
        ) {
            ps.setString(1, "%" + query + "%");
            ps.setString(2, "%" + query + "%");

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
            	ReservationBean r = new ReservationBean();
            	r.setReservationId(rs.getInt("reservation_id"));
                r.setGuestName(rs.getString("guest_name"));
                r.setAddress(rs.getString("address"));
                r.setContact(rs.getString("contact"));
                r.setRoomType(rs.getString("room_type"));
                r.setCheckIn(rs.getDate("check_in"));
                r.setCheckOut(rs.getDate("check_out"));
                items.add(r);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return items;
    }
    

    // Update reservation
//    public boolean updateReservation(ReservationBean r) {
//        boolean updated = false;
//        String sql = "UPDATE reservations SET guest_name=?, address=?, contact=?, room_type=?, check_in=?, check_out=? WHERE reservation_id=?";
//        try (Connection con = getConnection();
//             PreparedStatement ps = con.prepareStatement(sql)) {
//
//            ps.setString(1, r.getGuestName());
//            ps.setString(2, r.getAddress());
//            ps.setString(3, r.getContact());
//            ps.setString(4, r.getRoomType());
//            ps.setDate(5, r.getCheckIn());
//            ps.setDate(6, r.getCheckOut());
//            ps.setInt(7, r.getReservationId());
//
//            updated = ps.executeUpdate() > 0;
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return updated;
//    }
    public boolean updateReservation(ReservationBean r) {
        boolean updated = false;
        String getOldRoomSql = "SELECT room_type FROM reservations WHERE reservation_id=?";
        String updateReservationSql = "UPDATE reservations SET guest_name=?, address=?, contact=?, room_type=?, check_in=?, check_out=? WHERE reservation_id=?";
        String adjustRoomSql = "UPDATE rooms SET available_rooms = available_rooms + ? WHERE room_type=?";

        try (Connection con = getConnection()) {
            con.setAutoCommit(false); // Transaction start

            // 1️⃣ Get old room type
            String oldRoomType = null;
            try (PreparedStatement psOld = con.prepareStatement(getOldRoomSql)) {
                psOld.setInt(1, r.getReservationId());
                try (ResultSet rs = psOld.executeQuery()) {
                    if (rs.next()) {
                        oldRoomType = rs.getString("room_type");
                    }
                }
            }

            // 2️⃣ Update reservation
            try (PreparedStatement psUpdate = con.prepareStatement(updateReservationSql)) {
                psUpdate.setString(1, r.getGuestName());
                psUpdate.setString(2, r.getAddress());
                psUpdate.setString(3, r.getContact());
                psUpdate.setString(4, r.getRoomType());
                psUpdate.setDate(5, r.getCheckIn());
                psUpdate.setDate(6, r.getCheckOut());
                psUpdate.setInt(7, r.getReservationId());

                updated = psUpdate.executeUpdate() > 0;
            }

            // 3️⃣ Adjust rooms if type changed
            if (!r.getRoomType().equals(oldRoomType)) {
                try (PreparedStatement psAdjust = con.prepareStatement(adjustRoomSql)) {
                    // Increase old type
                    psAdjust.setInt(1, 1); 
                    psAdjust.setString(2, oldRoomType);
                    psAdjust.executeUpdate();

                    // Decrease new type
                    psAdjust.setInt(1, -1); 
                    psAdjust.setString(2, r.getRoomType());
                    psAdjust.executeUpdate();
                }
            }

            con.commit(); // Transaction end

        } catch (Exception e) {
            e.printStackTrace();
        }

        return updated;
    }


    // Delete reservation
    public boolean deleteReservation(int reservationId) {
        boolean deleted = false;
        String sql = "DELETE FROM reservations WHERE reservation_id=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, reservationId);
            deleted = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return deleted;
    }
    
    

}
