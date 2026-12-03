import java.util.Scanner;
import java.util.regex.Pattern;

class Ulyanov5_8 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        System.out.println(add(input.nextLine(), input.nextLine()));
    }

    static int add(String a, String b) {
        return Math.addExact(parse(a), parse(b));
    }

    static int parse(String text) {
        int sum = 0;
        for (String digits : text.split("[^0-9]+")) {
            if (!digits.isEmpty()) {
                sum = Math.addExact(sum, Integer.parseInt(digits));
            }
        }
        return sum;
    }
}
