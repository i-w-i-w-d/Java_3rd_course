import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

class Ulyanov8_5 {
    public static void main(String[] args) throws InterruptedException {
        Destination lviv = new Destination("Львів", 1);
        Destination prague = new Destination("Прага", 1);
        Destination rome = new Destination("Рим", 2);
        Destination madrid = new Destination("Мадрид", 2);
        Destination lisbon = new Destination("Лісабон", 3);

        List<Flight> flights = List.of(
                new Flight(lviv, 1, 70, 65, true, true),
                new Flight(prague, 2, 100, 90, false, true),
                new Flight(rome, 2, 150, 140, true, false),
                new Flight(madrid, 2, 180, 160, false, false),
                new Flight(lisbon, 3, 210, 190, true, true),
                new Flight(lisbon, 2, 120, 90, false, true));

        Airport airport = new Airport(2, 1);
        List<Thread> threads = new ArrayList<>();
        for (Flight flight : flights) {
            Thread thread = new Thread(() -> airport.handle(flight));
            threads.add(thread);
            thread.start();
        }
        for (Thread thread : threads) {
            thread.join();
        }
    }
}

record Destination(String name, int zone) {}

record Flight(Destination destination, int range, int capacity, int passengers,
              boolean boarding, boolean terminal) {}

class Airport {
    private final Semaphore terminals;
    private final Semaphore stairs;

    Airport(int terminalCount, int stairCount) {
        terminals = new Semaphore(terminalCount, true);
        stairs = new Semaphore(stairCount, true);
    }

    void handle(Flight flight) {
        String name = flight.destination().name();
        if (flight.range() < flight.destination().zone() || flight.passengers() > flight.capacity()) {
            System.out.println(name + ": літак не підходить для рейсу.");
            return;
        }

        Semaphore resource = flight.terminal() ? terminals : stairs;
        String place = flight.terminal() ? "термінал" : "трап";
        String operation = flight.boarding() ? "посадка" : "висадка";
        try {
            resource.acquire();
            try {
                System.out.println(name + ": " + operation + " через " + place);
                Thread.sleep(10L + flight.passengers());
                System.out.println(name + ": завершено, пасажирів " + flight.passengers());
            } finally {
                resource.release();
            }
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        }
    }
}
