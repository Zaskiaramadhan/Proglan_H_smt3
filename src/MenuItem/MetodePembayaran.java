package MenuItem;

public class MetodePembayaran {
    private String jenisPembayaran;
    private double totalBayar;
    private double uangDiterima;
    private double kembalian;

    public static final String TUNAI = "Tunai";
    public static final String DEBIT = "Kartu Debit";
    public static final String EWALLET_GOPAY = "GoPay";
    public static final String EWALLET_DANA = "DANA";
    public static final String EWALLET_SHOPEEPAY = "ShopeePay";

    public MetodePembayaran(String jenisPembayaran, double totalBayar) {
        this.jenisPembayaran = jenisPembayaran;
        this.totalBayar = totalBayar;
        this.uangDiterima = 0;
        this.kembalian = 0;
    }
    
    public boolean prosesPembayaranTunai(double uang) {
        if (uang < totalBayar) {
            System.out.println("❌ Uang tidak cukup!");
            return false;
        }
        this.uangDiterima = uang;
        this.kembalian = uang - totalBayar;
        return true;
    }

    public boolean prosesPembayaranNonTunai() {
        System.out.println("✓ Pembayaran via " + jenisPembayaran + " berhasil!");
        this.uangDiterima = totalBayar;
        this.kembalian = 0;
        return true;
    }

    public void tampilkanDetailPembayaran() {
        System.out.println("\n" + "=".repeat(42));
        System.out.println("DETAIL PEMBAYARAN");
        System.out.println("-".repeat(42));
        System.out.printf("Metode Pembayaran: %s%n", jenisPembayaran);
        System.out.printf("Total Tagihan    : Rp %,12.0f%n", totalBayar);
        
        if (jenisPembayaran.equals(TUNAI)) {
            System.out.printf("Uang Diterima    : Rp %,12.0f%n", uangDiterima);
            System.out.printf("Kembalian        : Rp %,12.0f%n", kembalian);
        } else {
            System.out.println("Status           : LUNAS");
        }
        System.out.println("=".repeat(42));
    }

    public static boolean isMetodeValid(int pilihan) {
        return pilihan >= 1 && pilihan <= 7;
    }

    public static String getNamaMetode(int pilihan) {
        switch (pilihan) {
            case 1: return TUNAI;
            case 2: return DEBIT;
            case 3: return EWALLET_GOPAY;
            case 4: return EWALLET_DANA;
            case 5: return EWALLET_SHOPEEPAY;
            default: return "";
        }
    }

    public static boolean isTunai(String metode) {
        return metode.equals(TUNAI);
    }

    // Getter methods
    public String getJenisPembayaran() {
        return jenisPembayaran;
    }

    public double getTotalBayar() {
        return totalBayar;
    }

    public double getUangDiterima() {
        return uangDiterima;
    }

    public double getKembalian() {
        return kembalian;
    }

    public void setJenisPembayaran(String jenisPembayaran) {
        this.jenisPembayaran = jenisPembayaran;
    }
}