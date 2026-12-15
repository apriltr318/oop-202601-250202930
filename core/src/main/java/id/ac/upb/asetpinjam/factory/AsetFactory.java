package id.ac.upb.asetpinjam.factory;

import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.TingkatRisiko;

/** Minggu 10: pola Factory. Satu pintu untuk membuat aset dari jenisnya. */
public final class AsetFactory {

    private AsetFactory() {
    }

    /**
     * TODO minggu 10: buat aset sesuai jenis. Urutan atribut:
     * RUANG    : [kapasitas]
     * LAPTOP   : [spesifikasi, nomorInventaris]
     * ALAT_LAB : [laboratorium, tingkatRisiko (nama enum TingkatRisiko)]
     * Jumlah atribut salah, angka tidak valid, atau jenis null: IllegalArgumentException.
     */
public static Aset buat(JenisAset jenis, String kode, String nama, String... atribut) {

        if (jenis == null) {
            throw new IllegalArgumentException("Jenis aset tidak boleh null");
        }

        if (atribut == null) {
            throw new IllegalArgumentException("Atribut tidak boleh null");
        }

        return switch (jenis) {

            case RUANG -> {
                if (atribut.length != 1) {
                    throw new IllegalArgumentException(
                            "RUANG membutuhkan 1 atribut: kapasitas");
                }

                try {
                    int kapasitas = Integer.parseInt(atribut[0]);
                    yield new Ruang(kode, nama, kapasitas);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Kapasitas harus berupa angka", e);
                }
            }

            case LAPTOP -> {
                if (atribut.length != 2) {
                    throw new IllegalArgumentException(
                            "LAPTOP membutuhkan 2 atribut: spesifikasi dan nomor inventaris");
                }

                yield new Laptop(kode, nama, atribut[0], atribut[1]);
            }

            case ALAT_LAB -> {
                if (atribut.length != 2) {
                    throw new IllegalArgumentException(
                            "ALAT_LAB membutuhkan 2 atribut: laboratorium dan tingkat risiko");
                }

                try {
                    TingkatRisiko risiko = TingkatRisiko.valueOf(atribut[1]);
                    yield new AlatLab(kode, nama, atribut[0], risiko);
                } catch (IllegalArgumentException e) {
                    throw new IllegalArgumentException("Tingkat risiko tidak valid", e);
                }
            }
        };
    }
}