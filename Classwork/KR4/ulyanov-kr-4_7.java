import java.util.*;

class Ulyanov4_7 {
    public static void main(String[] args) throws Exception {
        Quad[] shapes = {
            new Quad(0, 0, 2, 0, 2, 2, 0, 2),
            new Quad(1, 1, 2, 1, 2, 2, 1, 2),
            new Quad(0, 0, 4, 0, 4, 2, 0, 2),
            new Quad(0, 0, 5, 0, 5, 3, 0, 3),
            new Quad(0, 0, 2, 1, 4, 0, 2, -1),
            new Quad(0, 0, 3, 0, 2, 2, 0, 1)
        };
        String[] types = {"Квадрат", "Прямокутник", "Ромб", "Довільний"};
        for (String type : types) {
            List<Quad> group = new ArrayList<>(Arrays.asList(shapes));
            group.removeIf(shape -> !type.equals(shape.type()));
            System.out.println(type + ": " + group.size());
            if (!group.isEmpty()) {
                printExtremes(group, "Площа", Comparator.comparingDouble(Quad::area));
                printExtremes(group, "Периметр", Comparator.comparingDouble(Quad::perimeter));
            }
        }
    }

    static void printExtremes(List<Quad> group, String label, Comparator<Quad> order) {
        System.out.println(label + " мін.: " + Collections.min(group, order));
        System.out.println(label + " макс.: " + Collections.max(group, order));
    }

    static class Quad {
        private final double[] points;

        Quad(double... points) {
            this.points = points;
        }

        double dx(int side) {
            return points[(2 * side + 2) % 8] - points[2 * side];
        }

        double dy(int side) {
            return points[(2 * side + 3) % 8] - points[2 * side + 1];
        }

        double side(int side) {
            return Math.hypot(dx(side), dy(side));
        }

        double perimeter() {
            return side(0) + side(1) + side(2) + side(3);
        }

        double area() {
            double sum = 0;
            for (int j = 0; j < 8; j += 2) {
                sum += points[j] * points[(j + 3) % 8] - points[j + 1] * points[(j + 2) % 8];
            }
            return Math.abs(sum) / 2;
        }

        String type() {
            boolean equalSides = true;
            boolean rightAngles = true;
            for (int i = 0; i < 4; i++) {
                int next = (i + 1) % 4;
                equalSides &= Math.abs(side(i) - side(next)) < 1e-9;
                rightAngles &= Math.abs(dx(i) * dx(next) + dy(i) * dy(next)) < 1e-9;
            }
            if (rightAngles) {
                return equalSides ? "Квадрат" : "Прямокутник";
            }
            return equalSides ? "Ромб" : "Довільний";
        }

        @Override
        public String toString() {
            return Arrays.toString(points) + ", площа " + area() + ", периметр " + perimeter();
        }
    }
}
