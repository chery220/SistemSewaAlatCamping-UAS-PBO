public class SleepingBag extends AlatCamping {
    private int ratingSuhuMin;
    private String tipeModel;

    public SleepingBag(String kodeAlat, String namaAlat, double hargaSewaPerHari, int stok,
                       String kondisi, int ratingSuhuMin, String tipeModel) {
        super(kodeAlat, namaAlat, hargaSewaPerHari, stok, kondisi);
        this.ratingSuhuMin = ratingSuhuMin;
        this.tipeModel = tipeModel;
    }

    @Override
    public double hitungBiayaSewa(int jumlahHari) {
        if (jumlahHari <= 0) {
            return 0;
        }
        double total = getHargaSewaPerHari() * jumlahHari;
        // Diskon 10% jika disewa >= 4 hari
        if (jumlahHari >= 4) {
            total *= 0.90;
        }
        return total;
    }

    @Override
    public String getInfoSpesifik() {
        return "Rating Suhu Min: " + ratingSuhuMin + "°C | Model: " + tipeModel;
    }
}