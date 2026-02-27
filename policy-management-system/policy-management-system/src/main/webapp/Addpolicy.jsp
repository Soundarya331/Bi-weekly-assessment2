<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<html>
<head><title>Add Policy</title></head>
<body>

<h2>Add New Policy</h2>

<form action="policy" method="post">
    <input type="hidden" name="action" value="save" />

    <label>Policy Name:</label><br>
    <input type="text" name="policyName" required /><br><br>

    <label>Policy Type:</label><br>
    <select name="policyType">
        <option value="Health">Health</option>
        <option value="Life">Life</option>
        <option value="Vehicle">Vehicle</option>
        <option value="Home">Home</option>
    </select><br><br>

    <label>Premium Amount:</label><br>
    <input type="number" name="premiumAmount" step="0.01" required /><br><br>

    <label>Duration (Months):</label><br>
    <input type="number" name="durationMonths" required /><br><br>

    <label>Coverage Amount:</label><br>
    <input type="number" name="coverageAmount" step="0.01" required /><br><br>

    <input type="submit" value="Save Policy" />

</form>

<br>
<a href="policy?action=adminDashboard">Back to Dashboard</a>

</body>
</html>
