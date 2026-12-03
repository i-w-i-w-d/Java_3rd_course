import java.util.concurrent.*;

class Ulyanov8_6 {
    public static void main(String[] args) throws Exception {
        int t1 = args.length > 0 ? Integer.parseInt(args[0]) : 20;
        int t2 = args.length > 1 ? Integer.parseInt(args[1]) : 35;
        int count = args.length > 2 ? Integer.parseInt(args[2]) : 5;
        if (t1 < 0 || t2 < 0 || count < 0) {
            return;
        }
        BlockingQueue<Integer> queue = new LinkedTransferQueue<>();
        Thread producer = new Thread(() -> produce(queue, t1, count));
        Thread consumer = new Thread(() -> consume(queue, t2, count));
        Thread[] threads = {consumer, producer};
        for (Thread thread : threads) {
            thread.start();
        }
        for (Thread thread : threads) {
            thread.join();
        }
    }

    static void produce(BlockingQueue<Integer> queue, int delay, int count) {
        try {
            for (int number = 1; number <= count; number++) {
                Thread.sleep(delay);
                queue.put(number);
            }
        } catch (InterruptedException error) {
            Thread.currentThread().interrupt();
        }
    }

    static void consume(BlockingQueue<Integer> queue, int delay, int count) {
        try {
            for (int i = 0; i < count; i++) {
                int message = queue.take();
                Thread.sleep(delay);
                System.out.println("Повідомлення " + message);
            }
        } catch (InterruptedException error) {
            Thread.currentThread().interrupt();
        }
    }
}
