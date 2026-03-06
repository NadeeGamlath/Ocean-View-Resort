<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Billing</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
</head>

<body class="bg-light p-4">

<h3 class="mb-4">💳 Generate Bill</h3>

<!-- SEARCH -->
<div class="row mb-3">
    <div class="col-md-8">
        <input type="text" id="searchKey" class="form-control"
               placeholder="Search by Reservation ID / Guest Name / Contact">
    </div>
    <div class="col-md-4">
        <button type="button" id="searchBtn" class="btn btn-primary w-100">
            Search
        </button>
    </div>
</div>

<form action="<%=request.getContextPath()%>/GenerateBillServlet" method="post">

<input type="hidden" name="reservationId" id="reservationId">

<div class="row">
    <div class="col-md-4">
        <label>Guest Name</label>
        <input type="text" name="guestName" id="guestName" class="form-control" readonly>
    </div>
    <div class="col-md-4">
        <label>Contact</label>
        <input type="text" name="contact" id="contact" class="form-control" readonly>
    </div>
    <div class="col-md-4">
        <label>Room Type</label>
        <input type="text" name="roomType" id="roomType" class="form-control" readonly>
    </div>
</div>

<div class="row mt-3">
    <div class="col-md-4">
        <label>Check-In</label>
        <input type="text" name="checkIn" id="checkIn" class="form-control" readonly>
    </div>
    <div class="col-md-4">
        <label>Check-Out</label>
        <input type="text" name="checkOut" id="checkOut" class="form-control" readonly>
    </div>
    <div class="col-md-4">
        <label>Days</label>
        <input type="text" name="days" id="days" class="form-control" readonly>
    </div>
</div>

<div class="mt-3">
    <label>Total Amount (Rs.)</label>
    <input type="text" name="amount" id="amount" class="form-control" readonly>
</div>


<button type="submit" class="btn btn-success mt-4">Generate Bill</button>

</form>

<script>
$("#searchBtn").click(function(){
    let key = $("#searchKey").val().trim();
    if(key === ""){
        alert("Enter search value");
        return;
    }

    $.ajax({
        url: "<%=request.getContextPath()%>/SearchBillingReservationServlet",
        method: "GET",
        data: { q: key },
        success: function(r){
            if(r.error){
                alert("Reservation not found");
                return;
            }
            $("#reservationId").val(r.id);
            $("#guestName").val(r.name);
            $("#contact").val(r.contact);
            $("#roomType").val(r.roomType);
            $("#checkIn").val(r.checkIn);
            $("#checkOut").val(r.checkOut);
            $("#days").val(r.days);
            $("#amount").val(r.amount);
        },
        error: function(){
            alert("Reservation not found");
        }
    });
});
</script>

</body>
</html>
