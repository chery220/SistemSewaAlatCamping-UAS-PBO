public class PembayaranQRIS implements MetodePembayaran {
    private String merchantId;
    private double biayaAdmin;

    public PembayaranQRIS(String merchantId, double biayaAdmin) {
        this.merchantId = merchantId;
        this.biayaAdmin = Math.max(0, biayaAdmin);
    }

    @Override
    public String getNamaMetode() {
        return "QRIS (" + merchantId + ")";
    }

    @Override
    public boolean bayar(double nominal) {
        double totalBayarQRIS = nominal + biayaAdmin;
        System.out.println("Memproses QRIS [" + merchantId + "] termasuk biaya admin Rp"
                + String.format("%,.0f", biayaAdmin) + " -> Total: Rp" + String.format("%,.0f", totalBayarQRIS));
        System.out.println("Pembayaran QRIS terkonfirmasi.");
        return true;
    }
}