package app.model;

/**
 * Ini adalah kelas Model (POJO - Plain Old Java Object).
 * Bertindak sebagai cetak biru atau template untuk menyimpan data
 * dari *satu* buah transaksi.
 */
public class Transaksi {

    // --- FIELDS / PROPERTI ---
    // Field untuk menyimpan data-data yang dimiliki oleh sebuah transaksi
    private String tanggal;
    private String jenis;       // "Pemasukan" atau "Pengeluaran"
    private String kategori;
    private String keterangan;
    private long nominal;     // Menggunakan 'long' untuk angka bulat (tanpa desimal)

    /**
     * Constructor (Konstruktor).
     * Ini adalah metode khusus yang dipanggil saat kita membuat objek baru
     * dari kelas Transaksi (misal: new Transaksi(...)).
     *
     * @param tanggal    Tanggal transaksi (format "yyyy-MM-dd").
     * @param jenis      Jenis transaksi ("Pemasukan" / "Pengeluaran").
     * @param kategori   Kategori transaksi (misal: "Gaji", "Makanan").
     * @param keterangan Catatan tambahan.
     * @param nominal    Jumlah uang.
     */
    public Transaksi(String tanggal, String jenis, String kategori, String keterangan, long nominal) {
        this.tanggal = tanggal;
        this.jenis = jenis;
        this.kategori = kategori;
        this.keterangan = keterangan;
        this.nominal = nominal;
    }

    // --- GETTERS ---
    // Metode "Getter" digunakan untuk MENGAMBIL nilai dari properti.
    // (Karena propertinya 'private', kita butuh 'public' getter).

    public String getTanggal() { return tanggal; }
    public String getJenis() { return jenis; }
    public String getKategori() { return kategori; }
    public String getKeterangan() { return keterangan; }
    public long getNominal() { return nominal; }

    // --- SETTERS ---
    // Metode "Setter" digunakan untuk MENGATUR/MENGUBAH nilai dari properti.
    
    public void setTanggal(String tanggal) { this.tanggal = tanggal; }
    public void setJenis(String jenis) { this.jenis = jenis; }
    public void setKategori(String kategori) { this.kategori = kategori; }
    public void setKeterangan(String keterangan) { this.keterangan = keterangan; }
    public void setNominal(long nominal) { this.nominal = nominal; }
}