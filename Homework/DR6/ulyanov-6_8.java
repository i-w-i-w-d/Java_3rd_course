import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Ulyanov6_8 {
    public static void main(String[] args) throws IOException {
        List<Toy> toys = readToys(Path.of(args.length == 0 ? "input.bin" : args[0]));
        Comparator<Toy> byPrice = Comparator.comparing(Toy::price);

        print("а) До 40 грн", toys.stream()
                .filter(toy -> toy.price().compareTo(BigDecimal.valueOf(40)) <= 0)
                .toList());

        print("б) Для дітей від 3 до 7 років", toys.stream()
                .filter(toy -> toy.fitsAges(3, 7))
                .toList());

        BigDecimal maxPrice = toys.stream().map(Toy::price)
                .max(BigDecimal::compareTo).orElse(BigDecimal.ZERO);
        print("в) У межах 50 грн від найдорожчої", toys.stream()
                .filter(toy -> maxPrice.subtract(toy.price()).compareTo(BigDecimal.valueOf(50)) <= 0)
                .toList());

        print("г) Найдорожчий конструктор", toys.stream()
                .filter(Toy::isConstructionSet).max(byPrice).stream().toList());

        print("д) Кубики", toys.stream()
                .filter(toy -> toy.name().equalsIgnoreCase("Кубики"))
                .toList());

        List<Toy> cheapest = toys.stream().sorted(byPrice).limit(2).toList();
        boolean fitsBudget = cheapest.size() == 2 &&
                cheapest.get(0).price().add(cheapest.get(1).price())
                        .compareTo(BigDecimal.valueOf(20)) <= 0;
        print("е) Дві найдешевші за сумою до 20 грн", fitsBudget ? cheapest : List.of());

        print("є) Конструктори за 22 грн для дітей від 5 до 10 років", toys.stream()
                .filter(toy -> toy.isConstructionSet() && toy.fitsAges(5, 10) &&
                        toy.price().compareTo(BigDecimal.valueOf(22)) == 0)
                .toList());
    }

    static List<Toy> readToys(Path file) throws IOException {
        List<Toy> toys = new ArrayList<>();
        try (DataInputStream input = new DataInputStream(
                new BufferedInputStream(Files.newInputStream(file)))) {
            int count = input.readInt();
            for (int i = 0; i < count; i++) {
                String name = input.readUTF();
                BigDecimal price = BigDecimal.valueOf(input.readInt(), 2);
                toys.add(new Toy(name, price, input.readInt(), input.readInt()));
            }
        }
        return toys;
    }

    static void print(String title, List<Toy> toys) {
        System.out.println(title);
        if (toys.isEmpty()) {
            System.out.println("Немає");
        } else {
            toys.forEach(System.out::println);
        }
    }
}

record Toy(String name, BigDecimal price, int minAge, int maxAge) {
    boolean fitsAges(int from, int to) {
        return minAge <= from && maxAge >= to;
    }

    boolean isConstructionSet() {
        return name.equalsIgnoreCase("Конструктор");
    }

    @Override
    public String toString() {
        return name + ", " + price.toPlainString() + " грн, " + minAge + "–" + maxAge + " років";
    }
}
