package Task3;

public class TypeCastingExperiment {
    public static void main(String[] args) {
        System.out.println("=== EKSPERIMEN TYPE CASTING ===");

        // 1. Implicit Casting (Widening)
        int intValue = 100;
        long longValue = intValue; // Automatic conversion
        double doubleValue = longValue; // Automatic conversion

        System.out.println("Implicit Casting:");
        System.out.println("int: " + intValue + " -> long: " + longValue + " -> double: " + doubleValue);

        // 2. Explicit Casting (Narrowing) - Tanpa Data Loss
        double preciseValue = 123.0;
        int convertedInt = (int) preciseValue;

        System.out.println("\\nExplicit Casting (no data loss):");
        System.out.println("double: " + preciseValue + " -> int: " + convertedInt);

        // 3. Explicit Casting - Dengan Data Loss
        double decimalValue = 123.789;
        int truncatedInt = (int) decimalValue;

        System.out.println("\\nExplicit Casting (with data loss):");
        System.out.println("double: " + decimalValue + " -> int: " + truncatedInt);

        // 4. Overflow Example
        int largeInt = 300;
        byte overflowByte = (byte) largeInt;

        System.out.println("\\nOverflow Example:");
        System.out.println("int: " + largeInt + " -> byte: " + overflowByte);

        // TODO: Eksperimen dengan kasus-kasus berikut:
        // - Convert long ke int dengan nilai besar
        long largeLong = 200;
        int overflowInt = (int) largeLong;

        System.out.println("Eksperimen kasus long ke int:");
        System.out.println("long:" + largeLong + "-> int: " + overflowInt);

        // - Convert float ke int
        float largeFloat = 500;
        int overflowInt2 = (int) largeFloat;

        System.out.println("Eksperimen kasus float ke int:");
        System.out.println("float: " + largeFloat + "-> int:" + overflowInt2);

        // - Convert double ke float
        double largeDouble = 20.5;
        float overflowFloat = (int) largeFloat;
        // Analisis kapan terjadi data loss dan kapan tidak

        System.out.println("Eksperimen kasus double ke float:");
        System.out.println("double: " + largeDouble + "-> float: " + overflowFloat);
    }
}

