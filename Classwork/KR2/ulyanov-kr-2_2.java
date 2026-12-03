import java.util.Scanner;

class Ulyanov2_2 {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in);
        long value = in.nextLong();
        int position = in.nextInt();
        int bit = in.nextInt();
        if (value < 0 || value > 0xFFFFFFFFL || position < 1 || position > 32 || (bit != 0 && bit != 1)) {
            System.out.println("Некоректні дані.");
            return;
        }
        long mask = 1L << (position - 1);
        long result = value;
        if ((value & mask) != bit * mask) {
            result ^= mask;
        }
        System.out.printf("%d 0x%X %s%n", result, result, Long.toBinaryString(result));
    }

}