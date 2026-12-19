package id.ac.upb.asetpinjam.api.aset;

import id.ac.upb.asetpinjam.model.JenisAset;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * Badan permintaan untuk membuat aset. Atribut yang dipakai bergantung pada jenis:
 * RUANG: kapasitas; LAPTOP: spesifikasi, nomorInventaris; ALAT_LAB: laboratorium, tingkatRisiko.
 *
 * <p>Minggu 13: tambahkan anotasi validasi Jakarta (@NotBlank, @NotNull, dan seterusnya) pada komponen record.
 */
public record AsetRequest(
        @NotNull(message = "Jenis aset wajib diisi")
        JenisAset jenis,

        @NotBlank(message = "Kode aset wajib diisi")
        String kode,

        @NotBlank(message = "Nama aset wajib diisi")
        String nama,

        @Positive(message = "Kapasitas harus lebih dari 0")
        Integer kapasitas,

        String spesifikasi,
        String nomorInventaris,
        String laboratorium,
        String tingkatRisiko) {

    @AssertTrue(message = "Kapasitas ruang wajib diisi dan harus lebih dari 0")
    public boolean isKapasitasRuangValid() {
        return jenis != JenisAset.RUANG
                || (kapasitas != null && kapasitas > 0);
    }

    @AssertTrue(message = "Spesifikasi dan nomor inventaris laptop wajib diisi")
    public boolean isLaptopValid() {
        return jenis != JenisAset.LAPTOP
                || (spesifikasi != null && !spesifikasi.isBlank()
                && nomorInventaris != null && !nomorInventaris.isBlank());
    }

    @AssertTrue(message = "Laboratorium dan tingkat risiko alat lab wajib diisi")
    public boolean isAlatLabValid() {
        return jenis != JenisAset.ALAT_LAB
                || (laboratorium != null && !laboratorium.isBlank()
                && tingkatRisiko != null && !tingkatRisiko.isBlank());
    }
}