import java.util.*;
import java.util.concurrent.*;

class Ulyanov8_7 {
    public static void main(String[] args) throws Exception {
        if (args.length != 0 && args.length != 8) {
            System.out.println("Параметри: оператори клієнти t1 t2 t3 t4 t5 t6 (мс)");
            return;
        }
        int[] settings = {2, 6, 1, 5, 35, 50, 5, 12};
        for (int j = 0; j < args.length; j++) {
            settings[j] = Integer.parseInt(args[j]);
        }
        int operators = settings[0], clients = settings[1];
        if (operators < 1 || clients < 0 || settings[2] < 0 || settings[2] > settings[3] ||
                settings[4] < 0 || settings[4] > settings[5] ||
                settings[6] < 0 || settings[6] > settings[7]) {
            return;
        }
        Queue<Integer> free = new LinkedBlockingQueue<>();
        for (int j = 1; j <= operators; j++) {
            free.add(j);
        }
        List<Thread> threads = new ArrayList<>();
        for (int j = 1; j <= clients; j++) {
            Thread.sleep(random(settings[2], settings[3]));
            int client = j;
            Thread thread = new Thread(() -> call(free, client, settings));
            threads.add(thread);
            thread.start();
        }
        for (Thread thread : threads) {
            thread.join();
        }
    }

    static long random(int from, int to) {
        return ThreadLocalRandom.current().nextLong(from, (long) to + 1);
    }

    static void call(Queue<Integer> free, int client, int[] settings) {
        try {
            Integer operator;
            while ((operator = free.poll()) == null) {
                System.out.println("Клієнт " + client + " передзвонить.");
                Thread.sleep(random(settings[6], settings[7]));
            }
            try {
                System.out.println("Клієнт " + client + " говорить з оператором " + operator);
                Thread.sleep(random(settings[4], settings[5]));
                System.out.println("Клієнт " + client + " обслужений.");
            } finally {
                free.add(operator);
            }
        } catch (InterruptedException error) {
            Thread.currentThread().interrupt();
        }
    }
}
