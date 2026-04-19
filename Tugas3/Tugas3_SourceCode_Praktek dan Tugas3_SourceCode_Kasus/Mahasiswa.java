
/*
 * Nim     : 13020240088
 * Nama    : Muh.Aslam
 * Tanggal : Sabtu, 18 April 2026
 * Waktu   : 21:00
 */
import java.util.Scanner;

public class Mahasiswa {
    private String nama;
    private String nim;
    private int[] nilai;
    private int jumlahMK;

    public Mahasiswa(String nama, String nim, int jumlahMK) {
        this.nama = nama;
        this.nim = nim;
        this.jumlahMK = jumlahMK;
        this.nilai = new int[jumlahMK];
    }

    public void inputNilai(Scanner sc) {
        for (int i = 0; i < jumlahMK; i++) {
            System.out.print("Nilai MK-" + (i + 1) + " : ");
            nilai[i] = sc.nextInt();
        }
    }

    public double hitungRataRata() {
        int total = 0;
        for (int i = 0; i < jumlahMK; i++) {
            total += nilai[i];
        }
        return (double) total / jumlahMK;
    }

    public char tentukanGrade() {
        double avg = hitungRataRata();
        if (avg >= 85) return 'A';
        else if (avg >= 75) return 'B';
        else if (avg >= 60) return 'C';
        else return 'D';
    }

    public boolean lulus() {
        return hitungRataRata() >= 60.0;
    }

    public void tampilRapor() {
        System.out.println("=== RAPOR ===");
        System.out.println("Nama  : " + nama);
        System.out.println("NIM   : " + nim);
        System.out.println("Nilai :");
        for (int i = 0; i < jumlahMK; i++) {
            System.out.println("  MK-" + (i + 1) + "  : " + nilai[i]);
        }
        System.out.printf("Rata  : %.2f%n", hitungRataRata());
        System.out.println("Grade : " + tentukanGrade());
        System.out.println("Lulus : " + lulus());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nama  : ");
        String nama = sc.nextLine();

        System.out.print("NIM   : ");
        String nim = sc.nextLine();

        System.out.print("Jml MK: ");
        int jumlahMK = sc.nextInt();

        Mahasiswa mhs = new Mahasiswa(nama, nim, jumlahMK);
        mhs.inputNilai(sc);
        mhs.tampilRapor();

        sc.close();
    }
}