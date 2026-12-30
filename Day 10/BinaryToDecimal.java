
import java.util.Scanner;

class BinarytoDecimal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter binary number: ");
        String binary = sc.nextLine();

        int decimal = 0;

        for (int i = 0; i < binary.length(); i++) {

            int digit = binary.charAt(i) - '0';

            decimal = decimal * 2 + digit;
        }

        System.out.println("Decimal = " + decimal);

        sc.close();
    }
}
