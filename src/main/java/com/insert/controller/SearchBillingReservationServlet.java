package com.insert.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.insert.dao.BillDao;
import com.insert.dao.DashboardDao;
import com.insert.dao.ReservationDAO;
import com.insert.model.ReservationBean;


@WebServlet("/SearchBillingReservationServlet")
public class SearchBillingReservationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public SearchBillingReservationServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String q = req.getParameter("q");

        BillDao rdao = new BillDao();
        ReservationBean r = rdao.searchBillingReservation(q);

        res.setContentType("application/json");
        if (r == null) {
            res.getWriter().print("{\"error\":\"not found\"}");
            return;
        }

        long days = (r.getCheckOut().getTime() - r.getCheckIn().getTime()) / (1000 * 60 * 60 * 24);
        if(days == 0) days = 1; // minimum 1 day

        double rate = rdao.getRateByType(r.getRoomType());
        double total = days * rate;

        String json = "{"
                + "\"id\":\"" + r.getReservationId() + "\","
                + "\"name\":\"" + r.getGuestName() + "\","
                + "\"contact\":\"" + r.getContact() + "\","
                + "\"roomType\":\"" + r.getRoomType() + "\","
                + "\"checkIn\":\"" + r.getCheckIn() + "\","
                + "\"checkOut\":\"" + r.getCheckOut() + "\","
                + "\"days\":\"" + days + "\","
                + "\"amount\":\"" + total + "\""
                + "}";

        res.getWriter().print(json);
    }

}
