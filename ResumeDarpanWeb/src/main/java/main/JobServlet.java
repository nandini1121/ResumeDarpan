package main;

import java.io.IOException;
import java.sql.*;
import java.util.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/jobs")
public class JobServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        List<Map<String, String>> jobs = new ArrayList<>();

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/resumedarpan",
                    "root",
                    "YOUR_MYSQL_PASSWORD");

                 PreparedStatement ps = con.prepareStatement(
                    "SELECT company, title, salary, location FROM jobs");

                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Map<String, String> job = new HashMap<>();

                    job.put("company", rs.getString("company"));
                    job.put("title", rs.getString("title"));
                    job.put("salary", rs.getString("salary"));
                    job.put("location", rs.getString("location"));

                    jobs.add(job);
                }
            }

        } catch (Exception e) {

            throw new ServletException(
                    "Unable to load jobs from database", e);
        }

        request.setAttribute("jobs", jobs);

        request.setAttribute("message",
                "Explore Available Jobs");

        request.getRequestDispatcher("/jobs.jsp")
                .forward(request, response);
    }
}