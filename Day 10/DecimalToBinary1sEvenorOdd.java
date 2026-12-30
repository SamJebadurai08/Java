
import java.util.Scanner;

class DecimalToBinary1sEvenorOdd {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();

        String binary = "";
        int count = 0;

        if (n == 0)
            binary = "0";

        while (n > 0) {

            int r = n % 2;

            binary = r + binary;

            if (r == 1)
                count++;

            n = n / 2;
        }

        System.out.println("Binary = " + binary);
        System.out.println("Number of 1s = " + count);

        if (count % 2 == 0)
            System.out.println("Even number of 1s");
        else
            System.out.println("Odd number of 1s");

        sc.close();
    }
}
