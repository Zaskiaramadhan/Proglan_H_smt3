package MenuItem;

import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RestoranNotaPemesanan {
    private static ArrayList<MenuItem> menu = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        inisialisasiMenu();
        tampilkanHeader();




        System.out.print("Nama Pelanggan: ");
        String nama = sc.nextLine();

        System.out.print("Nomor Meja: ");
        String meja = sc.nextLine();

        Order order = new Order(nama, meja);
        boolean lanjut = true;

        while (lanjut) {
            tampilkanMenu();
            System.out.print("\nPilih menu (0=selesai): ");
            int pilih = sc.nextInt();

            if (pilih == 0) {
                lanjut = false;
                continue;
            }

            if (pilih < 1 || pilih > menu.size()) {
                System.out.println("❌ Pilihan tidak valid!");
                continue;
            }

            System.out.print("Jumlah: ");
            int qty = sc.nextInt();

            if (qty <= 0) {
                System.out.println("❌ Jumlah harus lebih dari 0!");
                continue;
            }

            MenuItem itemDipilih = menu.get(pilih - 1);
            order.tambahItem(itemDipilih, qty);
            System.out.println("✓ " + itemDipilih.getNama() + " x" + qty + " ditambahkan!\n");
        }

        if (order.getItems().isEmpty()) {
            System.out.println("\n❌ Tidak ada pesanan!");
        } else {
            cetakNota(order);
        }

        sc.close();
    }

    private static void tampilkanHeader() {
        System.out.println("\n");
        System.out.println("     RESTORAN NUSANTARA RASA            ");
        System.out.println("  Jl. Tlogomas No. 15, Malang            ");
        System.out.println("\n");
    }

    private static void inisialisasiMenu() {
        menu.add(new MenuItem("Nasi Goreng Spesial", 25000));
        menu.add(new MenuItem("Mie Goreng Jawa", 20000));
        menu.add(new MenuItem("Ayam Bakar Madu", 30000));
        menu.add(new MenuItem("Soto Ayam Lamongan", 22000));
        menu.add(new MenuItem("Pecel Lele", 18000));

        // Minuman
        menu.add(new MenuItem("Es Teh Manis", 5000));
        menu.add(new MenuItem("Jus Alpukat", 12000));
        menu.add(new MenuItem("Es Jeruk Peras", 10000));
        menu.add(new MenuItem("Kopi Susu", 8000));
    }

    private static void tampilkanMenu() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║          DAFTAR MENU                   ║");
        System.out.println("╚════════════════════════════════════════╝");

        System.out.println("\n--- MAKANAN ---");
        for (int i = 0; i < 5; i++) {
            System.out.printf("%d. %-25s Rp %,8.0f%n",
                    (i + 1), menu.get(i).getNama(), menu.get(i).getHarga());
        }

        System.out.println("\n--- MINUMAN ---");
        for (int i = 5; i < menu.size(); i++) {
            System.out.printf("%d. %-25s Rp %,8.0f%n",
                    (i + 1), menu.get(i).getNama(), menu.get(i).getHarga());
        }
    }

    private static void cetakNota(Order order) {
        // Format tanggal dan waktu
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println("\n\n╔════════════════════════════════════════╗");
        System.out.println("║         NOTA PEMESANAN                 ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("Tanggal    : " + now.format(formatter));
        System.out.println("Pelanggan  : " + order.getNamaPelanggan());
        System.out.println("No. Meja   : " + order.getNoMeja());
        System.out.println("=".repeat(42));
        System.out.printf("%-22s %5s %12s%n", "Menu", "Qty", "Subtotal");
        System.out.println("-".repeat(42));

        for (OrderItem item : order.getItems()) {
            System.out.printf("%-22s %5d  Rp %,8.0f%n",
                    item.getMenu().getNama(),
                    item.getJumlah(),
                    item.getSubtotal());
        }

        System.out.println("-".repeat(42));
        System.out.printf("Total Item : %d%n", order.getTotalItem());
        System.out.println("=".repeat(42));
        System.out.printf("TOTAL BAYAR: Rp %,12.0f%n", order.hitungTotal());
        System.out.println("=".repeat(42));
        System.out.println("\n    Terima Kasih Atas Kunjungan Anda!");
        System.out.println("         Selamat Menikmati! 😊");
        System.out.println("\n" + "=".repeat(42) + "\n");
    }
}