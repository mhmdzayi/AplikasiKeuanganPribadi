package app;

import view.FormKeuanganPribadi;

/**
 * Ini adalah kelas Main, titik masuk (entry point) utama aplikasi.
 * Tugasnya hanya satu: membuat dan menampilkan jendela (form) utama.
 */
public class Main {

    /**
     * Metode main yang dieksekusi pertama kali saat program dijalankan.
     * @param args Argumen baris perintah (tidak digunakan di sini).
     */
    public static void main(String[] args) {
        // Membuat instance baru (objek) dari FormKeuanganPribadi
        // dan membuatnya terlihat (visible) di layar.
        new FormKeuanganPribadi().setVisible(true);
    }
}