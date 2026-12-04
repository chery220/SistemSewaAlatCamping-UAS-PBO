public class ItemSewa implements Denda {
    private AlatCamping alat;
    private int jumlahUnit;
    private int durasiHari;
    private boolean sudahDikembalikan;
    private double dendaItem;

    public ItemSewa(AlatCamping alat, int jumlahUnit, int durasiHari) {
        if (alat == null) {
            throw new IllegalArgumentException("Alat tidak boleh null.");
        }
        if (jumlahUnit <= 0 || durasiHari <= 0) {
            throw new IllegalArgumentException("Jumlah unit dan durasi hari minimal 1.");
        }
        if (!alat.cekKetersediaan(jumlahUnit)) {
            throw new IllegalStateException("Stok alat " + alat.getNamaAlat() + " tidak mencukupi.");
        }

        this.alat = alat;
        this.jumlahUnit = jumlahUnit;
        this.durasiHari = durasiHari;
        this.sudahDikembalikan = false;
        this.dendaItem = 0;

        // Kurangi stok alat saat disewa
        alat.setStok(alat.getStok() - jumlahUnit);
    }

    public AlatCamping getAlat() {
        return alat;
    }

    public int getJumlahUnit() {
        return jumlahUnit;
    }

    public int getDurasiHari() {
        return durasiHari;
    }

    public boolean isSudahDikembalikan() {
        return sudahDikembalikan;
    }

    public double getDendaItem() {
        return dendaItem;
    }

    // Dynamic dispatch terjadi saat memanggil alat.hitungBiayaSewa(durasiHari)
    public double getSubtotalSewa() {
        return alat.hitungBiayaSewa(durasiHari) * jumlahUnit;
    }

    @Override
    public double hitungDendaTerlambat(int hariTerlambat) {
        if (hariTerlambat <= 0) {
            return 0;
        }
        // Denda 50% dari harga sewa harian per unit per hari terlambat
        return hariTerlambat * (alat.getHargaSewaPerHari() * 0.5) * jumlahUnit;
    }

    @Override
    public double hitungDendaKerusakan(int tingkatKerusakan) {
        // 0 = Aman/Baik, 1 = Kerusakan Ringan, 2 = Kerusakan Berat/Hilang
        if (tingkatKerusakan == 1) {
            return 25000.0 * jumlahUnit;
        } else if (tingkatKerusakan == 2) {
            return 100000.0 * jumlahUnit;
        }
        return 0;
    }

    public double prosesKembali(int hariTerlambat, int tingkatKerusakan) {
        if (sudahDikembalikan) {
            System.out.println("Item " + alat.getNamaAlat() + " sudah dikembalikan sebelumnya.");
            return 0;
        }

        double dendaTelat = hitungDendaTerlambat(hariTerlambat);
        double dendaRusak = hitungDendaKerusakan(tingkatKerusakan);
        this.dendaItem = dendaTelat + dendaRusak;
        this.sudahDikembalikan = true;

        if (tingkatKerusakan == 2) {
            alat.setKondisi("Rusak Berat");
            // Unit rusak berat tidak dikembalikan ke stok siap sewa
        } else {
            if (tingkatKerusakan == 1) {
                alat.setKondisi("Perlu Perawatan Ringan");
            }
            alat.setStok(alat.getStok() + jumlahUnit);
        }

        return this.dendaItem;
    }
}