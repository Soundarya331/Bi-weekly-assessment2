<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<html>
<head><title>Buy Policy</title></head>
<body>

<h2>Confirm Purchase</h2>
<p>Welcome, <%= session.getAttribute("customerName") %></p>

<% String error = (String) request.getAttribute("errorMessage"); %>
<% if (error != null) { %>
    <p style="color:red;"><%= error %></p>
<% } %>

<p>You are about to purchase Policy ID: <strong><%= request.getParameter("policyId") %></strong></p>

<form action="purchase" method="post">
    <input type="hidden" name="action" value="save" />
    <input type="hidden" name="policyId" value="<%= request.getParameter("policyId") %>" />

    <input type="submit" value="Confirm Purchase" />
    &nbsp;
    <a href="policy?action=viewActive">Cancel</a>
</form>

</body>
</html>
