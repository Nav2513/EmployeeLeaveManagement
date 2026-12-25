<%@ page import="in.leaveManagement.beans.User" %><%--
  Created by IntelliJ IDEA.
  User: Nav
  Date: 12/25/2026
  Time: 11:12 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Apply Leave</title>
</head>
<body>
    <h3>Apply Leave</h3> <br/>
    <form action="applyLeave" method="post"> <br/> <br/>
        <select name="leaveType1" required>
            <option value="CASUAL">Casual</option>
            <option value="SICK">Sick</option>
            <option value="EARNED">Earned</option>
        </select>
        From: <input type="date" name="fromDate" required/> <br/> <br/>
        To: <input type="date" name="toDate" required/> <br/> <br/>
        Reason: <input type="text" name="reason1" required/> <br/> <br/>
        <input type="submit">

    </form>
</body>
</html>
