<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Revenue Report</title>
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">
</head>
<body>

<div class="container mt-4">
    <h2 class="mb-4">📊 Revenue Report</h2>

    <!-- Date Filter Form -->
    <form action="<%= request.getContextPath()%>/RevenueReportServlet" method="get" class="row g-3">
        <div class="col-md-4">
            <label>From Date</label>
            <input type="date" name="fromDate" class="form-control" required>
        </div>
        <div class="col-md-4">
            <label>To Date</label>
            <input type="date" name="toDate" class="form-control" required>
        </div>
        <div class="col-md-4 d-flex align-items-end">
            <button class="btn btn-primary w-100">Generate Report</button>
        </div>
    </form>

    <hr>

    <!-- Show Results -->
    <%
        Integer totalBills = (Integer) request.getAttribute("totalBills");
        Double totalRevenue = (Double) request.getAttribute("totalRevenue");
    %>

    <% if (totalBills != null) { %>
        <div class="row mt-4">
            <div class="col-md-6">
                <div class="card text-bg-success">
                    <div class="card-body">
                        <h5>Total Revenue</h5>
                        <h3>Rs. <%= String.format("%.2f", totalRevenue) %></h3>
                    </div>
                </div>
            </div>

            <div class="col-md-6">
                <div class="card text-bg-info">
                    <div class="card-body">
                        <h5>Total Bills</h5>
                        <h3><%= totalBills %></h3>
                    </div>
                </div>
            </div>
        </div>
    <% } %>
</div>

</body>
</html>
