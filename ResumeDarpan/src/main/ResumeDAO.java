package main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ResumeDAO {

    public static void saveResume(
            String email,
            String fileName,
            String resumeText,
            String result) throws SQLException {

        String sql = "INSERT INTO resumes "
            + "(student_email, file_name, resume_text, "
            + "screening_result) VALUES (?, ?, ?, ?)";

        try (Connection con =
                DatabaseConnection.getConnection();

             PreparedStatement ps =
                con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, fileName);
            ps.setString(3, resumeText);
            ps.setString(4, result);

            ps.executeUpdate();

            System.out.println("Resume saved to database!");
        }
    }
}