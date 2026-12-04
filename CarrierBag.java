public class CarrierBag extends AlatCamping {
    private int kapasitasLiter;
    private boolean includeRainCover;

    public CarrierBag(String kodeAlat, String namaAlat, double hargaSewaPerHari, int stok,
                      String kondisi, int kapasitasLiter, boolean includeRainCover) {
        super(kodeAlat, namaAlat, hargaSewaPerHari, stok, kondisi);
        this.kapasitasLiter = kapasitasLiter;
        this.includeRainCover = includeRainCover;
    }

    @Override
    public double hitungBiayaSewa(int jumlahHari) {
        if (jumlahHari <= 0) {
            return 0;
        }
        double tambahanRainCover = includeRainCover ? 3000.0 : 0.0;
        return (getHargaSewaPerHari() + tambahanRainCover) * jumlahHari;
    }

    @Override
    public String getInfoSpesifik() {
        return "Kapasitas: " + kapasitasLiter + "L | Rain Cover: " + (includeRainCover ? "Ya" : "Tidak");
    }
}