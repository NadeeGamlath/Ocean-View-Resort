<%@ page language="java" contentType="text/html; charset=UTF-8"
  pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Add Reservation</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
            margin-right: 16px;
        }
       
        h2 {
 
            margin: 16px 0 25px 0;
        }
        .container {
        	margin-top: 16px;
        	margin-left:0;
        	margin-right:0;
        	padding:0;
        	width:100%;
        }
        .container, .container-lg, .container-md, .container-sm, .container-xl {
        	max-width: 100%;
        }
    </style>
</head>
<body>

<div class="container">
    <h2 class="mb-4">Add Reservation</h2>
<%
    String successMsg = (String) session.getAttribute("successMessage");
    String errorMsg = (String) session.getAttribute("errorMessage");

    if (successMsg != null) {
%>
        <div class="alert alert-success">
            <%= successMsg %>
        </div>
<%
        session.removeAttribute("successMessage");
    }

    if (errorMsg != null) {
%>
        <div class="alert alert-danger">
            <%= errorMsg %>
        </div>
<%
        session.removeAttribute("errorMessage");
    }
%>
	
    <form action="<%= request.getContextPath() %>/AddReservationServlet" method="post">
        <div class="mb-3">
            <label for="guestName" class="form-label">Guest Name</label>
            <input type="text" class="form-control" id="guestName" name="guestname" placeholder="E.g., John Doe" required>
        </div>

        <div class="mb-3">
            <label for="address" class="form-label">Address</label>
            <input type="text" class="form-control" id="address" name="address" placeholder="E.g., 123 Main Street">
        </div>

        <div class="mb-3">
            <label for="contact" class="form-label">Contact Number</label>
            <input type="text" class="form-control" id="contact" name="contact" placeholder="E.g., 0771234567" required pattern="\d{10}" title="Enter 10-digit number">
        </div>

        <div class="mb-3">
            <label for="roomType" class="form-label">Room Type</label>
            <select class="form-control" id="roomType" name="roomtype" required>
                <option value="">Select Room Type</option>
                <option value="Single">Single</option>
                <option value="Double">Double</option>
                <option value="Suite">Deluxe</option>
            </select>
        </div>

        <div class="mb-3">
            <label for="checkin" class="form-label">Check-in Date</label>
            <input type="date" class="form-control" id="checkin" name="checkin" required>
        </div>

        <div class="mb-3">
            <label for="checkout" class="form-label">Check-out Date</label>
            <input type="date" class="form-control" id="checkout" name="checkout" required>
        </div>

        <button type="submit" class="btn btn-success">Add Reservation</button>
        <button type="reset" class="btn btn-secondary">Clear</button>
    </form>
</div>

</body>
</html>