public interface MetodePembayaran {
    String getNamaMetode();
    boolean bayar(double nominal);
}