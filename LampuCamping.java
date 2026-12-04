public class LampuCamping extends AlatCamping {
    private int lumen;
    private String tipeBaterai;

    public LampuCamping(String kodeAlat, String namaAlat, double hargaSewaPerHari, int stok,
                        String kondisi, int lumen, String tipeBaterai) {
        super(kodeAlat, namaAlat, hargaSewaPerHari, stok, kondisi);
        this.lumen = lumen;
        this.tipeBaterai = tipeBaterai;
    }

    @Override
    public double hitungBiayaSewa(int jumlahHari) {
        if (jumlahHari <= 0) {
            return 0;
        }
        double biayaBaterai = "Baterai AA".equalsIgnoreCase(tipeBaterai) ? 5000.0 : 0.0;
        return (getHargaSewaPerHari() * jumlahHari) + biayaBaterai;
    }

    @Override
    public String getInfoSpesifik() {
        return "Kecerahan: " + lumen + " lm | Baterai: " + tipeBaterai;
    }
}