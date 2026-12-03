
package id.ac.uniska.pbo2.p11;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class CrudAnggotaKonsol {

    // CREATE: menambahkan anggota dan mengembalikan ID dari MySQL.
    static int tambah(String npm, String nama, String prodi, String email)
            throws SQLException {

        String sql = "INSERT INTO anggota (npm, nama, prodi, email) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, npm);
            ps.setString(2, nama);
            ps.setString(3, prodi);
            ps.setString(4, email);

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }

    // READ: menampilkan semua anggota berdasarkan urutan NPM.
    static void tampilkanSemua() throws SQLException {

        String sql = "SELECT npm, nama, prodi FROM anggota ORDER BY npm";

        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n=== DAFTAR ANGGOTA ===");

            while (rs.next()) {
                System.out.printf("%s | %s | %s%n",
                        rs.getString("npm"),
                        rs.getString("nama"),
                        rs.getString("prodi"));
            }
        }
    }

    // READ: mencari anggota berdasarkan sebagian nama.
    static void cariNama(String kata) throws SQLException {

        String sql = "SELECT npm, nama, prodi, email "
                + "FROM anggota WHERE nama LIKE ? ORDER BY nama";

        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + kata + "%");

            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("\n=== HASIL PENCARIAN ===");

                while (rs.next()) {
                    System.out.printf("%s | %s | %s | %s%n",
                            rs.getString("npm"),
                            rs.getString("nama"),
                            rs.getString("prodi"),
                            rs.getString("email"));
                }
            }
        }
    }

    // UPDATE: mengubah email berdasarkan NPM.
    static void ubahEmail(String npm, String emailBaru)
            throws SQLException {

        String sql = "UPDATE anggota SET email = ? WHERE npm = ?";

        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, emailBaru);
            ps.setString(2, npm);

            int baris = ps.executeUpdate();

            System.out.println("\nEmail diubah, baris terpengaruh: " + baris);
        }
    }

    // DELETE: menghapus anggota berdasarkan NPM.
    static void hapusNpm(String npm) throws SQLException {

        String sql = "DELETE FROM anggota WHERE npm = ?";

        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, npm);

            int baris = ps.executeUpdate();

            System.out.println("Anggota dihapus, baris terpengaruh: " + baris);
        }
    }

    public static void main(String[] args) throws SQLException {

        System.out.println("=== CRUD ANGGOTA ===");

        // 1. Menambahkan anggota uji.
        int id = tambah(
                "2410099999",
                "Anggota Uji",
                "Teknik Informatika",
                "uji.anggota@example.com"
        );

        System.out.println("Anggota berhasil ditambahkan dengan ID: " + id);

        // 2. Menampilkan seluruh anggota.
        tampilkanSemua();

        // 3. Mencari anggota berdasarkan nama.
        cariNama("Anggota Uji");

        // 4. Mengubah email anggota uji.
        ubahEmail(
                "2410099999",
                "uji.anggota.baru@example.com"
        );

        // 5. Menghapus anggota uji.
        hapusNpm("2410099999");

        // 6. Mencoba menghapus anggota 2410010001.
        // MySQL dapat menolak jika anggota masih digunakan di tabel peminjaman.
        System.out.println("\n=== UJI FOREIGN KEY ===");

        try {
            hapusNpm("2410010001");
        } catch (SQLException e) {
            System.out.println("Penghapusan ditolak oleh MySQL:");
            System.out.println(e.getMessage());
        }

        System.out.println("\n=== PROGRAM SELESAI ===");
    }
}