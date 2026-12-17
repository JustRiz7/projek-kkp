package com.skn.dao;

import com.skn.config.koneksiDB;
import com.skn.model.Pengguna;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PenggunaDAO {

    public Pengguna autentikasi(String username, String password) throws SQLException {
        String sql = "SELECT id_pengguna, username, nama_lengkap, role, status_aktif " +
                     "FROM pengguna " +
                     "WHERE username = ? AND password_hash = ? AND status_aktif = 1 " +
                     "LIMIT 1";

        try (Connection conn = koneksiDB.getKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username.trim());
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Pengguna(
                            rs.getInt("id_pengguna"),
                            rs.getString("username"),
                            rs.getString("nama_lengkap"),
                            rs.getString("role"),
                            rs.getInt("status_aktif") == 1
                    );
                }
            }
        }
        return null;
    }
}
