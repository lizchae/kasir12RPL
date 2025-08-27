package koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {
    private static Connection conn;

    // method untuk koneksi (utama)
    public static Connection getKoneksi() {
        if (conn == null) {
            try {
                // Sesuaikan dengan setting PostgreSQL kamu
                String url = "jdbc:postgresql://localhost:5432/dbrestoran";
                String user = "postgres";     // ganti sesuai username
                String password = "lizazahra26"; // ganti sesuai password

                conn = DriverManager.getConnection(url, user, password);
                System.out.println("✅ Koneksi berhasil ke database!");
            } catch (SQLException e) {
                System.out.println("❌ Koneksi gagal: " + e.getMessage());
            }
        }
        return conn;
    }

    // method utama buat tes koneksi
    public static void main(String[] args) {
        getKoneksi();
    }
}