package com.skn.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class koneksiDB {
    private static final String URL = "jdbc:mysql://localhost:3306/db_sinergi_kapital?useSSL=false&serverTimezone=Asia/Jakarta";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // Sesuaikan jika MySQL kamu pakai password

    private static Connection koneksi;

    public static Connection getKoneksi() throws SQLException {
        if (koneksi == null || koneksi.isClosed()) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                koneksi = DriverManager.getConnection(URL, USER, PASSWORD);
            } catch (ClassNotFoundException e) {
                throw new SQLException("Driver MySQL tidak ditemukan: " + e.getMessage(), e);
            }
        }
        return koneksi;
    }

    // Tes koneksi cepat sebelum membuat form
    public static void main(String[] args) {
        try (Connection conn = getKoneksi()) {
            System.out.println("Koneksi ke db_manajemen_mitra BERHASIL!");
        } catch (SQLException e) {
            System.err.println("Koneksi GAGAL: " + e.getMessage());
        }
    }
}
