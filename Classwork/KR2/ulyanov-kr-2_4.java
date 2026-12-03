import java.util.Scanner;
import java.math.BigInteger;

class Ulyanov2_4 {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in);
        if (!in.hasNextInt()) {
            System.out.println("Число не натуральне!");
            return;
        }
        int n = in.nextInt();
        if (n < 0) {
            System.out.println("Число не натуральне!");
            return;
        }
        System.out.println("Цикл: " + iterative(n));
        System.out.println("Рекурсія: " + recursive(n));
    }

    static BigInteger iterative(int n) {
        BigInteger product = BigInteger.ONE;
        for (int k = n; k > 1; k--) {
            product = BigInteger.valueOf(k).multiply(product);
        }
        return product;
    }

    static BigInteger recursive(int n) {
        return range(2, n);
    }

    static BigInteger range(int from, int to) {
        if (from > to) {
            return BigInteger.ONE;
        }
        if (from == to) {
            return BigInteger.valueOf(from);
        }
        int middle = from + (to - from) / 2;
        return range(from, middle).multiply(range(middle + 1, to));
    }
}