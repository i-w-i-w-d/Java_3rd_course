package ulyanov.flowers;

import java.util.*;

public class UlyanovBouquet410 {
    private final List<Flower> flowers = new ArrayList<>();
    private final int accessoryPrice;

    public UlyanovBouquet410(int accessoryPrice) {
        this.accessoryPrice = accessoryPrice;
        flowers.add(new Rose(65, 8, 45));
        flowers.add(new Tulip(45, 9, 30));
        flowers.add(new Rose(60, 7, 39));
    }

    public int price() {
        return flowers.stream().mapToInt(flower -> flower.price).reduce(accessoryPrice, Integer::sum);
    }

    public void showByFreshness() {
        PriorityQueue<Flower> queue = new PriorityQueue<>(Comparator.comparingInt((Flower f) -> -f.freshness));
        queue.addAll(flowers);
        while (!queue.isEmpty()) {
            System.out.println(queue.remove());
        }
    }

    public void showByLength(int from, int to) {
        for (Flower flower : flowers) {
            if (flower.stem >= from && flower.stem <= to) {
                System.out.println(flower);
            }
        }
    }

    private abstract static class Flower {
        private final int price;
        private final int freshness;
        private final int stem;

        Flower(int price, int freshness, int stem) {
            this.price = price;
            this.freshness = freshness;
            this.stem = stem;
        }

        abstract String name();

        @Override
        public String toString() {
            return name() + ", " + price + " грн, свіжість " + freshness + ", стебло " + stem + " см";
        }
    }

    private static class Rose extends Flower {
        Rose(int price, int freshness, int stem) {
            super(price, freshness, stem);
        }

        String name() {
            return "Троянда";
        }
    }

    private static class Tulip extends Flower {
        Tulip(int price, int freshness, int stem) {
            super(price, freshness, stem);
        }

        String name() {
            return "Тюльпан";
        }
    }
}
