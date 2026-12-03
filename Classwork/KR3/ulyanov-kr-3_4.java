import java.util.*;

class Ulyanov3_4 {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in);
        System.out.println("Введіть n і режим: 1 — з консолі, 2 — випадково.");
        int n = in.nextInt();
        int mode = in.nextInt();
        if (n < 1 || (mode != 1 && mode != 2)) {
            return;
        }
        int[][] matrix = mode == 1 ? read(in, n) : random(n);
        print(matrix);
    }

    static int[][] read(Scanner in, int n) {
        int[][] matrix = new int[n][n];
        for (int[] row : matrix) {
            for (int j = 0; j < n; j++) {
                int value = in.nextInt();
                if (value < -n || value > n) {
                    throw new IllegalArgumentException("Значення має бути в межах [−n, n].");
                }
                row[j] = value;
            }
        }
        return matrix;
    }

    static int[][] random(int n) {
        int[][] matrix = new int[n][n];
        Random random = new Random();
        for (int[] row : matrix) {
            for (int j = 0; j < n; j++) {
                row[j] = n - random.nextInt(2 * n + 1);
            }
        }
        return matrix;
    }

    static void print(int[][] matrix) {
        for (int[] row : matrix) {
            StringJoiner line = new StringJoiner(" ");
            for (int value : row) {
                line.add(Integer.toString(value));
            }
            System.out.println(line);
        }
    }
}
