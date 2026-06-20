<%@page import="com.CarRent.Car"%>
<%@page import="java.util.List"%>

<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Available Cars</title>
</head>

<body style="font-family: Arial, sans-serif; background-color: #f4f6f9;">

	<h1 style="text-align: center; color: #333;">🚗 Available Cars</h1>

	<%
	List<Car> cars = (List<Car>) request.getAttribute("availablecars");
	%>

	<div
		style="display: flex; flex-wrap: wrap; justify-content: center; gap: 20px;">

		<%
		if(cars!= null && !cars.isEmpty()){
		for (Car c : cars) {
		%>

		<div
			style="width: 300px; background-color: #ffffff; border-radius: 12px; padding: 20px; box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1); transition: transform 0.3s;">

			<h2 style="color: green; margin-bottom: 10px;">
				<%=c.getBrand()%>
			</h2>

			<p>
				<b>Car Number:</b>
				<%=c.getCarno()%></p>
			<p>
				<b>Owner Name:</b>
				<%=c.getOwnername()%></p>
			<p>
				<b>Owner Number:</b>
				<%=c.getOwnerno()%></p>
			<p>
				<b>Price:</b> ₹
				<%=c.getPrice()%></p>
			<p>
				<b>Seats:</b>
				<%=c.getSeats()%></p>
			<p>
				<b>Fuel Type:</b>
				<%=c.getFuel()%></p>

			<p>
				<b>Status:</b> <span style="color: blue; font-weight: bold;">
					<%=c.getStatus()%>
				</span>
			</p>

			<hr>
			
			<form action="bookCar">
			<!--CUSTOMER DETAILS -->
			Customer Name:<input name="customerName"> <br> <br>
			Customer Mobile:<input name="customerNumber">


			<!-- DATE SELECTION -->
			<div style="margin-top: 15px;">
				<label style="font-weight: bold;">From Date</label> <input
					type="date" name="fromDate"
					style="width: 100%; padding: 8px; margin: 5px 0 10px 0; border: 1px solid #ccc; border-radius: 5px;">

				<label style="font-weight: bold;">To Date</label> <input type="date"
					name="toDate"
					style="width: 100%; padding: 8px; margin-top: 5px; border: 1px solid #ccc; border-radius: 5px;">
			</div> <br>
			ID:<input value="<%=c.getId()%>" name="carId" type="number">
			<br> <br>
				<button
					style="width: 100%; padding: 10px; background-color: blue; color: white; border: none; border-radius: 6px; font-size: 16px; cursor: pointer;"
					>BOOK NOW</button>
			</form>

		</div>

	<%     }
   } else { %>

<p>No Cars found.</p>

<% } %>

	</div>

</body>
</html>