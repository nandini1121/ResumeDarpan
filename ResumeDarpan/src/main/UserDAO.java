package main;

import java.sql.*;
import java.security.SecureRandom;
import java.security.MessageDigest;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class UserDAO {

    private static String hashPassword(
            String password, byte[] salt) throws Exception {

        PBEKeySpec spec = new PBEKeySpec(
                password.toCharArray(),
                salt, 600000, 256);

        byte[] hash = SecretKeyFactory
                .getInstance("PBKDF2WithHmacSHA256")
                .generateSecret(spec).getEncoded();

        return Base64.getEncoder().encodeToString(hash);
    }

    public static boolean register(String name,
            String email, String password,
            String role) throws Exception {

        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);

        String storedPassword =
                Base64.getEncoder().encodeToString(salt)
                + ":" + hashPassword(password, salt);

        String sql = "INSERT INTO users "
                + "(name, email, password, role) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con =
                DatabaseConnection.getConnection();

             PreparedStatement ps =
                con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, storedPassword);
            ps.setString(4, role);

            return ps.executeUpdate() > 0;
        }
    }

    public static boolean login(String email,
            String password, String role)
            throws Exception {

        String sql = "SELECT password FROM users "
                + "WHERE email = ? AND role = ?";

        try (Connection con =
                DatabaseConnection.getConnection();

             PreparedStatement ps =
                con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, role);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    String[] parts = rs.getString(
                            "password").split(":");

                    if (parts.length != 2) {
                        return false;
                    }

                    byte[] salt = Base64.getDecoder()
                            .decode(parts[0]);

                    String hash =
                            hashPassword(password, salt);

                    return MessageDigest.isEqual(
                        Base64.getDecoder().decode(hash),
                        Base64.getDecoder().decode(parts[1])
                    );
                }
            }
        }

        return false;
    }
}