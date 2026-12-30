
import java.util.Scanner;

class HexaDecimalToDecimal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hexadecimal number: ");
        String hex = sc.nextLine();

        char last = Character.toUpperCase(
                        hex.charAt(hex.length() - 1));

        int value = Character.digit(last, 16);

        if (value % 2 == 0)
            System.out.println("Even Number");
        else
            System.out.println("Odd Number");

        sc.close();
    }
}
