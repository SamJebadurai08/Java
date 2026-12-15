
import java.util.Arrays;

public class parallelPrefix {

    public static double[] computeDailyBalances(
            double initialCapital, double[] factors) {

        if (!Double.isFinite(initialCapital)) {
            throw new IllegalArgumentException("Invalid capital");
        }

        if (!Arrays.stream(factors).allMatch(Double::isFinite)) {
            throw new IllegalArgumentException("Invalid factors");
        }

        double[] balances = Arrays.copyOf(factors, factors.length);

        Arrays.parallelPrefix(balances, (a, b) -> a * b);

        for (int i = 0; i < balances.length; i++) {
            balances[i] *= initialCapital;
        }

        if (!Arrays.stream(balances).allMatch(Double::isFinite)) {
            throw new IllegalArgumentException("Invalid balance");
        }

        return balances;
    }

    public static void main(String[] args) {

        double initialCapital = 1000;

        double[] factors = {1.01, 0.99, 1.02};

        double[] result = computeDailyBalances(initialCapital, factors);

        System.out.println(Arrays.toString(result));
    }
}
