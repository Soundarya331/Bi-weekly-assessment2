<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<html>
<head><title>Customer Registration</title></head>
<body>

<h2>Customer Registration</h2>

<% String error = (String) request.getAttribute("errorMessage"); %>
<% if (error != null) { %>
    <p style="color:red;"><%= error %></p>
<% } %>

<form action="customer" method="post">
    <input type="hidden" name="action" value="save" />

    <label>Name:</label><br>
    <input type="text" name="customerName" required /><br><br>

    <label>Email:</label><br>
    <input type="email" name="email" required /><br><br>

    <label>Phone Number:</label><br>
    <input type="text" name="phoneNumber" required /><br><br>

    <label>Password:</label><br>
    <input type="password" name="password" required /><br><br>

    <input type="submit" value="Register" />

</form>

<br>
<a href="login">Already have an account? Login</a>

</body>
</html>
