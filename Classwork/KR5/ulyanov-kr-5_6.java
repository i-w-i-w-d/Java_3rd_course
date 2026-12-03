import java.util.Scanner;

class Ulyanov5_6 {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in);
        String text = in.nextLine();
        System.out.println(text.replaceAll("[0-9]", "").replaceAll("([+-])", "$1$1"));
        System.out.println(text.replaceAll("\\+([0-9])", "$1"));
        System.out.println(text.replaceAll("(?<=с)в", ""));
        System.out.println(text.replace("ph", "f"));
        StringBuilder result = new StringBuilder();
        boolean space = false;
        for (char c : text.toCharArray()) {
            if (c != ' ' || !space) {
                result.append(c);
            }
            space = c == ' ';
        }
        System.out.println(result);
    }

}
