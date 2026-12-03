import java.util.*;

class Ulyanov7_9 {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int step = args.length == 0 ? 2 : Integer.parseInt(args[0]);
        if (n < 1 || step < 1) {
            return;
        }
        long array = run(new ArrayList<>(), n, step);
        long linked = run(new LinkedList<>(), n, step);
        if (array == linked) {
            System.out.println("Час однаковий.");
        } else {
            System.out.println("Швидше в цьому запуску: " + (array < linked ? "ArrayList" : "LinkedList"));
        }
        System.out.println("ArrayList зсуває елементи при видаленні, LinkedList шукає вузол за індексом.");
    }

    static long run(List<Integer> people, int n, int step) {
        for (int j = 1; j <= n; j++) {
            people.add(j);
        }
        long start = System.nanoTime();
        int position = 0;
        while (people.size() > 1) {
            position = (int) Math.floorMod((long) position + step - 1, people.size());
            people.remove(position);
        }
        long elapsed = System.nanoTime() - start;
        System.out.printf("%s: переможець %d, %d нс%n",
                people.getClass().getSimpleName(), people.get(0), elapsed);
        return elapsed;
    }
}
