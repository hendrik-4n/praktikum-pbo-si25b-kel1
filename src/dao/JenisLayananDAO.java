package dao;

import config.KoneksiDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.JenisLayanan;

public class JenisLayananDAO {

    public List<JenisLayanan> getAll() throws SQLException {
        List<JenisLayanan> daftar = new ArrayList<>();
        String sql = "SELECT id_jenis, nama_layanan, syarat, deskripsi "
                + "FROM tb_jenis_layanan ORDER BY id_jenis";
        try (Connection c = KoneksiDB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                daftar.add(new JenisLayanan(
                        rs.getInt("id_jenis"),
                        rs.getString("nama_layanan"),
                        rs.getString("syarat"),
                        rs.getString("deskripsi")));
            }
        }
        return daftar;
    }

    public void insert(JenisLayanan jenis) throws SQLException {
        String sql = "INSERT INTO tb_jenis_layanan (nama_layanan, syarat, deskripsi) "
                + "VALUES (?, ?, ?)";
        try (Connection c = KoneksiDB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, jenis.getNamaLayanan());
            ps.setString(2, jenis.getSyarat());
            ps.setString(3, jenis.getDeskripsi());
            ps.executeUpdate();
        }
    }

    public void update(JenisLayanan jenis) throws SQLException {
        String sql = "UPDATE tb_jenis_layanan SET nama_layanan = ?, syarat = ?, "
                + "deskripsi = ? WHERE id_jenis = ?";
        try (Connection c = KoneksiDB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, jenis.getNamaLayanan());
            ps.setString(2, jenis.getSyarat());
            ps.setString(3, jenis.getDeskripsi());
            ps.setInt(4, jenis.getIdJenis());
            ps.executeUpdate();
        }
    }

    public void delete(int idJenis) throws SQLException {
        String sql = "DELETE FROM tb_jenis_layanan WHERE id_jenis = ?";
        try (Connection c = KoneksiDB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, idJenis);
            ps.executeUpdate();
        }
    }
}
