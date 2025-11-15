package app.controller;

import app.model.Transaksi;
import java.util.ArrayList;

/**
 * Ini adalah kelas Controller (Pengelola).
 * Bertugas sebagai "otak" yang mengelola daftar (list) data transaksi.
 * Dia yang menangani proses tambah, ubah, hapus, dan kalkulasi data.
 */
public class TransaksiManager {

    // 'private ArrayList<Transaksi> list' adalah tempat penyimpanan utama data.
    // Semua objek Transaksi akan disimpan di dalam ArrayList ini selama aplikasi berjalan.
    private ArrayList<Transaksi> list = new ArrayList<>();

    /**
     * Mengembalikan seluruh daftar transaksi yang saat ini disimpan.
     * @return ArrayList berisi objek-objek Transaksi.
     */
    public ArrayList<Transaksi> getList() {
        return list;
    }

    /**
     * Menambahkan satu objek Transaksi baru ke dalam daftar.
     * @param t Objek Transaksi yang akan ditambahkan.
     */
    public void tambah(Transaksi t) {
        list.add(t);
    }

    /**
     * Mengubah (mengganti) data Transaksi pada posisi (index) tertentu.
     * @param index Posisi (nomor baris) data yang akan diubah.
     * @param t     Objek Transaksi baru yang akan menggantikan data lama.
     */
    public void ubah(int index, Transaksi t) {
        list.set(index, t);
    }

    /**
     * Menghapus data Transaksi dari daftar berdasarkan posisinya.
     * @param index Posisi (nomor baris) data yang akan dihapus.
     */
    public void hapus(int index) {
        list.remove(index);
    }

    /**
     * Menghitung total nominal dari semua transaksi yang berjenis "Pemasukan".
     * @return Total nilai pemasukan.
     */
    public double totalPemasukan() {
        double total = 0;
        // Melakukan perulangan (loop) pada setiap Transaksi (t) di dalam 'list'
        for (Transaksi t : list) {
            // Jika jenis transaksinya adalah "Pemasukan"
            if (t.getJenis().equalsIgnoreCase("Pemasukan")) {
                // Tambahkan nominalnya ke 'total'
                total += t.getNominal();
            }
        }
        return total;
    }

    /**
     * Menghitung total nominal dari semua transaksi yang berjenis "Pengeluaran".
     * @return Total nilai pengeluaran.
     */
    public double totalPengeluaran() {
        double total = 0;
        // Melakukan perulangan (loop) pada setiap Transaksi (t) di dalam 'list'
        for (Transaksi t : list) {
            // Jika jenis transaksinya adalah "Pengeluaran"
            if (t.getJenis().equalsIgnoreCase("Pengeluaran")) {
                // Tambahkan nominalnya ke 'total'
                total += t.getNominal();
            }
        }
        return total;
    }
}