package JavaBasics;
public class DataTypes {
    public static void main(String[] args) {
        
        // ====== Primitive Data Types ======
        
        // Rarely used small integer types:
        // byte byteVar = 100;               // 1 byte, range: -128 to 127
        // short shortVar = 30000;           // 2 bytes, range: -32,768 to 32,767
        
        int intVar = 100000;              // Commonly used for integers
        long longVar = 10000000000L;      // Commonly used for large integers

        // Rarely used in automation (use double instead):
        // float floatVar = 10.5f;           // 4 bytes (note the 'f')
        double doubleVar = 20.99;         // Commonly used for decimals

        char charVar = 'A';               // For single characters
        boolean boolVar = true;           // True/False values

        
        // ====== Non-Primitive (Reference) Data Types ======
        String strVar = "Hello, Java!";   // String is widely used
        int[] intArray = {1, 2, 3, 4, 5}; // Array (object in Java)
        
        // Printing all values
        System.out.println("=== Commonly Used Primitive Data Types ===");
        System.out.println("intVar: " + intVar);
        System.out.println("longVar: " + longVar);
        System.out.println("doubleVar: " + doubleVar);
        System.out.println("charVar: " + charVar);
        System.out.println("boolVar: " + boolVar);

        System.out.println("\n=== Non-Primitive Data Types ===");
        System.out.println("strVar: " + strVar);
        System.out.print("intArray: ");
        for (int num : intArray) {
            System.out.print(num + " ");
        }

        // If needed, uncomment these for rarely used types:
        // System.out.println("byteVar: " + byteVar);
        // System.out.println("shortVar: " + shortVar);
        // System.out.println("floatVar: " + floatVar);
    }
}
