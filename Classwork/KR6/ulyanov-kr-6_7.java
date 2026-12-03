import java.nio.ByteBuffer;
import java.nio.file.*;

class Ulyanov6_7 {
    public static void main(String[] args) throws Exception {
        var bytes = ByteBuffer.wrap(Files.readAllBytes(Path.of("input01.bin")));
        if (bytes.remaining() % Double.BYTES != 0) {
            throw new IllegalArgumentException("Неповний запис double.");
        }
        double sum = 0;
        while (bytes.hasRemaining()) {
            sum += bytes.getDouble();
        }
        System.out.println("Сума: " + sum);
    }

}
