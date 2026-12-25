package in.leaveManagement.controllers;

import in.leaveManagement.beans.User;
import in.leaveManagement.dbConnections.DbConnection;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/applyLeave")
public class MyRequests extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        User user = session == null ? null : (User) session.getAttribute("session_user");

        if(user == null){
            resp.sendRedirect("login.html");
            return;
        }

        String query = "INSERT INTO leave_request (username, leave_type, from_date, to_date, reason)"+ "VALUES (?, ?," +
                " ?, ?, ?)";

        try {
            Connection connection = DbConnection.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(query);

            preparedStatement.setString(1, user.getUsername());
            preparedStatement.setString(2, req.getParameter("leaveType1"));
            preparedStatement.setDate(3, java.sql.Date.valueOf(req.getParameter("fromDate")));
            preparedStatement.setDate(4, java.sql.Date.valueOf(req.getParameter("toDate")));
            preparedStatement.setString(5, req.getParameter("reason1"));
            preparedStatement.executeUpdate();

            resp.sendRedirect("profile.jsp");

        } catch (Exception e){
            throw new ServletException("Could not apply for leave", e);
        }
    }
}
