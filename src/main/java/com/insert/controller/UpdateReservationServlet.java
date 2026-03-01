package com.insert.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.insert.dao.ReservationDAO;
import com.insert.model.ReservationBean;

/**
 * Servlet implementation class UpdateReservationServlet
 */
@WebServlet("/UpdateReservationServlet")
public class UpdateReservationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
    public UpdateReservationServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("reservation_id"));
        String guestName = request.getParameter("guestName");
        String address = request.getParameter("address");
        String contact = request.getParameter("contact");
        String roomType = request.getParameter("roomType");
        java.sql.Date checkIn = java.sql.Date.valueOf(request.getParameter("checkIn"));
        java.sql.Date checkOut = java.sql.Date.valueOf(request.getParameter("checkOut"));

        ReservationBean r = new ReservationBean();
        r.setReservationId(id);
        r.setGuestName(guestName);
        r.setAddress(address);
        r.setContact(contact);
        r.setRoomType(roomType);
        r.setCheckIn(checkIn);
        r.setCheckOut(checkOut);
        
  
        ReservationDAO dao = new ReservationDAO();
        boolean success = dao.updateReservation(r);

        if (success) {
            response.sendRedirect(request.getContextPath()
                    + "/ViewReservationServlet?msg=updated");
        } else {
            response.sendRedirect(request.getContextPath()
                    + "/ViewReservationServlet?msg=fail");
        }
	}

}
