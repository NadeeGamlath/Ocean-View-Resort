<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<%@ page import="com.insert.dao.DashboardDao" %>
<%@ page import="com.insert.dao.RoomDao" %>
<%
    String user = (String) session.getAttribute("username");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    RoomDao roomDao = new RoomDao();
    roomDao.updateAvailableRooms();
    DashboardDao dao = new DashboardDao();

    int todayCheckins = dao.getTodayCheckIns();
    int totalReservations = dao.getTotalReservations();

    int singleAvailable = dao.getAvailableRoomsByType("Single");
    int doubleAvailable = dao.getAvailableRoomsByType("Double");
    int deluxeAvailable = dao.getAvailableRoomsByType("Deluxe");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Dashboard - Pahana Edu Bookshop</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
        }
        .dashboard-card {
            border-radius: 15px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
        }
        .shortcut-btn {
            width: 100%;
            padding: 15px;
            font-size: 1.1rem;
            border-radius: 10px;
        }
        .body-padding {
        	padding-top: 1rem;
        	padding-right: 1rem;
        }
        .row {
        	padding-top: 2rem;
        }
    </style>
</head>
<body class="body-padding">

    <h3 class="mb-4">Welcome, <%= user %> 👋</h3>

    <!-- Stats Row -->
    <div class="row mb-4">
        <div class="col-md-4">
            <div class="card dashboard-card bg-primary text-white">
                <div class="card-body">
                    <h5 class="card-title">Today Check-ins</h5>
                    <h2><%= todayCheckins %></h2>
                </div>
            </div>
        </div>
        <div class="col-md-4">
            <div class="card dashboard-card bg-success text-white">
                <div class="card-body">
                    <h5 class="card-title">Total Reservations</h5>
                    <h2><%= totalReservations %></h2>
                </div>
            </div>
        </div>
        <div class="col-md-4">
        <div class="card dashboard-card bg-warning text-dark">
            <div class="card-body">
                <h5>Available Rooms</h5>
                <p>Single: <b><%= singleAvailable %></b></p>
                <p>Double: <b><%= doubleAvailable %></b></p>
                <p>Deluxe: <b><%= deluxeAvailable %></b></p>
            </div>
        </div>
    </div>
    </div>

    <!-- Shortcuts Row -->
    <div class="row mb-4">
        
        <div class="col-md-2">
            <a href="add_reservation.jsp" class="btn btn-outline-success shortcut-btn">Add Reservation</a>
        </div>
        <div class="col-md-2">
            <a href="view_reservation_wrapper.jsp" class="btn btn-outline-info shortcut-btn">View Reservation</a>
        </div>
        <div class="col-md-2">
            <a href="billing.jsp" class="btn btn-outline-warning shortcut-btn">Billing</a>
        </div>
        <div class="col-md-2">
		    <a href="reports.jsp" class="btn btn-outline-danger shortcut-btn">
		        Reports
		    </a>
		</div>
        <div class="col-md-2">
            <a href="help_section.jsp" class="btn btn-outline-dark shortcut-btn">Help</a>
        </div>
    </div>

  
</body>
</html>
