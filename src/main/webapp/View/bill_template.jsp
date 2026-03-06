<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%
    SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

Integer reservationIdObj = (Integer) request.getAttribute("reservationId");
if (reservationIdObj == null) return;
int reservationId = reservationIdObj;

    String guestName = (String) request.getAttribute("guestName");
    String contact = (String) request.getAttribute("contact");
    String roomType = (String) request.getAttribute("roomType");
    java.util.Date checkIn = (java.util.Date) request.getAttribute("checkIn");
    java.util.Date checkOut = (java.util.Date) request.getAttribute("checkOut");
    int days = (Integer) request.getAttribute("days");
    double amount = (Double) request.getAttribute("amount");
    double rate = (Double) request.getAttribute("rate");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Bill - Ocean Resort</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 2rem;
            color: #333;
        }
        .bill-header {
            text-align: center;
            margin-bottom: 2rem;
        }
        .bill-header h2 {
            margin-bottom: 0;
        }
        .bill-header p {
            margin: 0;
        }
        .bill-table th, .bill-table td {
            border: 1px solid #ddd;
            padding: 8px;
        }
        .bill-table {
            border-collapse: collapse;
            width: 100%;
            margin-bottom: 1rem;
        }
        .text-right {
            text-align: right;
        }
        .total-row {
            font-weight: bold;
        }
        .print-btn {
            margin-top: 1rem;
        }
        @media print {
            .print-btn { display: none; }
        }
    </style>
</head>
<body>
    <div class="bill-header">
        <h2>Ocean View Resort</h2>
        <p>Bill</p>
        <p><small>Date: <%= new java.util.Date() %></small></p>
    </div>

    <p><strong>Customer:</strong> <%= guestName %> (<%= reservationId %>)</p>
    <p><strong>Contact:</strong> <%= contact %></p>
    <p><strong>Room Type:</strong> <%= roomType %></p>
    <p><strong>Check-in:</strong> <%= sdf.format(checkIn) %> | <strong>Check-out:</strong> <%= sdf.format(checkOut) %> | <strong>Days:</strong> <%= days %></p>

    <table class="bill-table">
        <thead>
            <tr>
                <th>Item/Room</th>
                <th>Rate</th>
                <th>Days</th>
                <th>Subtotal</th>
            </tr>
        </thead>
        <tbody>
            <tr>
                <td><%= roomType %> Room</td>
                <td class="text-right"><%= String.format("%.2f", rate) %></td>
                <td class="text-right"><%= days %></td>
                <td class="text-right"><%= String.format("%.2f", amount) %></td>
            </tr>
            <tr class="total-row">
                <td colspan="3" class="text-right">Total</td>
                <td class="text-right"><%= String.format("%.2f", amount) %></td>
            </tr>
        </tbody>
    </table>

    <button class="btn btn-success print-btn" onclick="window.print()">Print / Save PDF</button>

</body>
</html>
