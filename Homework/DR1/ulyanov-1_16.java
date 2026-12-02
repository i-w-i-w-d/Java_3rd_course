import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.Scanner;

class Ulyanov1_16 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Введіть два цілі числа:");
        BigInteger first = input.nextBigInteger();
        BigInteger second = input.nextBigInteger();
        System.out.println("Добуток: " + first.multiply(second));

        if (second.signum() == 0) {
            System.out.println("Ділення на нуль.");
            return;
        }

        BigDecimal dividend = new BigDecimal(first);
        BigDecimal divisor = new BigDecimal(second);
        BigDecimal quotient;
        try {
            quotient = dividend.divide(divisor);
        } catch (ArithmeticException exception) {
            quotient = dividend.divide(divisor, new MathContext(50, RoundingMode.HALF_UP));
        }
        System.out.println("Частка: " + quotient.stripTrailingZeros().toPlainString());
    }
}
