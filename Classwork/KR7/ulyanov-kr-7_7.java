import java.nio.file.*;
import java.util.*;

class Ulyanov7_7 {
    public static void main(String[] args) throws Exception {
        ArrayList<String> lines = new ArrayList<>();
        try (var stream = Files.lines(Path.of("input01.txt"))) {
            stream.forEach(lines::add);
        }
        Collections.sort(lines);
        lines.forEach(System.out::println);
    }

}
