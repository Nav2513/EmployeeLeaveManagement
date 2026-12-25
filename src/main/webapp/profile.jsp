<%@ page import="in.leaveManagement.beans.User" %><%--
  Created by IntelliJ IDEA.
  User: Nav
  Date: 12/25/2026
  Time: 7:12 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>profile</title>
</head>
<body>
    <%
        User user = (User) session.getAttribute("session_user");
    %>

    <h2>Profile page</h2> <br/> <br/>
    <h3> Name : <%= user.getName() %></h3>
    <h3> Username : <%= user.getUsername() %></h3>
    <h3> Email : <%= user.getEmail() %></h3>
    <h3> Role : <%= user.getRole() %></h3>
    <br/>
    <br/>
    <a href="applyLeave.jsp">Apply leave</a>
    <br/>
    <br/>
    <a href="logout" >Logout</a>
</body>
</html>
