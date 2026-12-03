import java.nio.file.*;
import java.io.*;

class Ulyanov6_6 {
    public static void main(String[] args) throws Exception {
        convert(Path.of("input01.txt"), Path.of("output-6_6.txt"));
    }

    static void convert(Path source, Path target) throws IOException {
        char[] text = Files.readString(source).toCharArray();
        for (int j = 0; j < text.length; j++) {
            if (text[j] == '0' || text[j] == '1') {
                text[j] = (char) (text[j] ^ 1);
            }
        }
        Files.writeString(target, new String(text));
    }
}
