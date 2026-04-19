
/*
 * Nim     : 13020240088
 * Nama    : Muh.Aslam
 * Tanggal : Sabtu, 18 April 2026
 * Waktu   : 19:00
 */
import java.util.Scanner;

public class Buah {
    private String nama;
    private double harga;
    private int stok;

    public Buah(String nama, double harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public String getInfo() {
        return String.format("%-10s Rp %,.0f  (stok: %d kg)", nama, harga, stok);
    }

    public boolean tersedia(int qty) {
        if (stok >= qty) {
            stok -= qty;
            return true;
        }
        return false;
    }

    public double hitungTotal(int qty) {
        return harga * qty;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Buah[] katalog = {
            new Buah("Semangka", 20000, 10),
            new Buah("Nangka",   12000,  8),
            new Buah("Mangga",   20000,  5)
        };

        System.out.println("=== TOKO BUAH ===");
        for (int i = 0; i < katalog.length; i++) {
            System.out.println((i + 1) + ". " + katalog[i].getInfo());
        }
        System.out.println();

        double total = 0.0;
        int pilih = -1;

        while (pilih != 0) {
            System.out.print("Pilih (0=stop): ");
            pilih = sc.nextInt();

            if (pilih == 0) break;

            if (pilih < 1 || pilih > katalog.length) {
                System.out.println("Pilihan tidak valid!");
                continue;
            }

            System.out.print("Jumlah(kg): ");
            int qty = sc.nextInt();

            if (katalog[pilih - 1].tersedia(qty)) {
                double sub = katalog[pilih - 1].hitungTotal(qty);
                total += sub;
                System.out.printf("OK +Rp%.0f%n", sub);
            } else {
                System.out.println("Stok tidak cukup!");
            }
        }

        System.out.printf("Total: Rp%.0f%n", total);
        sc.close();
    }
}