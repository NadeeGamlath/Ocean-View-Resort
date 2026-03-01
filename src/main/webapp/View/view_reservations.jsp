<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.insert.model.ReservationBean" %>
<!DOCTYPE html>
<html>
<head>
    <title>View Items - Pahana Edu Bookshop</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
    <style>
        body {
            background-color: #f8f9fa;
            margin-right: 16px;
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
    <h2 class="mb-4">🏨 Reservation Management</h2>

    <!-- Search bar -->
    <form class="d-flex mb-3" method="get" action="<%= request.getContextPath() %>/SearchReservationServlet">
        <input class="form-control me-2" type="search" name="query" placeholder="Search by Guest Name or Contact">
        <button class="btn btn-primary" type="submit">Search</button>
    </form>
<% String msg = (String) request.getAttribute("message"); %>
<% if (msg != null) { %>
    <div class="alert alert-success alert-dismissible fade show" role="alert">
        <%= msg %>
        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
    </div>
<% } %>

    <!-- Reservation Table -->
    <table class="table table-bordered table-striped">
        <thead class="table-dark">
            <tr>
                <th>ID</th>
                <th>Guest Name</th>
                <th>Contact</th>
                <th>Room Type</th>
                <th>Check-In</th>
                <th>Check-Out</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
        <%
            List<ReservationBean> list = (List<ReservationBean>) request.getAttribute("reservationList");
            if (list != null && !list.isEmpty()) {
                for (ReservationBean r : list) {
        %>
            <tr>
                <td><%= r.getReservationId() %></td>
                <td><%= r.getGuestName() %></td>
                <td><%= r.getContact() %></td>
                <td><%= r.getRoomType() %></td>
                <td><%= r.getCheckIn() %></td>
                <td><%= r.getCheckOut() %></td>
                <td>
                    <button class="btn btn-warning btn-sm" data-bs-toggle="modal" data-bs-target="#editModal"
                        onclick="fillEditForm('<%= r.getReservationId() %>', '<%= r.getGuestName() %>', '<%= r.getAddress() %>', '<%= r.getContact() %>', '<%= r.getRoomType() %>', '<%= r.getCheckIn() %>', '<%= r.getCheckOut() %>')">Edit</button>
                    <a href="<%= request.getContextPath() %>/DeleteReservationServlet?reservation_id=<%= r.getReservationId() %>"
   class="btn btn-danger btn-sm"
   onclick="return confirm('Are you sure?')">
   Delete
</a>


                    
                </td>
            </tr>
        <%  }
            } else { %>
            <tr>
                <td colspan="7" class="text-center text-muted">No reservations found.</td>
            </tr>
        <% } %>
        </tbody>
    </table>
</div>

<!-- Edit Modal -->
<div class="modal fade" id="editModal" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
        <%
			String mg = request.getParameter("msg");
			if ("updated".equals(mg)) {
			%>
			<div class="alert alert-success">Reservation updated successfully!</div>
			<% } %>
        
            <form  action="<%= request.getContextPath() %>/UpdateReservationServlet" method="post">
            
                <div class="modal-header">
                    <h5 class="modal-title">Edit Reservation</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <input type="hidden" name="reservation_id" id="editReservationId">
                    <div class="mb-3">
                        <label class="form-label">Guest Name</label>
                        <input type="text" id="editGuestName" name="guestName" class="form-control">
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Address</label>
                        <input type="text" id="editAddress" name="address" class="form-control">
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Contact</label>
                        <input type="text" id="editContact" name="contact" class="form-control">
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Room Type</label>
                        <select id="editRoomType" name="roomType" class="form-control">
                            <option>Single</option>
                            <option>Double</option>
                            <option>Deluxe</option>
                        </select>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Check-In</label>
                        <input type="date" id="editCheckIn" name="checkIn" class="form-control">
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Check-Out</label>
                        <input type="date" id="editCheckOut" name="checkOut" class="form-control">
                    </div>
                </div>
                <div class="modal-footer">
                    <button type="submit" class="btn btn-success">Update</button>
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                </div>
            </form>
        </div>
    </div>
</div>

<script>
function fillEditForm(id, name, address, contact, roomType, checkIn, checkOut) {
    document.getElementById('editReservationId').value = id;
    document.getElementById('editGuestName').value = name;
    document.getElementById('editAddress').value = address;
    document.getElementById('editContact').value = contact;
    document.getElementById('editRoomType').value = roomType;
    document.getElementById('editCheckIn').value = checkIn;
    document.getElementById('editCheckOut').value = checkOut;
}
</script>

</body>
</html>