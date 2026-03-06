package com.insert.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.insert.dao.BillDao;
import com.insert.model.BillBean;

/**
 * Servlet implementation class GenerateBillServlet
 */
@WebServlet("/GenerateBillServlet")
public class GenerateBillServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GenerateBillServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int reservationId = Integer.parseInt(request.getParameter("reservationId"));
        String guestName = request.getParameter("guestName");
        String contact = request.getParameter("contact");
        String roomType = request.getParameter("roomType");
        java.sql.Date checkIn = java.sql.Date.valueOf(request.getParameter("checkIn"));
        java.sql.Date checkOut = java.sql.Date.valueOf(request.getParameter("checkOut"));
        int days = Integer.parseInt(request.getParameter("days"));
        double amount = Double.parseDouble(request.getParameter("amount"));
        double rate = amount / days;
        
     // 1️⃣ Create BillBean
        BillBean bill = new BillBean();
        bill.setReservation_id(reservationId);
        bill.setGuest_name(guestName);
        bill.setRoom_type(roomType);
        bill.setCheck_in(checkIn);
        bill.setCheck_out(checkOut);
        bill.setDays(days);
        bill.setAmount(amount);

        // 2️⃣ Save bill
        BillDao dao = new BillDao();
        dao.insertBill(bill);
        
        request.setAttribute("reservationId", reservationId);
        request.setAttribute("guestName", guestName);
        request.setAttribute("contact", contact);
        request.setAttribute("roomType", roomType);
        request.setAttribute("checkIn", checkIn);
        request.setAttribute("checkOut", checkOut);
        request.setAttribute("days", days);
        request.setAttribute("amount", amount);
        request.setAttribute("rate", rate);
   
     // Forward to JSP for rendering
        request.getRequestDispatcher("/View/bill_template.jsp").forward(request, response);
	}

}
