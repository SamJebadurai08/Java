
class SafeMath {

    // Addition with overflow detection
    static long add(int a, int b) {

        long result = (long) a + b;

        if (result > Integer.MAX_VALUE ||
            result < Integer.MIN_VALUE) {

            throw new ArithmeticException(
                "Integer overflow in addition");
        }

        return result;
    }

    // Multiplication with overflow detection
    static long multiply(int a, int b) {

        long result = (long) a * b;

        if (result > Integer.MAX_VALUE ||
            result < Integer.MIN_VALUE) {

            throw new ArithmeticException(
                "Integer overflow in multiplication");
        }

        return result;
    }

    // Byte conversion with truncation detection
    static byte toByte(int value) {

        if (value < Byte.MIN_VALUE ||
            value > Byte.MAX_VALUE) {

            throw new ArithmeticException(
                "Byte overflow: value cannot fit in byte");
        }

        return (byte) value;
    }
}

public class Main {

    public static void main(String[] args) {

        // Test 1: Integer addition
        try {
            long result = SafeMath.add(
                Integer.MAX_VALUE, 1);

            System.out.println("Addition: " + result);

        } catch (ArithmeticException e) {
            System.out.println("Addition Error: "
                    + e.getMessage());
        }

        // Test 2: Integer multiplication
        try {
            long result = SafeMath.multiply(
                100000, 100000);

            System.out.println("Multiplication: " + result);

        } catch (ArithmeticException e) {
            System.out.println("Multiplication Error: "
                    + e.getMessage());
        }

        // Test 3: Integer to byte conversion
        try {
            byte result = SafeMath.toByte(200);

            System.out.println("Byte Value: " + result);

        } catch (ArithmeticException e) {
            System.out.println("Byte Error: "
                    + e.getMessage());
        }
    }
}
