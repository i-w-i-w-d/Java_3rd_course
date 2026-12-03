import java.nio.file.*;
import java.util.*;
import java.util.regex.Pattern;

class Ulyanov7_8 {
    public static void main(String[] args) throws Exception {
        String text = Files.readString(Path.of("input02.txt")).toLowerCase(Locale.ROOT);
        var matcher = Pattern.compile("[\\p{L}\\p{M}\\p{N}]+(?:['’][\\p{L}\\p{M}\\p{N}]+)*").matcher(text);
        Map<String, Integer> counts = new HashMap<>();
        int total = 0;
        List<String> words = matcher.results().map(match -> match.group()).toList();
        total = words.size();
        for (String word : words) {
            counts.compute(word, (key, count) -> count == null ? 1 : count + 1);
        }
        for (String word : args) {
            int count = counts.getOrDefault(word.toLowerCase(Locale.ROOT), 0);
            double frequency = total == 0 ? 0 : (double) count / total;
            System.out.printf(Locale.ROOT, "%s: %.6f%n", word, frequency);
        }
    }

}
