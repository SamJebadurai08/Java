
import java.util.Scanner;

class OverflowDetection {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        String a = sc.nextLine();

        System.out.print("Enter second binary number: ");
        String b = sc.nextLine();

        System.out.print("Enter bit size: ");
        int n = sc.nextInt();

        while (a.length() < n)
            a = "0" + a;

        while (b.length() < n)
            b = "0" + b;

        int carry = 0;
        String result = "";

        for (int i = n - 1; i >= 0; i--) {

            int sum = (a.charAt(i) - '0')
                    + (b.charAt(i) - '0') + carry;

            result = (sum % 2) + result;
            carry = sum / 2;
        }

        System.out.println("Binary Sum = " + result);

        if (carry == 1)
            System.out.println("Overflow Occurred");
        else
            System.out.println("No Overflow");

        sc.close();
    }
}
