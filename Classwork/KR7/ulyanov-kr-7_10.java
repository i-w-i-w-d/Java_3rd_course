import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

class Ulyanov7_10 {
    public static void main(String[] args) throws IOException {
        List<UlyanovPoint> points = new ArrayList<>();
        try (Scanner input = new Scanner(Path.of("input03.txt"))) {
            int n = input.nextInt();
            for (int i = 0; i < n; i++) {
                points.add(new UlyanovPoint(input.nextBigDecimal().stripTrailingZeros(),
                        input.nextBigDecimal().stripTrailingZeros()));
            }
        }

        Map<UlyanovLine, Set<UlyanovPoint>> lines = new HashMap<>();
        for (int i = 0; i < points.size(); i++) {
            UlyanovPoint first = points.get(i);
            for (int j = i + 1; j < points.size(); j++) {
                UlyanovPoint second = points.get(j);
                if (!first.equals(second)) {
                    UlyanovLine line = through(first, second);
                    Set<UlyanovPoint> onLine = lines.computeIfAbsent(line, key -> new HashSet<>());
                    java.util.Collections.addAll(onLine, first, second);
                }
            }
        }

        List<String> output = new ArrayList<>();
        for (Map.Entry<UlyanovLine, Set<UlyanovPoint>> entry : lines.entrySet()) {
            UlyanovLine line = entry.getKey();
            output.add(line.a() + "x + (" + line.b() + ")y + (" + line.c() +
                    ") = 0; точок: " + entry.getValue().size());
        }
        output.sort(null);
        Files.write(Path.of("output-7_10.txt"), output);
    }

    static UlyanovLine through(UlyanovPoint first, UlyanovPoint second) {
        BigDecimal a = second.y().subtract(first.y());
        BigDecimal b = first.x().subtract(second.x());
        BigDecimal c = a.multiply(first.x()).add(b.multiply(first.y())).negate();
        int scale = Math.max(a.scale(), Math.max(b.scale(), c.scale()));

        BigInteger integerA = a.setScale(scale).unscaledValue();
        BigInteger integerB = b.setScale(scale).unscaledValue();
        BigInteger integerC = c.setScale(scale).unscaledValue();
        BigInteger divisor = integerA.gcd(integerB).gcd(integerC);
        if (integerA.signum() < 0 || (integerA.signum() == 0 && integerB.signum() < 0)) {
            divisor = divisor.negate();
        }
        return new UlyanovLine(integerA.divide(divisor), integerB.divide(divisor), integerC.divide(divisor));
    }
}

record UlyanovPoint(BigDecimal x, BigDecimal y) {}

record UlyanovLine(BigInteger a, BigInteger b, BigInteger c) {}
