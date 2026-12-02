import java.util.concurrent.ConcurrentHashMap;

class Ulyanov8_5Theory {
    public static void main(String[] args) throws InterruptedException {
        ConcurrentHashMap<String, Integer> counts = new ConcurrentHashMap<>();
        Runnable count = () -> {
            for (int i = 0; i < 1000; i++) {
                counts.merge("a", 1, Integer::sum);
            }
        };

        Thread first = new Thread(count);
        Thread second = new Thread(count);
        first.start();
        second.start();
        first.join();
        second.join();

        System.out.println("ConcurrentHashMap підтримує одночасну роботу потоків.");
        System.out.println("HashMap потребує зовнішньої синхронізації, якщо потоки змінюють дані.");
        System.out.println("У ConcurrentHashMap ключ і значення не можуть бути null.");
        System.out.println("Два потоки з атомарним merge: " + counts.get("a"));
    }
}
