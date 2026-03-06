package com.insert.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.insert.dao.ReportDao;

/**
 * Servlet implementation class RevenueReportServlet
 */
@WebServlet("/RevenueReportServlet")
public class RevenueReportServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public RevenueReportServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String fromDate = request.getParameter("fromDate");
        String toDate = request.getParameter("toDate");

        ReportDao dao = new ReportDao();

        int totalBills = dao.getTotalBills(fromDate, toDate);
        double totalRevenue = dao.getTotalRevenue(fromDate, toDate);

        request.setAttribute("totalBills", totalBills);
        request.setAttribute("totalRevenue", totalRevenue);

        RequestDispatcher rd = request.getRequestDispatcher("/View/report.jsp");
        rd.forward(request, response);
	}

	

}
