package in.leaveManagement.controllers;


import in.leaveManagement.dbConnections.DbConnection;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/register")
public class Register extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PrintWriter out = resp.getWriter();
        resp.setContentType("text/html");

        String name = req.getParameter("name1");
        String username = req.getParameter("username1");
        int age = Integer.parseInt(req.getParameter("age1"));
        String gender = req.getParameter("gender1");
        String email = req.getParameter("email1");
        String password = req.getParameter("password1");
        String role = req.getParameter("role1");


        try {

            Connection connection = DbConnection.getConnection();
            String registerQuery = "INSERT INTO employee VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(registerQuery);

            preparedStatement.setString(1, name);
            preparedStatement.setString(2, username);
            preparedStatement.setInt(3, age);
            preparedStatement.setString(4, gender);
            preparedStatement.setString(5, email);
            preparedStatement.setString(6, password);
            preparedStatement.setString(7, role);

            int count = preparedStatement.executeUpdate();

            if(count > 0){
                resp.getWriter().println("<h3 style='color:green'> Registration SuccessFul </h3>");
                RequestDispatcher requestDispatcher = req.getRequestDispatcher("login.html");
                requestDispatcher.include(req, resp);

            } else {
                resp.getWriter().println("<h3 style='color:red'> Registration SuccessFul </h3>");
                RequestDispatcher requestDispatcher = req.getRequestDispatcher("register.html");
                requestDispatcher.include(req, resp);
            }


        } catch (Exception e) {
            e.printStackTrace();
        }


    }
}
