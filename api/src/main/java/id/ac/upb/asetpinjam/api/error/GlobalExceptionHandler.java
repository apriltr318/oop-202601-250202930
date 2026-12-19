package id.ac.upb.asetpinjam.api.error;

import id.ac.upb.asetpinjam.api.aset.AsetSudahAdaException;
import id.ac.upb.asetpinjam.api.aset.AsetTidakDitemukanException;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Minggu 12-13: satu tempat memetakan exception ke respons HTTP berbentuk KesalahanApi.
 *
 * <p>Pemetaan yang diuji:
 * AsetTidakDitemukanException -> 404; AsetSudahAdaException -> 409;
 * MethodArgumentNotValidException (validasi @Valid) -> 400 dengan "kesalahan" berisi pesan per field;
 * IllegalArgumentException (mis. dari AsetFactory) -> 400.
 *
 * <p>TODO: tambahkan metode @ExceptionHandler untuk masing-masing.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {


    /**
     * Aset tidak ditemukan menghasilkan HTTP 404.
     */
    @ExceptionHandler(AsetTidakDitemukanException.class)
    public ResponseEntity<KesalahanApi> tanganiAsetTidakDitemukan(
            AsetTidakDitemukanException e) {

        KesalahanApi respons = new KesalahanApi(
                HttpStatus.NOT_FOUND.value(),
                e.getMessage(),
                Map.of()
        );

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(respons);
    }

    /**
     * Kesalahan argumen menghasilkan HTTP 400.
     */
    @ExceptionHandler(AsetSudahAdaException.class)
    public ResponseEntity<KesalahanApi> tanganiArgumenTidakSah(
            AsetSudahAdaException e) {

        KesalahanApi respons = new KesalahanApi(
                HttpStatus.CONFLICT.value(),
                e.getMessage(),
                Map.of()
        );

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(respons);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<KesalahanApi> tanganiValidasiGagal(
            MethodArgumentNotValidException e) {

        Map<String, String> kesalahan = new LinkedHashMap<>();

        e.getBindingResult().getFieldErrors().forEach(error ->
                kesalahan.putIfAbsent(
                        error.getField(),
                        error.getDefaultMessage() == null
                                ? "Nilai tidak valid"
                                : error.getDefaultMessage()));

        KesalahanApi respons = new KesalahanApi(
                HttpStatus.BAD_REQUEST.value(),
                "Validasi input gagal",
                kesalahan);

        return ResponseEntity.badRequest().body(respons);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<KesalahanApi> tanganiAsetSudahAda(
            AsetSudahAdaException e) {

        KesalahanApi respons = new KesalahanApi(
                HttpStatus.BAD_REQUEST.value(),
                e.getMessage(),
                Map.of());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respons);
    }
}
