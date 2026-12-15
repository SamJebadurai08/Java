
import java.util.Arrays;

public class Divergent {

    public static int firstDiffIndex(byte[] primary, byte[] replica) {

        return Arrays.mismatch(primary, replica);
    }

    public static void main(String[] args) {

        byte[] primary = {10, 20, 30, 40};
        byte[] replica = {10, 20, 35, 40};

        System.out.println(firstDiffIndex(primary, replica));

        byte[] a = {10, 20, 30};
        byte[] b = {10, 20, 30};

        System.out.println(firstDiffIndex(a, b));

        byte[] c = {10, 20};
        byte[] d = {10, 20, 30};

        System.out.println(firstDiffIndex(c, d));
    }
}
