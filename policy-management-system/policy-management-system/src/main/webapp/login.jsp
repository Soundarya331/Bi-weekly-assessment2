<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<html>
<head><title>Login</title></head>
<body>

<h1>Policy Management System</h1>
<h2> Login</h2>

<% String error = (String) request.getAttribute("errorMessage"); %>
<% if (error != null) { %>
    <p style="color:red;"><%= error %></p>
<% } %>

<form action="login" method="post">

    <label>Role:</label><br>
    <select name="role">
        <option value="admin">Admin</option>
        <option value="customer">Customer</option>
    </select><br><br>

    <label>Username:</label><br>
    <input type="text" name="customerName" /><br><br>

    <label>Password:</label><br>
    <input type="password" name="password" /><br><br>

    <input type="submit" value="Login" />

</form>

<br>
<a href="customer?action=register">New Customer? Register here</a>

</body>
</html>
