package id.ac.upb.asetpinjam.api.aset;

import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Minggu 12: logika aplikasi di antara controller dan repository.
 * Gunakan AsetFactory dari modul core untuk membuat objek aset (jangan membuat sendiri per jenis di sini).
 */
@Service
public class AsetService {

    private final AsetRepository repository;

    public AsetService(AsetRepository repository) {
        this.repository = repository;
    }

    /**
     * Membuat objek aset dari request, lalu menyimpannya.
     */
    public AsetResponse buat(AsetRequest permintaan) {
        if (permintaan == null) {
            throw new IllegalArgumentException(
                    "Permintaan aset wajib diisi");
        }

        JenisAset jenis = permintaan.jenis();

        if (jenis == null) {
            throw new IllegalArgumentException(
                    "Jenis aset wajib diisi");
        }

        String[] atribut = switch (jenis) {

            case RUANG -> {
                if (permintaan.kapasitas() == null) {
                    throw new IllegalArgumentException(
                            "Kapasitas ruang wajib diisi");
                }

                yield new String[]{
                    String.valueOf(permintaan.kapasitas())
                };
            }

            case LAPTOP -> {
                if (permintaan.spesifikasi() == null
                        || permintaan.spesifikasi().isBlank()
                        || permintaan.nomorInventaris() == null
                        || permintaan.nomorInventaris().isBlank()) {
                    throw new IllegalArgumentException(
                            "Spesifikasi dan nomor inventaris laptop wajib diisi");
                }

                yield new String[]{
                    permintaan.spesifikasi(),
                    permintaan.nomorInventaris()
                };
            }

            case ALAT_LAB -> {
                if (permintaan.laboratorium() == null
                        || permintaan.laboratorium().isBlank()
                        || permintaan.tingkatRisiko() == null
                        || permintaan.tingkatRisiko().isBlank()) {
                    throw new IllegalArgumentException(
                            "Laboratorium dan tingkat risiko wajib diisi");
                }

                yield new String[]{
                    permintaan.laboratorium(),
                    permintaan.tingkatRisiko()
                };
            }
        };

        Aset aset = AsetFactory.buat(
                jenis,
                permintaan.kode(),
                permintaan.nama(),
                atribut
        );

        if (repository.cariByKode(aset.getKode()).isPresent()) {
            throw new AsetSudahAdaException(aset.getKode());
        }

        repository.simpan(aset);

        return AsetResponse.dari(aset);
    }

    /**
     * Mencari aset berdasarkan kode.
     */
    public AsetResponse cari(String kode) {
        Aset aset = repository.cariByKode(kode)
                .orElseThrow(() ->
                        new AsetTidakDitemukanException(kode));

        return AsetResponse.dari(aset);
    }

    /**
     * Mengambil seluruh aset.
     */
    public List<AsetResponse> semua() {
        return repository.semua()
                .stream()
                .map(AsetResponse::dari)
                .toList();
    }

    /**
     * Menghapus aset berdasarkan kode.
     */
    public void hapus(String kode) {
        boolean terhapus = repository.hapus(kode);

        if (!terhapus) {
            throw new AsetTidakDitemukanException(kode);
        }
    }
}