<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="com.policymanagementsystem.dto.PolicyDTO, java.util.List" %>
<html>
<head><title>Available Policies</title></head>
<body>

<h2>Available Policies</h2>

<table border="1" cellpadding="5">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Type</th>
        <th>Premium</th>
        <th>Duration (Months)</th>
        <th>Coverage</th>
        <th>Action</th>
    </tr>

    <%
        List<PolicyDTO> policies = (List<PolicyDTO>) request.getAttribute("policies");
        if (policies != null) {
            for (PolicyDTO p : policies) {
    %>
    <tr>
        <td><%= p.getPolicyId() %></td>
        <td><%= p.getPolicyName() %></td>
        <td><%= p.getPolicyType() %></td>
        <td><%= p.getPremiumAmount() %></td>
        <td><%= p.getDurationMonths() %></td>
        <td><%= p.getCoverageAmount() %></td>
        <td>
            <a href="purchase?action=buy&policyId=<%= p.getPolicyId() %>">Purchase</a>
        </td>
    </tr>
    <%
            }
        }
    %>
</table>

<br>
<a href="policy?action=customerDashboard">Back to Dashboard</a>

</body>
</html>
s