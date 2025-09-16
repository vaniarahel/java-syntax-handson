package Task5;

import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SISTEM PERHITUNGAN NILAI ===");

        // Input data mahasiswa
        System.out.print("Nama Mahasiswa: ");
        String nama = scanner.nextLine();

        System.out.print("Mata Kuliah: ");
        String mataKuliah = scanner.nextLine();

        //input komponen dengan validasi nilai
        double nilaiTugas = validasiInput(scanner, "Nilai Tugas (0-100): ");
        double nilaiUTS = validasiInput(scanner, "Nilai UTS (0-100): ");
        double nilaiUAS = validasiInput(scanner, "Nilai UAS (0-100): ");

        // Hitung nilai akhir (bobot: Tugas 30%, UTS 30%, UAS 40%)
        double nilaiAkhir = (nilaiTugas * 0.3) + (nilaiUTS * 0.3) + (nilaiUAS * 0.4);

        // Tentukan grade huruf
        char gradeHuruf;
        String keterangan;
        double nilaiSkala4;

        if (nilaiAkhir >= 85) {
            gradeHuruf = 'A';
            keterangan = "Sangat Baik";
            nilaiSkala4 = 4.0;
        } else if (nilaiAkhir >= 70) {
            gradeHuruf = 'B';
            keterangan = "Baik";
            nilaiSkala4 = 3.0;
        } else if (nilaiAkhir >= 60) {
            gradeHuruf = 'C';
            keterangan = "Cukup";
            nilaiSkala4 = 2.0;
        } else if (nilaiAkhir >= 50) {
            gradeHuruf = 'D';
            keterangan = "Kurang";
            nilaiSkala4 = 1.0;
        } else {
            gradeHuruf = 'E';
            keterangan = "Gagal";
            nilaiSkala4 = 0.0;
        }

        //Status kelulusan
        String statusKelulusan = (nilaiAkhir >= 60)? "LULUS" : "TIDAK LULUS";

        // Output hasil
        System.out.println("\\n=== HASIL PERHITUNGAN NILAI ===");
        System.out.println("Mahasiswa       : " + nama);
        System.out.println("Mata Kuliah     : " + mataKuliah);
        System.out.println("Nilai Tugas     : " + nilaiTugas);
        System.out.println("Nilai UTS       : " + nilaiUTS);
        System.out.println("Nilai UAS       : " + nilaiUAS);
        System.out.println("Nilai Akhir     : " + String.format("%.2f", nilaiAkhir));
        System.out.println("Grade           : " + gradeHuruf);
        System.out.println("Keterangan      : " + keterangan);
        System.out.println("Nilai Skala 4.0 : " + nilaiSkala4);
        System.out.println("Status          : " + statusKelulusan);

        // TODO: Tambahkan fitur:
        // - Validasi input (nilai harus 0-100)
        // - Konversi nilai ke skala 4.0
        // - Status kelulusan (lulus jika >= 60)

        scanner.close();
    }
    //metode untuk membaca dan memvalidasi input nilai
    private static double validasiInput(Scanner scanner, String prompt){
        double nilai;
        while (true){
            System.out.print(prompt);
            try {
                nilai = scanner.nextDouble();
                if (nilai >= 0 && nilai <= 100){
                    break; //keluar loop jika input tidak valid
                }else {
                    System.out.println("Error: Nilai harus antara 0 dan 100!");
                }
            } catch (Exception e){
                System.out.println("Error: masukkan angka yang valid!");
                scanner.nextLine();
            }
        }
        return nilai;
    }

}
