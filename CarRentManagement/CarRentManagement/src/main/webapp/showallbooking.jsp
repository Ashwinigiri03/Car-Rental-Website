<%@page import="com.CarRent.Booking"%>
<%@page import="java.util.List"%>
<%@page import="com.CarRent.Car"%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Booked Cars</title>
</head>

<body>

<h1>📋 Booked Cars</h1>

<%
List<Booking> cars = (List<Booking>) request.getAttribute("Booked");
%>

<% if (cars != null && !cars.isEmpty()) {

    for (Booking b : cars) {
        Car c = b.getC();
%>

<div style="width:320px;background:#fff;border-radius:12px;
            padding:20px;box-shadow:0 4px 10px rgba(0,0,0,0.1);
            margin-bottom:20px;">

    <h2 style="color:green;"><%= c.getBrand() %></h2>

    <p><b>Car Number:</b> <%= c.getCarno() %></p>
    <p><b>Owner Name:</b> <%= c.getOwnername() %></p>
    <p><b>Owner Number:</b> <%= c.getOwnerno() %></p>
    <p><b>Price:</b> ₹ <%= c.getPrice() %></p>
    <p><b>Seats:</b> <%= c.getSeats() %></p>
    <p><b>Fuel Type:</b> <%= c.getFuel() %></p>

    <hr>

    <p><b>Customer:</b> <%= b.getCustomerName() %></p>
    <p><b>From:</b> <%= b.getFromDate() %></p>
    <p><b>To:</b> <%= b.getToDate() %></p>
    <p><b>Fare:</b> ₹ <%= b.getFare() %></p>

    <br>

    <!-- DELETE BUTTON -->
    <a href="deleteBooking?id=<%= b.getId() %>"
       style="background:red;color:white;
              padding:8px 12px;
              text-decoration:none;
              border-radius:6px;
              display:inline-block;">
        🗑 DELETE BOOKING
    </a>

</div>

<%
    }

} else {
%>

<p>No bookings found.</p>

<%
}
%>

</body>
</html>