public abstract class AlatCamping {
    private String kodeAlat;
    private String namaAlat;
    private double hargaSewaPerHari;
    private int stok;
    private String kondisi;

    public AlatCamping(String kodeAlat, String namaAlat, double hargaSewaPerHari, int stok, String kondisi) {
        this.kodeAlat = kodeAlat;
        this.namaAlat = namaAlat;
        setHargaSewaPerHari(hargaSewaPerHari);
        setStok(stok);
        setKondisi(kondisi);
    }

    public String getKodeAlat() {
        return kodeAlat;
    }

    public String getNamaAlat() {
        return namaAlat;
    }

    public double getHargaSewaPerHari() {
        return hargaSewaPerHari;
    }

    public void setHargaSewaPerHari(double hargaSewaPerHari) {
        if (hargaSewaPerHari < 0) {
            throw new IllegalArgumentException("Harga sewa per hari tidak boleh negatif.");
        }
        this.hargaSewaPerHari = hargaSewaPerHari;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        if (stok < 0) {
            throw new IllegalArgumentException("Stok tidak boleh negatif.");
        }
        this.stok = stok;
    }

    public String getKondisi() {
        return kondisi;
    }

    public void setKondisi(String kondisi) {
        if (kondisi == null || kondisi.trim().isEmpty()) {
            this.kondisi = "Baik";
        } else {
            this.kondisi = kondisi.trim();
        }
    }

    public boolean cekKetersediaan(int jumlah) {
        return jumlah > 0 && stok >= jumlah && !"Rusak Berat".equalsIgnoreCase(kondisi);
    }

    public abstract double hitungBiayaSewa(int jumlahHari);

    public abstract String getInfoSpesifik();
}