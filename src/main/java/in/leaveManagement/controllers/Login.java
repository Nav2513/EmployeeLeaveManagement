package in.leaveManagement.controllers;

import in.leaveManagement.beans.User;
import in.leaveManagement.dbConnections.DbConnection;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/login")
public class Login extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
            PrintWriter out = resp.getWriter();
            resp.setContentType("text/html");

            String username = req.getParameter("username1");
            String password = req.getParameter("password1");

            try {
                Connection connection = DbConnection.getConnection();
                String loginQuery = "SELECT * FROM employee where username = ? and password = ?";
                PreparedStatement preparedStatement = connection.prepareStatement(loginQuery);

                preparedStatement.setString(1, username);
                preparedStatement.setString(2, password);

                ResultSet resultSet = preparedStatement.executeQuery();

                if(resultSet.next()){
                    User user = new User();

                    user.setName(resultSet.getString("name"));
                    user.setEmail(resultSet.getString("email"));
                    user.setUsername(resultSet.getString("username"));
                    user.setRole(resultSet.getString("role"));

                    HttpSession session = req.getSession();
                    session.setAttribute("session_user", user);


                    RequestDispatcher requestDispatcher = req.getRequestDispatcher("/profile.jsp");
                    requestDispatcher.forward(req, resp);

                } else {
                    out.println("<h3 style='color:red'> Login Failure </h3>");
                    RequestDispatcher rd = req.getRequestDispatcher("/login.html");
                    rd.include(req, resp);
                }


            } catch (Exception e){
                e.printStackTrace();
            }
    }
}
