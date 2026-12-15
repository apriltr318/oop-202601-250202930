package id.ac.upb.asetpinjam.dao;

import id.ac.upb.asetpinjam.exception.DataAksesException;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Kondisi;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.StatusAset;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * Implementasi DAO untuk mengakses tabel aset menggunakan JDBC.
 */
public class JdbcAsetDAO implements AsetDAO {

    private final Supplier<Connection> sumberKoneksi;

    public JdbcAsetDAO(Supplier<Connection> sumberKoneksi) {
        this.sumberKoneksi = sumberKoneksi;
    }

    private static final String KOLOM =
            "kode, nama, jenis, status, kondisi, kapasitas, " +
            "spesifikasi, nomor_inventaris, laboratorium, tingkat_risiko";

    @Override
    public void simpan(Aset aset) {
        String sql = """
                INSERT INTO aset (
                    kode, nama, jenis, status, kondisi,
                    kapasitas, spesifikasi, nomor_inventaris,
                    laboratorium, tingkat_risiko
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection koneksi = sumberKoneksi.get();
             PreparedStatement ps = koneksi.prepareStatement(sql)) {

            ps.setString(1, aset.getKode());
            ps.setString(2, aset.getNama());
            ps.setString(3, aset.getJenis().name());
            ps.setString(4, aset.getStatus().name());
            ps.setString(5, aset.getKondisi().name());

            ps.setNull(6, Types.INTEGER);
            ps.setNull(7, Types.VARCHAR);
            ps.setNull(8, Types.VARCHAR);
            ps.setNull(9, Types.VARCHAR);
            ps.setNull(10, Types.VARCHAR);

            if (aset instanceof Ruang ruang) {
                ps.setInt(6, ruang.getKapasitas());

            } else if (aset instanceof Laptop laptop) {
                ps.setString(7, laptop.getSpesifikasi());
                ps.setString(8, laptop.getNomorInventaris());

            } else if (aset instanceof AlatLab alatLab) {
                ps.setString(9, alatLab.getLaboratorium());
                ps.setString(10, alatLab.getTingkatRisiko().name());

            } else {
                throw new IllegalArgumentException(
                        "Jenis objek aset tidak dikenal");
            }

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal menyimpan aset: " + aset.getKode(), e);
        }
    }

    @Override
    public Optional<Aset> cariByKode(String kode) {
        String sql = "SELECT " + KOLOM + " FROM aset WHERE kode = ?";

        try (Connection koneksi = sumberKoneksi.get();
             PreparedStatement ps = koneksi.prepareStatement(sql)) {

            ps.setString(1, kode);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(dariBaris(rs));
                }

                return Optional.empty();
            }

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal mencari aset: " + kode, e);
        }
    }

    @Override
    public List<Aset> semua() {
        String sql = "SELECT " + KOLOM + " FROM aset ORDER BY kode";
        List<Aset> daftar = new ArrayList<>();

        try (Connection koneksi = sumberKoneksi.get();
             PreparedStatement ps = koneksi.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                daftar.add(dariBaris(rs));
            }

            return daftar;

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal mengambil semua data aset", e);
        }
    }

    @Override
    public void perbarui(Aset aset) {
        String sql = """
                UPDATE aset
                SET nama = ?, status = ?, kondisi = ?
                WHERE kode = ?
                """;

        try (Connection koneksi = sumberKoneksi.get();
             PreparedStatement ps = koneksi.prepareStatement(sql)) {

            ps.setString(1, aset.getNama());
            ps.setString(2, aset.getStatus().name());
            ps.setString(3, aset.getKondisi().name());
            ps.setString(4, aset.getKode());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal memperbarui aset: " + aset.getKode(), e);
        }
    }

    @Override
    public boolean hapus(String kode) {
        String sql = "DELETE FROM aset WHERE kode = ?";

        try (Connection koneksi = sumberKoneksi.get();
             PreparedStatement ps = koneksi.prepareStatement(sql)) {

            ps.setString(1, kode);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new DataAksesException(
                    "Gagal menghapus aset: " + kode, e);
        }
    }

    /**
     * Mengubah satu baris database menjadi objek Aset.
     * Pembuatan objek menggunakan AsetFactory.
     */
    private Aset dariBaris(ResultSet rs) throws SQLException {
        try {
            JenisAset jenis = JenisAset.valueOf(
                    rs.getString("jenis"));

            String[] atribut = switch (jenis) {
                case RUANG -> {
                    int kapasitas = rs.getInt("kapasitas");

                    if (rs.wasNull()) {
                        throw new SQLException(
                                "Kapasitas ruang tidak boleh kosong");
                    }

                    yield new String[]{
                        String.valueOf(kapasitas)
                    };
                }

                case LAPTOP -> new String[]{
                    rs.getString("spesifikasi"),
                    rs.getString("nomor_inventaris")
                };

                case ALAT_LAB -> new String[]{
                    rs.getString("laboratorium"),
                    rs.getString("tingkat_risiko")
                };
            };

            Aset aset = AsetFactory.buat(
                    jenis,
                    rs.getString("kode"),
                    rs.getString("nama"),
                    atribut
            );

            aset.setStatus(
                    StatusAset.valueOf(rs.getString("status")));

            aset.setKondisi(
                    Kondisi.valueOf(rs.getString("kondisi")));

            return aset;

        } catch (IllegalArgumentException | NullPointerException e) {
            throw new SQLException(
                    "Data aset pada database tidak valid", e);
        }
    }
}