import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<AlatCamping> katalogAlat = new ArrayList<>();
    private static List<Penyewaan> riwayatPenyewaan = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        seedData();
        int pilihan;

        do {
            System.out.println("\n=== PUNCAKBASE OUTDOOR RENTAL SYSTEM ===");
            System.out.println("1. Cek Katalog & Stok Alat Camping");
            System.out.println("2. Penyewaan Alat Camping");
            System.out.println("3. Pengembalian Alat & Hitung Denda");
            System.out.println("4. Pembayaran & Cetak Struk");
            System.out.println("5. Cek Status Sewa & Riwayat Transaksi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = bacaInt();

            switch (pilihan) {
                case 1:
                    alurCekKatalog();
                    break;
                case 2:
                    alurSewaAlat();
                    break;
                case 3:
                    alurPengembalian();
                    break;
                case 4:
                    alurPembayaran();
                    break;
                case 5:
                    alurCekStatusRiwayat();
                    break;
                case 0:
                    System.out.println("Terima kasih telah menggunakan PuncakBase Outdoor.");
                    break;
                default:
                    System.out.println("Menu tidak valid.");
            }
        } while (pilihan != 0);
    }

    public static void seedData() {
        katalogAlat.add(new TendaDome("ALT-01", "Tenda Dome Eiger 4P", 45000, 5, "Baik", 4, "3000mm PU"));
        katalogAlat.add(new CarrierBag("ALT-02", "Carrier Osprey 60L", 35000, 4, "Baik", 60, true));
        katalogAlat.add(new KomporPortable("ALT-03", "Kompor Windproof Mini", 15000, 8, "Baik", "Gas Kaleng", true));
        katalogAlat.add(new SleepingBag("ALT-04", "Sleeping Bag Polar", 15000, 6, "Baik", 5, "Mummy"));
        katalogAlat.add(new LampuCamping("ALT-05", "Headlamp LED 350lm", 10000, 10, "Baik", 350, "Baterai AA"));

        // Seed 1 transaksi awal supaya fitur Pengembalian, Pembayaran & Cek Status bisa langsung dites
        Pelanggan pAwal = new Pelanggan("PLG-001", "Raka Pratama", "08123456789", true);
        Penyewaan sewaAwal = new Penyewaan("TRX-001", pAwal);
        sewaAwal.tambahItem(new ItemSewa(katalogAlat.get(0), 1, 3)); // 1 Tenda 3 hari
        sewaAwal.tambahItem(new ItemSewa(katalogAlat.get(3), 2, 4)); // 2 Sleeping Bag 4 hari (kena diskon >=4 hari)
        riwayatPenyewaan.add(sewaAwal);
    }

    public static void alurCekKatalog() {
        System.out.println("\n--- KATALOG ALAT CAMPING PUNCAKBASE ---");
        for (int i = 0; i < katalogAlat.size(); i++) {
            AlatCamping a = katalogAlat.get(i);
            System.out.printf("%d. [%s] %s | Rp%,.0f/hari | Stok: %d (%s)\n   Spesifikasi: %s\n",
                    (i + 1), a.getKodeAlat(), a.getNamaAlat(), a.getHargaSewaPerHari(),
                    a.getStok(), a.getKondisi(), a.getInfoSpesifik());
        }
    }

    public static void alurSewaAlat() {
        System.out.println("\n--- FORM PENYEWAAN ALAT ---");
        System.out.print("Nama Pelanggan : ");
        String nama = scanner.nextLine();
        System.out.print("No. HP         : ");
        String noHp = scanner.nextLine();
        System.out.print("Member Pendaki? (y/n): ");
        boolean isMember = scanner.nextLine().trim().equalsIgnoreCase("y");

        String idPlg = String.format("PLG-%03d", riwayatPenyewaan.size() + 1);
        String kodeTrx = String.format("TRX-%03d", riwayatPenyewaan.size() + 1);
        Pelanggan pelanggan = new Pelanggan(idPlg, nama, noHp, isMember);
        Penyewaan penyewaan = new Penyewaan(kodeTrx, pelanggan);

        String lanjut;
        do {
            alurCekKatalog();
            System.out.print("Pilih nomor alat: ");
            int idxAlat = bacaInt() - 1;
            if (idxAlat < 0 || idxAlat >= katalogAlat.size()) {
                System.out.println("Nomor alat tidak ditemukan.");
            } else {
                AlatCamping alatDipilih = katalogAlat.get(idxAlat);
                System.out.print("Jumlah unit: ");
                int unit = bacaInt();
                System.out.print("Durasi sewa (hari): ");
                int hari = bacaInt();

                try {
                    ItemSewa item = new ItemSewa(alatDipilih, unit, hari);
                    penyewaan.tambahItem(item);
                    System.out.printf("Berhasil menambah %s (Subtotal: Rp%,.0f)\n",
                            alatDipilih.getNamaAlat(), item.getSubtotalSewa());
                } catch (Exception e) {
                    System.out.println("Gagal menambah item: " + e.getMessage());
                }
            }

            System.out.print("Tambah alat lain? (y/n): ");
            lanjut = scanner.nextLine().trim();
        } while (lanjut.equalsIgnoreCase("y"));

        if (penyewaan.getDaftarItem().isEmpty()) {
            System.out.println("Transaksi dibatalkan karena tidak ada item disewa.");
            return;
        }

        riwayatPenyewaan.add(penyewaan);
        System.out.println("Transaksi berhasil dibuat dengan Kode Sewa: " + kodeTrx);
        penyewaan.cetakStruk();
    }

    public static void alurPengembalian() {
        Penyewaan p = pilihTransaksi();
        if (p == null) return;

        System.out.println("\nDaftar Item pada " + p.getKodeSewa() + ":");
        List<ItemSewa> items = p.getDaftarItem();
        for (int i = 0; i < items.size(); i++) {
            ItemSewa item = items.get(i);
            System.out.printf("%d. %s (%d unit) - Status: %s\n",
                    (i + 1), item.getAlat().getNamaAlat(), item.getJumlahUnit(),
                    item.isSudahDikembalikan() ? "Sudah Kembali" : "Belum Kembali");
        }

        System.out.print("Pilih nomor item yang dikembalikan: ");
        int idxItem = bacaInt() - 1;
        if (idxItem < 0 || idxItem >= items.size()) {
            System.out.println("Nomor item tidak valid.");
            return;
        }

        System.out.print("Jumlah hari terlambat (0 jika tepat waktu): ");
        int hariTelat = bacaInt();
        System.out.print("Kondisi barang (0=Baik, 1=Rusak Ringan, 2=Rusak Berat): ");
        int kondisi = bacaInt();

        double denda = p.prosesPengembalian(idxItem, hariTelat, kondisi);
        System.out.printf("Pengembalian diproses. Denda item ini: Rp%,.0f\n", denda);
        System.out.printf("Total denda transaksi %s saat ini: Rp%,.0f\n", p.getKodeSewa(), p.getTotalDenda());
    }

    public static void alurPembayaran() {
        Penyewaan p = pilihTransaksi();
        if (p == null) return;

        p.cetakStruk();
        if (p.isSudahLunas() && p.getTotalDenda() == 0) {
            System.out.println("Transaksi ini sudah lunas.");
            return;
        }

        System.out.println("Pilih Metode Pembayaran:");
        System.out.println("1. Tunai");
        System.out.println("2. QRIS (Admin Rp2.000)");
        System.out.print("Pilihan: ");
        int metode = bacaInt();

        if (metode == 1) {
            System.out.print("Masukkan nominal uang tunai: Rp");
            double uang = bacaDouble();
            p.setMetodePembayaran(new PembayaranTunai(uang));
        } else if (metode == 2) {
            p.setMetodePembayaran(new PembayaranQRIS("PB-OUTDOOR-01", 2000));
        } else {
            System.out.println("Metode pembayaran tidak valid.");
            return;
        }

        if (p.prosesPembayaran()) {
            p.cetakStruk();
        }
    }

    public static void alurCekStatusRiwayat() {
        System.out.println("\n--- STATUS SEWA & RIWAYAT TRANSAKSI ---");
        if (riwayatPenyewaan.isEmpty()) {
            System.out.println("Belum ada data penyewaan.");
            return;
        }
        for (int i = 0; i < riwayatPenyewaan.size(); i++) {
            Penyewaan p = riwayatPenyewaan.get(i);
            System.out.printf("%d. [%s] %s | Total Tagihan: Rp%,.0f | Status: %s | Bayar: %s\n",
                    (i + 1), p.getKodeSewa(), p.getPelanggan().getNama(),
                    p.hitungTotalTagihan(), p.getStatusSewa(),
                    p.isSudahLunas() ? "LUNAS" : "BELUM LUNAS");
        }
    }

    private static Penyewaan pilihTransaksi() {
        alurCekStatusRiwayat();
        if (riwayatPenyewaan.isEmpty()) return null;

        System.out.print("Pilih nomor transaksi: ");
        int idx = bacaInt() - 1;
        if (idx < 0 || idx >= riwayatPenyewaan.size()) {
            System.out.println("Nomor transaksi tidak valid.");
            return null;
        }
        return riwayatPenyewaan.get(idx);
    }

    private static int bacaInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Masukkan angka bulat yang valid: ");
            }
        }
    }

    private static double bacaDouble() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Masukkan nominal angka yang valid: ");
            }
        }
    }
}