public class PembayaranTunai implements MetodePembayaran {
    private double uangDiterima;
    private double kembalian;

    public PembayaranTunai(double uangDiterima) {
        this.uangDiterima = uangDiterima;
        this.kembalian = 0;
    }

    public double getKembalian() {
        return kembalian;
    }

    @Override
    public String getNamaMetode() {
        return "Tunai";
    }

    @Override
    public boolean bayar(double nominal) {
        if (uangDiterima < nominal) {
            System.out.println("Pembayaran tunai gagal: uang diterima kurang dari total tagihan.");
            return false;
        }
        kembalian = uangDiterima - nominal;
        System.out.println("Pembayaran tunai berhasil. Kembalian: Rp" + String.format("%,.0f", kembalian));
        return true;
    }
}