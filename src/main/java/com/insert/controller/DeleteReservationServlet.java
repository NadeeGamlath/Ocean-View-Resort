package com.insert.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.insert.dao.ReservationDAO;

/**
 * Servlet implementation class DeleteReservationServlet
 */
@WebServlet("/DeleteReservationServlet")
public class DeleteReservationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DeleteReservationServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String idParam = request.getParameter("reservation_id");
	      
        try {
        	int reservationId = Integer.parseInt(idParam);
        	ReservationDAO dao = new ReservationDAO();
            boolean success = dao.deleteReservation(reservationId);
   

            if (success) {
                // redirect to wrapper that triggers the servlet again
//            	response.sendRedirect(request.getContextPath() + "/View/view_item_wrapper.jsp");
            	request.setAttribute("message", "Reservation deleted successfully!");
            	RequestDispatcher dispatcher = request.getRequestDispatcher("/View/view_reservation_wrapper.jsp");
            	dispatcher.forward(request, response);

            } else {
                response.getWriter().println("Failed to delete item with ID: " + reservationId);
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error deleting : " + e.getMessage());
        }
	}


}
