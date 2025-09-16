package Task2;

import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== KALKULATOR SEDERHANA ===");

        // Input dua angka
        System.out.print("Masukkan angka pertama: ");
        double angka1 = scanner.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angka2 = scanner.nextDouble();

        // Hitung dan tampilkan hasil operasi matematika
        // TODO: Implementasikan operasi berikut:
        // - Penjumlahan
        double hasilJumlah = angka1 + angka2;
        // - Pengurangan
        double hasilKurang = angka1 - angka2;
        // - Perkalian
        double hasilKali = angka1 * angka2;
        // - Pembagian (perhatikan pembagian dengan nol)
        double  hasilBagi = angka1/angka2;
        // - Modulus/sisa bagi
        double hasilMod = angka1%angka2;

        // Tampilkan hasil dengan format yang rapi
        System.out.println("\\n=== HASIL PERHITUNGAN ===");
        System.out.println("Hasil Penjumlahan :" + hasilJumlah);
        System.out.println("Hasil Pengurangan : " + hasilKurang);
        System.out.println("Hasil Perkalian : " + hasilKali);
        System.out.println("Hasil Pembagian : " + hasilBagi);
        System.out.println("Hasil Modulus : " + hasilMod);
        // Implementasi di sini...

        scanner.close();
    }
}

