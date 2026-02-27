<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<html>
<head><title>Customer Dashboard</title></head>
<body>

<h2>Customer Dashboard</h2>
<p>Welcome, <%= session.getAttribute("customerName") %></p>

<hr>

<a href="policy?action=viewActive">View Available Policies</a><br><br>
<a href="purchase?action=history">My Purchase History</a><br><br>

<hr>

<a href="login.jsp">Logout</a>

</body>
</html>
