
import java.util.Scanner;

class BinarySubtractionUsing2sComplement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        String a = sc.nextLine();

        System.out.print("Enter second binary number: ");
        String b = sc.nextLine();

        int n = Math.max(a.length(), b.length());

        while (a.length() < n)
            a = "0" + a;

        while (b.length() < n)
            b = "0" + b;

        String comp = "";

        for (int i = 0; i < n; i++) {
            if (b.charAt(i) == '0')
                comp += "1";
            else
                comp += "0";
        }

        int carry = 1;
        String twos = "";

        for (int i = n - 1; i >= 0; i--) {
            int sum = (comp.charAt(i) - '0') + carry;

            twos = (sum % 2) + twos;
            carry = sum / 2;
        }

        String result = "";
        carry = 0;

        for (int i = n - 1; i >= 0; i--) {
            int sum = (a.charAt(i) - '0')
                    + (twos.charAt(i) - '0') + carry;

            result = (sum % 2) + result;
            carry = sum / 2;
        }

        System.out.println("Subtraction Result = " + result);

        sc.close();
    }
}
