
import java.util.Scanner;

public class SockMerchant {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Get number of socks
        int n = sc.nextInt();

        // Declare array
        int[] ar = new int[n];

        // Get sock colors
        for (int i = 0; i < n; i++) {
            ar[i] = sc.nextInt();
        }

        int pairs = 0;

        // Check matching colors
        for (int i = 0; i < n; i++) {

            if (ar[i] != -1) {
                int count = 1;

                for (int j = i + 1; j < n; j++) {

                    if (ar[i] == ar[j]) {
                        count++;
                        ar[j] = -1;
                    }
                }

                pairs = pairs + count / 2;
            }
        }

        System.out.println(pairs);

        sc.close();
    }
}
