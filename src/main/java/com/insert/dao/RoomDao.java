package com.insert.dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;
import java.time.LocalDate;

import com.insert.dao.DBConnection;

public class RoomDao {

	public void updateAvailableRooms() {

	    String updateSql = "UPDATE rooms r " +
	            "JOIN reservations res ON r.room_type = res.room_type " +
	            "SET r.available_rooms = r.available_rooms + 1 " +
	            "WHERE res.checkout_date < CURDATE()";

//	    String deleteSql = "DELETE FROM reservations WHERE checkout_date < CURDATE()";

	    try (Connection con = DBConnection.getConnection()) {

	        //  Update available rooms
	        PreparedStatement ps1 = con.prepareStatement(updateSql);
	        ps1.executeUpdate();

	        // Remove expired reservations (important!)
//	        PreparedStatement ps2 = con.prepareStatement(deleteSql);
//	        ps2.executeUpdate();

	        System.out.println("Expired rooms updated successfully!");

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
}