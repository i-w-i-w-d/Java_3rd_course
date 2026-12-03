import java.util.Scanner;

class Ulyanov2_3 {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int k = in.nextInt();
        if (n < 1 || k < 0 || k > n) {
            return;
        }
        System.out.println("Перестановки:");
        int[] order = new int[n];
        for (int j = 0; j < n; j++) {
            order[j] = j + 1;
        }
        do {
            print(order);
        } while (next(order));
        System.out.println("Комбінації:");
        combinations(new int[k], 0, 1, n);
    }
    static boolean next(int[] order) {
        int index = order.length - 2;
        while (index >= 0 && order[index] > order[index + 1]) {
            index--;
        }
        if (index < 0) {
            return false;
        }
        int other = order.length - 1;
        while (order[other] < order[index]) {
            other--;
        }
        swap(order, index, other);
        for (int left = index + 1, right = order.length - 1; left < right; left++, right--) {
            swap(order, left, right);
        }
        return true;
    }

    static void swap(int[] order, int first, int second) {
        int saved = order[first];
        order[first] = order[second];
        order[second] = saved;
    }

    static void combinations(int[] values, int depth, int start, int n) {
        if (depth == values.length) {
            print(values);
            return;
        }
        for (int value = start; value <= n - values.length + depth + 1; value++) {
            values[depth] = value;
            combinations(values, depth + 1, value + 1, n);
        }
    }

    static void print(int[] values) {
        StringBuilder line = new StringBuilder();
        for (int value : values) {
            if (line.length() > 0) {
                line.append(' ');
            }
            line.append(value);
        }
        System.out.println(line);
    }
}