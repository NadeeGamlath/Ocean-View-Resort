package com.insert.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.insert.dao.ReservationDAO;
import com.insert.model.ReservationBean;

/**
 * Servlet implementation class ViewReservationServlet
 */
@WebServlet("/ViewReservationServlet")
public class ViewReservationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
  
    public ViewReservationServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("🔹 ViewReservationServlet called");

        ReservationDAO dao = new ReservationDAO();
        List<ReservationBean> reservations = dao.getAllReservations(); // load all reservations

        System.out.println("🔹 Reservations found: " + reservations.size());

        request.setAttribute("reservationList", reservations);
        RequestDispatcher rd = request.getRequestDispatcher("/View/view_reservations.jsp");
        rd.forward(request, response);
	}

	

}
