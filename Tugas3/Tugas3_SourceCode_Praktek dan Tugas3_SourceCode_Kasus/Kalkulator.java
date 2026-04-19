
/*
 * Nim     : 13020240088
 * Nama    : Muh.Aslam
 * Tanggal : Sabtu, 18 April 2026
 * Waktu   : 19:00
 */
import java.util.Scanner;

public class Kalkulator {
    private double angka1;
    private double angka2;
    private char operator;

    public Kalkulator(double angka1, double angka2, char operator) {
        this.angka1 = angka1;
        this.angka2 = angka2;
        this.operator = operator;
    }

    public double tambah() { return angka1 + angka2; }
    public double kurang() { return angka1 - angka2; }
    public double kali()   { return angka1 * angka2; }

    public double bagi() {
        if (angka2 == 0) {
            System.out.println("Error: pembagian dengan nol!");
            return 0;
        }
        return angka1 / angka2;
    }

    public void tampilHasil() {
        double hasil = 0;
        switch (operator) {
            case '+': hasil = tambah(); break;
            case '-': hasil = kurang(); break;
            case '*': hasil = kali();   break;
            case '/': hasil = bagi();   break;
            default: System.out.println("Operator tidak dikenal!"); return;
        }
        System.out.printf("Hasil: %.2f %c %.2f = %.2f%n", angka1, operator, angka2, hasil);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char lagi;

        do {
            System.out.print("Angka 1 : ");
            double angka1 = sc.nextDouble();

            System.out.print("Angka 2 : ");
            double angka2 = sc.nextDouble();

            System.out.print("Operator (+,-,*,/) : ");
            char operator = sc.next().charAt(0);

            Kalkulator k = new Kalkulator(angka1, angka2, operator);
            k.tampilHasil();

            System.out.print("Hitung lagi? (y/n) : ");
            lagi = sc.next().charAt(0);

        } while (lagi == 'y');

        System.out.println("Program selesai.");
        sc.close();
    }
}