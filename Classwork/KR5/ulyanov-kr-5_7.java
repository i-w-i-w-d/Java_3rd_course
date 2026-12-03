import java.util.Scanner;
import java.util.regex.Pattern;

class Ulyanov5_7 {
    public static void main(String[] args) throws Exception {
        String text = new Scanner(System.in).nextLine();
        String pattern = "(?U)\\b(small|large)\\b";
        System.out.println(Pattern.compile(pattern).matcher(text)
                .replaceAll(word -> "very " + word.group()));
    }

}
