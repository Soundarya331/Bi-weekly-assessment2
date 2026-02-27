<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="com.policymanagementsystem.dto.PurchaseDTO, java.util.List" %>
<html>
<head><title>Purchase History</title></head>
<body>

<h2>Purchase History</h2>
<p>Welcome, <%= session.getAttribute("customerName") %></p>

<% String error = (String) request.getAttribute("errorMessage"); %>
<% if (error != null) { %>
    <p style="color:red;"><%= error %></p>
<% } %>

<table border="1" cellpadding="5">
    <tr>
        <th>Purchase ID</th>
        <th>Policy Name</th>
        <th>Policy Type</th>
        <th>Duration (Months)</th>
        <th>Premium Paid</th>
        <th>Purchase Date</th>
        <th>Status</th>
    </tr>

    <%
        List<PurchaseDTO> purchases = (List<PurchaseDTO>) request.getAttribute("purchases");
        if (purchases != null && !purchases.isEmpty()) {
            for (PurchaseDTO p : purchases) {
    %>
    <tr>
        <td><%= p.getPurchaseId() %></td>
        <td><%= p.getPolicyName() %></td>
        <td><%= p.getPolicyType() %></td>
        <td><%= p.getDurationMonths() %></td>
        <td><%= p.getTotalPremiumPaid() %></td>
        <td><%= p.getPurchaseDate() %></td>
        <td><%= p.getStatus() %></td>
    </tr>
    <%
            }
        } else {
    %>
    <tr>
        <td colspan="7">No purchase history found.</td>
    </tr>
    <% } %>
</table>

<br>
<a href="policy?action=viewActive">Browse Policies</a>&nbsp;&nbsp;
<a href="policy?action=customerDashboard">Back to Dashboard</a>

</body>
</html>
