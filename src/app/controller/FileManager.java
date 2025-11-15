package app.controller;

import app.model.Transaksi;
import java.io.*;
import java.util.List;

/**
 * Ini adalah kelas Controller khusus untuk I/O (Input/Output) File.
 * Bertugas menangani proses penyimpanan (export) data ke file teks (.txt)
 * dan memuat (import) data dari file teks.
 */
public class FileManager {

    /**
     * Menyimpan (Export) daftar transaksi ke sebuah file TXT.
     * Setiap data Transaksi disimpan dalam satu baris,
     * dan setiap propertinya dipisahkan oleh tanda titik-koma (";").
     *
     * @param path Lokasi file (misal: "C:/data/simpan.txt").
     * @param list Daftar Transaksi yang akan disimpan.
     * @throws IOException Jika terjadi error saat menulis file.
     */
    public void exportTXT(String path, List<Transaksi> list) throws IOException {
        // Menggunakan 'try-with-resources' agar file otomatis tertutup
        // setelah selesai atau jika terjadi error.
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            
            // Loop setiap objek Transaksi (t) di dalam 'list'
            for (Transaksi t : list) {
                // Menulis data ke file dalam format: tanggal;jenis;kategori;keterangan;nominal
                writer.write(
                        t.getTanggal() + ";" +
                                t.getJenis() + ";" +
                                t.getKategori() + ";" +
                                t.getKeterangan() + ";" +
                                t.getNominal()
                );
                // Pindah ke baris baru untuk data berikutnya
                writer.newLine();
            }
        }
    }

    /**
     * Memuat (Import) data transaksi dari file TXT.
     *
     * @param path Lokasi file yang akan dibaca.
     * @param list Daftar Transaksi (milik manager) yang akan diisi data baru.
     * @throws IOException Jika terjadi error saat membaca file.
     */
    public void importTXT(String path, List<Transaksi> list) throws IOException {
        // 1. Bersihkan dulu daftar data yang ada di memori saat ini
        list.clear();
        
        // Menggunakan 'try-with-resources' untuk membaca file
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            // 2. Baca file baris per baris
            while ((line = reader.readLine()) != null) {
                
                // 3. Pecah baris tersebut berdasarkan pemisah (";")
                String[] data = line.split(";");
                
                // 4. Konversi data nominal (indeks ke-4) dari String ke long
                // (Kita parse ke Double dulu untuk jaga-jaga jika ada format .0)
                long nominal = (long) Double.parseDouble(data[4]);
                
                // 5. Buat objek Transaksi baru dari data yang sudah dipecah
                Transaksi t = new Transaksi(
                        data[0], // tanggal
                        data[1], // jenis
                        data[2], // kategori
                        data[3], // keterangan
                        nominal  // nominal
                );
                
                // 6. Masukkan objek baru tersebut ke dalam daftar
                list.add(t);
            }
        }
}
}