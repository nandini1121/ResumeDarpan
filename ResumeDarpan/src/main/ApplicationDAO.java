package main;

import java.sql.*;

public class ApplicationDAO {

    public static void apply(String email,
            String company, String title)
            throws SQLException {

        String sql = "INSERT INTO applications "
            + "(student_email, job_id) "
            + "SELECT ?, id FROM jobs "
            + "WHERE company = ? AND title = ? "
            + "ORDER BY id DESC LIMIT 1";

        try (Connection con =
                DatabaseConnection.getConnection();

             PreparedStatement ps =
                con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, company);
            ps.setString(3, title);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                throw new SQLException("Job not found.");
            }
        }
    }
}