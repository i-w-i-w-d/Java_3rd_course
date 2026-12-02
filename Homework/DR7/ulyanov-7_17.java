import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Scanner;

class Ulyanov7_17 {
    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        System.out.println("Введіть x і y центра кола та радіус:");
        double centerX = input.nextDouble();
        double centerY = input.nextDouble();
        double radius = input.nextDouble();

        PriorityQueue<Cell> cells = new PriorityQueue<>(Comparator
                .comparingDouble(Cell::distance)
                .thenComparingLong(Cell::x)
                .thenComparingLong(Cell::y));

        for (long x = (long) Math.ceil(centerX - radius); x < Math.floor(centerX + radius); x++) {
            for (long y = (long) Math.ceil(centerY - radius); y < Math.floor(centerY + radius); y++) {
                double farX = Math.max(Math.abs(x - centerX), Math.abs(x + 1.0 - centerX));
                double farY = Math.max(Math.abs(y - centerY), Math.abs(y + 1.0 - centerY));
                if (Math.hypot(farX, farY) <= radius) {
                    double nearX = Math.max(0, Math.max(x - centerX, centerX - (x + 1.0)));
                    double nearY = Math.max(0, Math.max(y - centerY, centerY - (y + 1.0)));
                    cells.add(new Cell(x, y, Math.hypot(nearX, nearY)));
                }
            }
        }

        try (BufferedWriter output = Files.newBufferedWriter(Path.of("output.txt"))) {
            while (!cells.isEmpty()) {
                Cell cell = cells.poll();
                output.write(cell.x() + " " + cell.y() + " " + cell.distance());
                output.newLine();
            }
        }
    }
}

record Cell(long x, long y, double distance) {}
