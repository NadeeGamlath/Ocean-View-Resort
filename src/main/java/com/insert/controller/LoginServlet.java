package com.insert.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


import com.insert.dao.LoginDao;
import com.insert.dao.RoomDao;
import com.insert.model.LoginBean;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    public LoginServlet() {
        super();
       
    }
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// Create LoginBean object and set values from form
        LoginBean loginBean = new LoginBean();
        loginBean.setUsername(request.getParameter("username"));
        loginBean.setPassword(request.getParameter("password"));

        // Use DAO to validate
        LoginDao dao = new LoginDao();
        boolean isValid = dao.validate(loginBean);
        
        if (isValid) {
        	RoomDao roomDao = new RoomDao();
            roomDao.updateAvailableRooms();

        	// Create session
            HttpSession session = request.getSession();
            session.setAttribute("username", loginBean.getUsername());
            response.sendRedirect(request.getContextPath() + "/View/header.jsp");
            

        } else {
            HttpSession session = request.getSession();
            session.setAttribute("loginError", "Invalid username or password!");
            response.sendRedirect(request.getContextPath() + "/View/login.jsp");
        }
	}

}
