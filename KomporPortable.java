public class KomporPortable extends AlatCamping {
    private String jenisBahanBakar;
    private boolean punyaWindshield;

    public KomporPortable(String kodeAlat, String namaAlat, double hargaSewaPerHari, int stok,
                          String kondisi, String jenisBahanBakar, boolean punyaWindshield) {
        super(kodeAlat, namaAlat, hargaSewaPerHari, stok, kondisi);
        this.jenisBahanBakar = jenisBahanBakar;
        this.punyaWindshield = punyaWindshield;
    }

    @Override
    public double hitungBiayaSewa(int jumlahHari) {
        if (jumlahHari <= 0) {
            return 0;
        }
        double tambahanWindshield = punyaWindshield ? 2000.0 : 0.0;
        return (getHargaSewaPerHari() + tambahanWindshield) * jumlahHari;
    }

    @Override
    public String getInfoSpesifik() {
        return "Bahan Bakar: " + jenisBahanBakar + " | Windshield: " + (punyaWindshield ? "Ada" : "Tidak");
    }
}