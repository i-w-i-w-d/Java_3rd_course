import java.util.*;

class Ulyanov2_5 {
    public static void main(String[] args) throws Exception {
        int limit = args.length == 0 ? 87539319 : Integer.parseInt(args[0]);
        Map<Long, List<String>> pairs = new LinkedHashMap<>();
        for (long a = 1; cube(a) + cube(a) <= limit; a++) {
            for (long b = a; cube(a) + cube(b) <= limit; b++) {
                long sum = cube(a) + cube(b);
                pairs.computeIfAbsent(sum, key -> new ArrayList<>()).add(a + "^3 + " + b + "^3");
            }
        }
        pairs.entrySet().stream().filter(entry -> entry.getValue().size() >= 2)
                .sorted(Map.Entry.comparingByKey()).forEach(entry ->
                    System.out.println(entry.getKey() + " = " + String.join(" = ", entry.getValue())));
    }

    static long cube(long n) {
        return n * n * n;
    }
}