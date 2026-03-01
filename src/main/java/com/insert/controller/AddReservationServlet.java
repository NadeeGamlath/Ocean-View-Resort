package com.insert.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.insert.dao.ReservationDAO;
import com.insert.model.ReservationBean;


@WebServlet("/AddReservationServlet")
public class AddReservationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
  
    public AddReservationServlet() {
        super();
        // TODO Auto-generated constructor stub
    }


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ReservationBean r = new ReservationBean();
        r.setGuestName(request.getParameter("guestname"));
        r.setAddress(request.getParameter("address"));
        r.setContact(request.getParameter("contact"));
        r.setRoomType(request.getParameter("roomtype"));
        r.setCheckIn(java.sql.Date.valueOf(request.getParameter("checkin")));
        r.setCheckOut(java.sql.Date.valueOf(request.getParameter("checkout")));


        ReservationDAO dao = new ReservationDAO();
        boolean result = dao.addReservation(r);

        if (result) {
            // SUCCESS → redirect
            request.getSession().setAttribute("successMessage",
                    "Reservation added successfully!");
            response.sendRedirect(request.getContextPath() + "/View/add_reservation.jsp");
        } else {
            
        	request.getSession().setAttribute("errorMessage",
                    "No available rooms for selected room type!");
            response.sendRedirect(request.getContextPath() + "/View/add_reservation.jsp");
        }
	}

}
