package Task3;

public class DataLossStudy {
    public static void main(String[] args) {
        System.out.println("=== STUDI KASUS DATA LOSS ===");

        // Kasus 1: Sistem Penilaian
        System.out.println("1. Sistem Penilaian:");
        double nilaiAsli = 87.65;
        int nilaiHuruf = (int) nilaiAsli; // Data loss!

        System.out.println("Nilai asli: " + nilaiAsli);
        System.out.println("Nilai setelah casting ke int: " + nilaiHuruf);
        System.out.println("Data yang hilang: " + (nilaiAsli - nilaiHuruf));

        // Kasus 2: Populasi Negara
        System.out.println("2. Data Populasi:");
        long populasiIndonesia = 273_523_615L; // 273 juta+
        int populasiInt = (int) populasiIndonesia;

        System.out.println("Populasi asli (long): " + populasiIndonesia);
        System.out.println("Populasi setelah casting ke int: " + populasiInt);

        // TODO: Buat 3 skenario lagi yang mendemonstrasikan data loss:
        // - Konversi mata uang (rupiah ke dollar dengan presisi)
        System.out.println("3. Konversi Mata uang:");
        double rupiahAsli = 16_500_000.45;
        double kursDollar = 16_500.00;
        double dollarAsli = rupiahAsli / kursDollar; // Hitung dollar asli (presisi double)
        int dollarInt = (int) dollarAsli;

        System.out.println("Nilai rupiah asli: " + rupiahAsli);
        System.out.println("Nilai dollar asli:" + dollarAsli);
        System.out.println("Nilai dollar setelah casting ke int: " + dollarInt);
        System.out.println("Data hilang: " + (dollarAsli - dollarInt));

        // - Pengukuran jarak GPS
        System.out.println("4. Pengukuran jarak GPS");
        double latitudeAsli = 40.712776;
        double longitudeAsli = - 74.005974;
        float latitudeFloat = (float) latitudeAsli;
        float longitudeFloat = (float) longitudeAsli;

        System.out.println("Latitide asli: " + latitudeAsli);
        System.out.println("Longitude asli: " + longitudeAsli);
        System.out.println("Latitude setelah casting ke float: " + latitudeFloat);
        System.out.println("Longitude setelah casting ke float: " + longitudeFloat);

        // - Perhitungan waktu dengan milidetik
        System.out.println("4. Perhitungan Waktu Dengan Milidetik");
        long waktuMilidetikAsli = 86_400_000L; // 1 hari = 86.400.000 milidetik
        int waktuInt = (int) waktuMilidetikAsli; //overflow

        System.out.println("Waktu asli (long milidetik): " + waktuMilidetikAsli);
        System.out.println("Waktu setelah casting ke int: " + waktuInt);
    }
}

