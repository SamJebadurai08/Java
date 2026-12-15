
import java.util.Arrays;

public class Unsigned {

    public static int compareUnsignedHeaders(
            byte[] left, byte[] right) {

        return Arrays.compareUnsigned(left, right);
    }

    public static void main(String[] args) {

        byte[] a = {(byte) 200};
        byte[] b = {(byte) 50};
        byte[] c = {(byte) 127};

        System.out.println(compareUnsignedHeaders(a, b) > 0);
        System.out.println(compareUnsignedHeaders(a, c) > 0);

        if (compareUnsignedHeaders(a, b) <= 0) {
            throw new AssertionError("Unsigned comparison failed");
        }

        if (compareUnsignedHeaders(a, c) <= 0) {
            throw new AssertionError("Unsigned comparison failed");
        }

        System.out.println("All assertions passed");
    }
}
