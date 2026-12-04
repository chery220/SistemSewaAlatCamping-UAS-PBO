public class Pelanggan {
    private String idPelanggan;
    private String nama;
    private String noHp;
    private boolean isMemberPendaki;

    public Pelanggan(String idPelanggan, String nama, String noHp, boolean isMemberPendaki) {
        this.idPelanggan = idPelanggan;
        this.nama = nama;
        this.noHp = noHp;
        this.isMemberPendaki = isMemberPendaki;
    }

    public String getIdPelanggan() {
        return idPelanggan;
    }

    public String getNama() {
        return nama;
    }

    public String getNoHp() {
        return noHp;
    }

    public boolean isMemberPendaki() {
        return isMemberPendaki;
    }

    // Diskon 10% untuk member pendaki
    public double getDiskonMember() {
        return isMemberPendaki ? 0.10 : 0.0;
    }
}