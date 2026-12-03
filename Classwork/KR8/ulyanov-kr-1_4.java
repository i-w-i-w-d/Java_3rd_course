import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

class Ulyanov1_4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        BigDecimal value = new BigDecimal(input.next().replace(',', '.'));

        if (value.compareTo(BigDecimal.ZERO) >= 0 && value.compareTo(BigDecimal.valueOf(10000)) <= 0) {
            BigDecimal result = value.pow(8).setScale(4, RoundingMode.HALF_UP);
            System.out.println(result.toPlainString());
        } else {
            System.out.println("Введіть число від 0 до 10000.");
        }
    }
}
