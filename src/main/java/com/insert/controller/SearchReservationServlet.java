package com.insert.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.insert.dao.ReservationDAO;
import com.insert.model.ReservationBean;

/**
 * Servlet implementation class SearchReservationServlet
 */
@WebServlet("/SearchReservationServlet")
public class SearchReservationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public SearchReservationServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String query = request.getParameter("query");
        List<ReservationBean> reservationList = ReservationDAO.searchReservation(query);

        request.setAttribute("reservationList", reservationList);
        request.setAttribute("message", "Showing results for: " + query);
        request.getRequestDispatcher("/View/view_reservations.jsp").forward(request, response);
	}

}
