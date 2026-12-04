public class TendaDome extends AlatCamping {
    private int kapasitasOrang;
    private String waterproofRating;

    public TendaDome(String kodeAlat, String namaAlat, double hargaSewaPerHari, int stok,
                     String kondisi, int kapasitasOrang, String waterproofRating) {
        super(kodeAlat, namaAlat, hargaSewaPerHari, stok, kondisi);
        this.kapasitasOrang = kapasitasOrang;
        this.waterproofRating = waterproofRating;
    }

    @Override
    public double hitungBiayaSewa(int jumlahHari) {
        if (jumlahHari <= 0) {
            return 0;
        }
        // Biaya perawatan/footprint tetap Rp10.000 per sewa tenda
        double biayaFootprint = 10000.0;
        return (getHargaSewaPerHari() * jumlahHari) + biayaFootprint;
    }

    @Override
    public String getInfoSpesifik() {
        return "Kapasitas: " + kapasitasOrang + " orang | Waterproof: " + waterproofRating;
    }
}