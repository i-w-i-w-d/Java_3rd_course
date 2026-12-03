import java.io.*;
import java.util.regex.Pattern;

class Ulyanov3_7 {
    public static void main(String[] args) throws Exception {
        int lines = 0;
        long symbols = 0;
        long words = 0;
        Pattern word = Pattern.compile("(?U)\\S+");
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        for (String line = input.readLine(); line != null; line = input.readLine()) {
            lines++;
            symbols += line.codePoints().count();
            words += word.matcher(line).results().count();
        }
        System.out.printf("Символів: %d%nСлів: %d%nРядків: %d%n", symbols, words, lines);
    }

}
