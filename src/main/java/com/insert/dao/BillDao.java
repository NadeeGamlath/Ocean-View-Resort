package com.insert.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


import com.insert.model.BillBean;
import com.insert.model.ReservationBean;

public class BillDao {
	private final String JDBC_URL = "jdbc:mysql://localhost:3306/ocean_view_resort";
    private final String JDBC_USER = "root";
    private final String JDBC_PASS = "1234";

    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASS);
    }


    public double getRateByType(String type) {

        String sql = "SELECT rate FROM rooms WHERE room_type=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, type);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("rate");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
    public ReservationBean searchBillingReservation(String q) {

        String sql = "SELECT * FROM reservations WHERE "
                   + "reservation_id=? OR guest_name LIKE ? OR contact LIKE ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, q);
            ps.setString(2, "%" + q + "%");
            ps.setString(3, "%" + q + "%");

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                ReservationBean r = new ReservationBean();
                r.setReservationId(rs.getInt("reservation_id"));
                r.setGuestName(rs.getString("guest_name"));
                r.setContact(rs.getString("contact"));
                r.setRoomType(rs.getString("room_type"));
                r.setCheckIn(rs.getDate("check_in"));
                r.setCheckOut(rs.getDate("check_out"));
                return r;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    public boolean insertBill(BillBean bill) {

        String sql = "INSERT INTO bills "
                   + "(reservation_id, guest_name, room_type, check_in, check_out, days, amount, bill_date) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bill.getReservation_id());
            ps.setString(2, bill.getGuest_name());
            ps.setString(3, bill.getRoom_type());
            ps.setDate(4, bill.getCheck_in());
            ps.setDate(5, bill.getCheck_out());
            ps.setInt(6, bill.getDays());
            ps.setDouble(7, bill.getAmount());
            ps.setTimestamp(8, new java.sql.Timestamp(System.currentTimeMillis()));

            int rows = ps.executeUpdate();
            System.out.println("BILL INSERTED ROWS = " + rows);
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }



}
