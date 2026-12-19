
package id.ac.upb.asetpinjam.api.umum;

import java.util.List;

/**
 * Pembungkus generik untuk hasil data yang menggunakan pagination.
 *
 * @param <T> jenis data yang disimpan dalam halaman.
 */
public record Halaman<T>(
        List<T> data,
        int halaman,
        int ukuran,
        long totalData) {

    public Halaman {
        if (data == null) {
            throw new IllegalArgumentException("Data tidak boleh null");
        }
        if (halaman < 0) {
            throw new IllegalArgumentException("Halaman tidak boleh negatif");
        }
        if (ukuran <= 0) {
            throw new IllegalArgumentException("Ukuran harus lebih dari 0");
        }
        if (totalData < 0) {
            throw new IllegalArgumentException("Total data tidak boleh negatif");
        }

        data = List.copyOf(data);
    }

    public int totalHalaman() {
        return (int) ((totalData + ukuran - 1) / ukuran);
    }
}
