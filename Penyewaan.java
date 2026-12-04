import java.util.ArrayList;
import java.util.List;

public class Penyewaan {
    private String kodeSewa;
    private Pelanggan pelanggan;
    private List<ItemSewa> daftarItem;
    private MetodePembayaran metodePembayaran;
    private double totalDenda;
    private boolean sudahLunas;
    private String statusSewa;

    public Penyewaan(String kodeSewa, Pelanggan pelanggan) {
        this.kodeSewa = kodeSewa;
        this.pelanggan = pelanggan;
        this.daftarItem = new ArrayList<>();
        this.totalDenda = 0;
        this.sudahLunas = false;
        this.statusSewa = "AKTIF";
    }

    public String getKodeSewa() {
        return kodeSewa;
    }

    public Pelanggan getPelanggan() {
        return pelanggan;
    }

    public List<ItemSewa> getDaftarItem() {
        return daftarItem;
    }

    public double getTotalDenda() {
        return totalDenda;
    }

    public boolean isSudahLunas() {
        return sudahLunas;
    }

    public String getStatusSewa() {
        return statusSewa;
    }

    public void tambahItem(ItemSewa item) {
        if (item != null) {
            daftarItem.add(item);
        }
    }

    public double hitungTotalSewa() {
        double total = 0;
        for (ItemSewa item : daftarItem) {
            total += item.getSubtotalSewa();
        }
        return total;
    }

    public double hitungDiskon() {
        return hitungTotalSewa() * pelanggan.getDiskonMember();
    }

    public double hitungTotalTagihan() {
        return (hitungTotalSewa() - hitungDiskon()) + totalDenda;
    }

    public double prosesPengembalian(int indexItem, int hariTerlambat, int tingkatKerusakan) {
        if (indexItem < 0 || indexItem >= daftarItem.size()) {
            throw new IndexOutOfBoundsException("Index item sewa tidak valid.");
        }

        ItemSewa item = daftarItem.get(indexItem);
        double denda = item.prosesKembali(hariTerlambat, tingkatKerusakan);
        this.totalDenda += denda;

        boolean semuaKembali = true;
        for (ItemSewa i : daftarItem) {
            if (!i.isSudahDikembalikan()) {
                semuaKembali = false;
                break;
            }
        }
        if (semuaKembali) {
            this.statusSewa = sudahLunas ? "SELESAI & LUNAS" : "MENUNGGU PELUNASAN";
        }
        return denda;
    }

    public void setMetodePembayaran(MetodePembayaran metode) {
        this.metodePembayaran = metode;
    }

    public boolean prosesPembayaran() {
        if (metodePembayaran == null) {
            System.out.println("Metode pembayaran belum dipilih.");
            return false;
        }
        double tagihan = hitungTotalTagihan();
        if (metodePembayaran.bayar(tagihan)) {
            this.sudahLunas = true;
            boolean semuaKembali = true;
            for (ItemSewa i : daftarItem) {
                if (!i.isSudahDikembalikan()) {
                    semuaKembali = false;
                    break;
                }
            }
            this.statusSewa = semuaKembali ? "SELESAI & LUNAS" : "AKTIF (SUDAH BAYAR SEWA)";
            return true;
        }
        return false;
    }

    public void cetakStruk() {
        System.out.println("\n====================================================");
        System.out.println("            PUNCAKBASE OUTDOOR - STRUK SEWA         ");
        System.out.println("====================================================");
        System.out.println("Kode Sewa   : " + kodeSewa);
        System.out.println("Pelanggan   : " + pelanggan.getNama() + " (" + pelanggan.getIdPelanggan() + ")");
        System.out.println("Status Member: " + (pelanggan.isMemberPendaki() ? "Member Pendaki (Diskon 10%)" : "Reguler"));
        System.out.println("Status Sewa : " + statusSewa);
        System.out.println("----------------------------------------------------");
        for (int i = 0; i < daftarItem.size(); i++) {
            ItemSewa item = daftarItem.get(i);
            System.out.printf("%d. %-22s | %d unit x %d hari | Rp%,.0f [%s]\n",
                    (i + 1),
                    item.getAlat().getNamaAlat(),
                    item.getJumlahUnit(),
                    item.getDurasiHari(),
                    item.getSubtotalSewa(),
                    item.isSudahDikembalikan() ? "Kembali" : "Disewa");
        }
        System.out.println("----------------------------------------------------");
        System.out.printf("Subtotal Sewa   : Rp%,.0f\n", hitungTotalSewa());
        System.out.printf("Diskon Member   : -Rp%,.0f\n", hitungDiskon());
        System.out.printf("Total Denda     : Rp%,.0f\n", totalDenda);
        System.out.printf("TOTAL TAGIHAN   : Rp%,.0f\n", hitungTotalTagihan());
        System.out.println("Metode Bayar    : " + (metodePembayaran != null ? metodePembayaran.getNamaMetode() : "-"));
        System.out.println("Status Bayar    : " + (sudahLunas ? "LUNAS" : "BELUM LUNAS"));
        System.out.println("====================================================\n");
    }
}