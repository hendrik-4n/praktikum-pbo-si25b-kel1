/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import config.KoneksiDB;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.UserSession;
/**
 *
 * @author Vaulthen
 */
public class AuthDAO {
    public boolean login(String username, String password) throws SQLException {
        String sql = "SELECT id_user, username, salt, password, nama, role "
                   + "FROM tb_users WHERE username = ?";
        try (Connection c = KoneksiDB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next() || !hash(rs.getString("salt") + password)
                        .equals(rs.getString("password"))) {
                    return false;
                }
                UserSession.mulai(rs.getInt("id_user"), rs.getString("username"),
                        rs.getString("nama"), rs.getString("role"));
                return true;
            }
        }
    }

    private String hash(String teks) {
        try {
            byte[] data = MessageDigest.getInstance("SHA-256")
                    .digest(teks.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : data) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }
}
