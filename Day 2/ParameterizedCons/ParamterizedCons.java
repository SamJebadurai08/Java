import java.util.Scanner;

public class ParamterizedCons {
    double x;
    int n;

    ParamterizedCons(double x, int n) {
        this.x = x;
        this.n = n;
    }

    void printSeries() {
        double term = 1;
        for (int i = 1; i <= n; i++) {
            term = term / x;
            System.out.println("1/" + x + "^" + i + " = " + term);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x: ");
        double x = sc.nextDouble();
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        new ParamterizedCons(x, n).printSeries();
    }
}