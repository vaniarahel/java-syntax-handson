package Task2;

public class DataTypeLimits {
    public static void main(String[] args) {
        // Eksplorasi batas nilai untuk setiap tipe data
        System.out.println("=== BATAS NILAI TIPE DATA ===");

        // Byte
        byte minByte = Byte.MIN_VALUE;
        byte maxByte = Byte.MAX_VALUE;
        System.out.println("Byte - Min: " + minByte + ", Max: " + maxByte);

        // TODO: Lakukan hal yang sama untuk short, int, long, float, double
        // Gunakan .MIN_VALUE dan .MAX_VALUE untuk setiap tipe

        //short
        Short minShort = Short.MIN_VALUE;
        Short maxShort = Short.MAX_VALUE;

        //int
        Integer minInteger = Integer.MIN_VALUE;
        Integer maxInteger = Integer.MAX_VALUE;

        //long
        Long minLong = Long.MIN_VALUE;
        Long maxLong = Long.MAX_VALUE;

        //float
        Float minFloat = Float.MIN_VALUE;
        Float maxFloat = Float.MAX_VALUE;

        //double
        Double minDouble = Double.MIN_VALUE;
        Double maxDouble = Double.MAX_VALUE;

        // Eksperimen: Coba assign nilai di luar batas
        //byte testByte = 300; // Uncomment dan lihat apa yang terjadi
        //yang terjadi adalah error

        // Test dengan operasi yang menyebabkan overflow
        byte result = (byte)(maxByte + 1);
        System.out.println("Overflow byte: " + maxByte + " + 1 = " + result);

        Integer hasil = (Integer)(maxInteger + 1);
        System.out.println("Overflow Int: " + maxInteger + " + 1 = " + hasil);
    }
}

