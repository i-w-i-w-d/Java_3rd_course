import java.util.*;

class Ulyanov8_8 {
    public static void main(String[] args) throws Exception {
        Cafe cafe = new Cafe(2);
        for (int id = 1; id <= 8; id++) {
            cafe.arrive(id, 0);
        }
        List<Thread> cashiers = new ArrayList<>();
        for (int j = 0; j < cafe.queues.size(); j++) {
            int register = j;
            Thread cashier = new Thread(() -> cafe.serve(register, 20 + register * 10));
            cashiers.add(cashier);
            cashier.start();
        }

        for (int id = 9; id <= 12; id++) {
            Thread.sleep(8);
            cafe.arrive(id, id % cashiers.size());
        }
        cafe.closeArrivals();
        for (Thread cashier : cashiers) {
            cashier.join();
        }
    }

    static class Cafe {
        private final List<Deque<Integer>> queues = new ArrayList<>();
        private final boolean[] busy;
        private boolean closed;

        Cafe(int count) {
            busy = new boolean[count];
            for (int i = 0; i < count; i++) {
                queues.add(new ArrayDeque<>());
            }
        }

        synchronized void arrive(int customer, int register) {
            queues.get(register).addLast(customer);
            balance();
            notifyAll();
        }

        private int load(int register) {
            return queues.get(register).size() + (busy[register] ? 1 : 0);
        }

        private void balance() {
            int shortest = 0;
            int longest = 0;
            for (int i = 1; i < queues.size(); i++) {
                if (load(i) <= load(shortest)) {
                    shortest = i;
                }
                if (load(i) > load(longest)) {
                    longest = i;
                }
            }
            if (load(longest) - load(shortest) >= 2) {
                int customer = queues.get(longest).removeLast();
                queues.get(shortest).addLast(customer);
                System.out.printf("Клієнт %d перейшов з каси %d до каси %d%n",
                        customer, longest + 1, shortest + 1);
            }
        }

        synchronized Integer take(int register) throws InterruptedException {
            while (queues.get(register).isEmpty() && !closed) {
                wait();
            }
            Integer customer = queues.get(register).pollFirst();
            busy[register] = customer != null;
            return customer;
        }

        synchronized void finished(int register, int customer) {
            busy[register] = false;
            System.out.printf("Каса %d обслужила клієнта %d%n", register + 1, customer);
            if (!closed) {
                balance();
            }
            notifyAll();
        }

        synchronized void closeArrivals() {
            closed = true;
            notifyAll();
        }

        void serve(int register, int delay) {
            try {
                Integer customer;
                while ((customer = take(register)) != null) {
                    Thread.sleep(delay);
                    finished(register, customer);
                }
            } catch (InterruptedException error) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
