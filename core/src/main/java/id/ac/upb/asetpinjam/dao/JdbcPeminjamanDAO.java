package id.ac.upb.asetpinjam.dao;

import id.ac.upb.asetpinjam.exception.DataAksesException;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * Implementasi DAO untuk mengakses tabel peminjaman menggunakan JDBC.
 */
public class JdbcPeminjamanDAO implements PeminjamanDAO {

    private final Supplier<Connection> sumberKoneksi;
    private final AsetDAO asetDao;

    public JdbcPeminjamanDAO(
            Supplier<Connection> sumberKoneksi,
            AsetDAO asetDao) {
        this.sumberKoneksi = sumberKoneksi;
        this.asetDao = asetDao;
    }

    @Override
    public void simpan(Peminjaman peminjaman) {
        String sql = """
                INSERT INTO peminjaman (
                    id, peminjam_id, aset_kode,
                    mulai, selesai, status
                )
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection koneksi = sumberKoneksi.get();
             PreparedStatement ps = koneksi.prepareStatement(sql)) {

            ps.setString(1, peminjaman.getId());
            ps.setString(2, peminjaman.getPeminjam().id());
            ps.setString(3, peminjaman.getAset().getKode());
            ps.setTimestamp(
                    4, Timestamp.valueOf(peminjaman.getMulai()));
            ps.setTimestamp(
                    5, Timestamp.valueOf(peminjaman.getSelesai()));
            ps.setString(6, peminjaman.getStatus().name());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal menyimpan peminjaman: "
                            + peminjaman.getId(), e);
        }
    }

    @Override
    public Optional<Peminjaman> cariById(String id) {
        String sql = """
                SELECT
                    p.peminjam_id,
                    pm.nama AS peminjam_nama,
                    p.aset_kode,
                    p.mulai,
                    p.selesai,
                    p.status
                FROM peminjaman p
                JOIN peminjam pm ON pm.id = p.peminjam_id
                WHERE p.id = ?
                """;

        String peminjamId;
        String peminjamNama;
        String asetKode;
        LocalDateTime mulai;
        LocalDateTime selesai;
        StatusPeminjaman status;

        try (Connection koneksi = sumberKoneksi.get();
             PreparedStatement ps = koneksi.prepareStatement(sql)) {

            ps.setString(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return Optional.empty();
                }

                peminjamId = rs.getString("peminjam_id");
                peminjamNama = rs.getString("peminjam_nama");
                asetKode = rs.getString("aset_kode");

                mulai = rs.getTimestamp("mulai").toLocalDateTime();
                selesai = rs.getTimestamp("selesai").toLocalDateTime();

                status = StatusPeminjaman.valueOf(
                        rs.getString("status"));
            }

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal mencari peminjaman: " + id, e);
        }

        Aset aset = asetDao.cariByKode(asetKode)
                .orElseThrow(() -> new DataAksesException(
                        "Aset tidak ditemukan: " + asetKode,
                        new SQLException("Referensi aset tidak valid")));

        Peminjam peminjam = new Peminjam(
                peminjamId, peminjamNama);

        Peminjaman hasil = new Peminjaman(
                id, peminjam, aset, mulai, selesai);

        hasil.setStatusDariPenyimpanan(status);

        return Optional.of(hasil);
    }

    @Override
    public boolean perbaruiStatus(
            String id, StatusPeminjaman status) {

        if (status == null) {
            throw new IllegalArgumentException(
                    "Status peminjaman tidak boleh null");
        }

        String sql = """
                UPDATE peminjaman
                SET status = ?
                WHERE id = ?
                """;

        try (Connection koneksi = sumberKoneksi.get();
             PreparedStatement ps = koneksi.prepareStatement(sql)) {

            ps.setString(1, status.name());
            ps.setString(2, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal memperbarui status peminjaman: " + id, e);
        }
    }
}
