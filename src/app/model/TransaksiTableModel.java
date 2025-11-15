package app.model;

import app.controller.TransaksiManager;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.table.AbstractTableModel;

/**
 * Ini adalah kelas "Adapter" (Penerjemah) untuk JTable.
 * Tugasnya adalah menjembatani data yang ada di 'TransaksiManager'
 * agar bisa dibaca dan ditampilkan oleh komponen GUI 'JTable'.
 * Dia mewarisi (extends) AbstractTableModel.
 */
public class TransaksiTableModel extends AbstractTableModel {

    // Daftar nama kolom untuk header tabel
    private final String[] kolom = {"Tanggal", "Jenis", "Kategori", "Keterangan", "Nominal"};
    
    // Referensi ke pengelola data (TransaksiManager)
    private TransaksiManager manager;

    /**
     * Konstruktor.
     * @param manager Objek TransaksiManager yang berisi data.
     */
    public TransaksiTableModel(TransaksiManager manager) {
        this.manager = manager;
    }

    /**
     * Memberi tahu JTable berapa banyak baris data yang ada.
     * (Sesuai jumlah data di dalam list milik manager).
     */
    @Override
    public int getRowCount() {
        return manager.getList().size();
    }

    /**
     * Memberi tahu JTable berapa banyak kolom yang akan ditampilkan.
     */
    @Override
    public int getColumnCount() {
        return kolom.length;
    }

    /**
     * Memberi tahu JTable nama untuk setiap header kolom.
     */
    @Override
    public String getColumnName(int column) {
        return kolom[column];
    }

    /**
     * Ini adalah metode UTAMA.
     * Dipanggil oleh JTable untuk setiap sel (cell) yang akan ditampilkan.
     * Tugasnya adalah mengambil data yang TEPAT dari 'manager'
     * dan menampilkannya di baris (row) dan kolom (column) yang tepat.
     *
     * @param row    Nomor baris (dimulai dari 0).
     * @param column Nomor kolom (dimulai dari 0).
     * @return Data yang akan ditampilkan di sel tersebut (sebagai Object).
     */
    @Override
    public Object getValueAt(int row, int column) {
        // 1. Ambil objek Transaksi sesuai nomor baris
        var t = manager.getList().get(row);

        // 2. Tentukan data apa yang akan ditampilkan berdasarkan nomor kolom
        switch (column) {
            case 0: return t.getTanggal();
            case 1: return t.getJenis();
            case 2: return t.getKategori();
            case 3: return t.getKeterangan();

            // FITUR KHUSUS: Format Rupiah di Tabel
            // Untuk kolom ke-4 (Nominal), kita tidak langsung mengembalikan angka (long),
            // tapi kita format dulu menjadi format mata uang "Rp 10.000".
            case 4:
                // Membuat formatter angka untuk format Rupiah (Indonesia)
                NumberFormat nf = NumberFormat.getInstance(new Locale("id", "ID"));
                // Mengembalikan nominal yang sudah diformat
                return "Rp " + nf.format(t.getNominal());
        }

        // Jika kolom tidak ditemukan (seharusnya tidak terjadi)
        return null;
    }

    // Supaya JTable memperlakukan semua kolom sebagai TEXT (String).
    // Jika ini tidak ada, JTable akan mencoba mengubah "Rp 10.000" kembali
    // menjadi angka dan gagal, sehingga formatnya rusak.
    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return String.class;
    }
}