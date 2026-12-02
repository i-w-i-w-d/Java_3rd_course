import java.util.Scanner;

class Ulyanov5_9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StringBuilder text = new StringBuilder(input.hasNextLine() ? input.nextLine() : "");
        text.reverse();
        System.out.println(text);
    }
}
