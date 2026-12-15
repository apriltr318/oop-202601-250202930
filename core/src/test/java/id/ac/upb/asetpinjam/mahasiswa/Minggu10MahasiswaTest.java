
package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import id.ac.upb.asetpinjam.TestSupport;
import id.ac.upb.asetpinjam.denda.DendaFlat;
import id.ac.upb.asetpinjam.denda.DendaProgresif;
import id.ac.upb.asetpinjam.denda.LayananDenda;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.TingkatRisiko;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("week10")
class Minggu10MahasiswaTest {

    // 1. Factory berhasil membuat ruang.
    @Test
    void factoryMembuatRuang() {
        var aset = AsetFactory.buat(
                JenisAset.RUANG, "R-10", "Ruang Kelas", "40");

        assertThat(aset).isInstanceOf(Ruang.class);
        assertThat(((Ruang) aset).getKapasitas()).isEqualTo(40);
    }

    // 2. Factory berhasil membuat laptop.
    @Test
    void factoryMembuatLaptop() {
        var aset = AsetFactory.buat(
                JenisAset.LAPTOP, "L-10", "Laptop", "i7/16GB", "INV-010");

        assertThat(aset).isInstanceOf(Laptop.class);
        assertThat(((Laptop) aset).getNomorInventaris()).isEqualTo("INV-010");
    }

    // 3. Factory berhasil membuat alat laboratorium.
    @Test
    void factoryMembuatAlatLab() {
        var aset = AsetFactory.buat(
                JenisAset.ALAT_LAB, "A-10", "Mikroskop", "Lab Biologi", "TINGGI");

        assertThat(aset).isInstanceOf(AlatLab.class);
        assertThat(((AlatLab) aset).getTingkatRisiko())
                .isEqualTo(TingkatRisiko.TINGGI);
    }

    // 4. Factory menolak jenis aset null.
    @Test
    void factoryMenolakJenisNull() {
        assertThatThrownBy(() ->
                AsetFactory.buat(null, "R-1", "Ruang", "20"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // 5. Factory menolak jumlah atribut yang salah.
    @Test
    void factoryMenolakJumlahAtributSalah() {
        assertThatThrownBy(() ->
                AsetFactory.buat(JenisAset.RUANG, "R-1", "Ruang"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // 6. Factory menolak kapasitas yang bukan angka.
    @Test
    void factoryMenolakKapasitasBukanAngka() {
        assertThatThrownBy(() ->
                AsetFactory.buat(JenisAset.RUANG, "R-1", "Ruang", "besar"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // 7. Factory menolak tingkat risiko yang tidak dikenal.
    @Test
    void factoryMenolakRisikoTidakValid() {
        assertThatThrownBy(() ->
                AsetFactory.buat(
                        JenisAset.ALAT_LAB, "A-1", "Alat", "Lab Kimia", "EKSTREM"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // 8. Layanan denda menggunakan strategi yang diberikan.
    @Test
    void layananDendaMenggunakanStrategiSuntikan() {
        var aset = TestSupport.ruang("R-1");
        var layanan = new LayananDenda((a, hari) -> 42L);

        assertThat(layanan.hitung(aset, 3)).isEqualTo(42L);
    }

    // 9. Layanan denda menolak strategi null.
    @Test
    void layananDendaMenolakStrategiNull() {
        assertThatThrownBy(() -> new LayananDenda(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // 10. Denda flat memberikan hasil yang sama dengan aset.
    @Test
    void dendaFlatSesuaiPerhitunganAset() {
        var aset = TestSupport.ruang("R-2");
        var layanan = new LayananDenda(new DendaFlat());

        assertThat(layanan.hitung(aset, 3))
                .isEqualTo(aset.hitungDenda(3));
    }

    // 11. Denda progresif mengikuti rumus yang ditentukan.
    @Test
    void dendaProgresifSesuaiRumus() {
        var aset = TestSupport.ruang("R-3");
        var layanan = new LayananDenda(new DendaProgresif());

        long flat = aset.hitungDenda(30);
        long progresif = layanan.hitung(aset, 30);

        assertThat(progresif).isEqualTo(flat + (flat * 30 / 30));
        assertThat(progresif).isGreaterThan(flat);
    }
}
