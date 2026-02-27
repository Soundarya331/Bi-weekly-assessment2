<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<html>
<head><title>Admin Dashboard</title></head>
<body>

<h2>Admin Dashboard</h2>
<p>Welcome, <%= session.getAttribute("adminName") %></p>

<hr>

<h3>Policy Management</h3>

<a href="policy?action=add">Add New Policy</a><br><br>
<a href="policy?action=viewAll">View All Policies</a><br><br>

<hr>

<a href="logout">Logout</a>

</body>
</html>
