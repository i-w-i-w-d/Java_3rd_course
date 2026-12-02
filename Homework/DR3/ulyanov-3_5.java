import java.util.Scanner;

class Ulyanov3_5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Введіть кількість чисел, а потім самі числа:");
        int n = input.nextInt();
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = input.nextInt();
        }

        Integer found = null;
        for (int number : numbers) {
            if (isPalindrome(number)) {
                if (found != null) {
                    System.out.println(number);
                    return;
                }
                found = number;
            }
        }

        System.out.println(found == null ? "Паліндромів немає" : found);
    }

    static boolean isPalindrome(int number) {
        String digits = Integer.toString(number);
        return digits.contentEquals(new StringBuilder(digits).reverse());
    }
}
