import java.util.*;

class Ulyanov4_12 {
    public static void main(String[] args) throws Exception {
        Payment payment = new Payment();
        payment.add("Зошит", 25, 2);
        payment.add("Ручка", 17, 1);
        System.out.println(payment);
        System.out.println("Разом: " + payment.total() + " грн");
    }

    static class Payment {
        private final List<Item> items = new ArrayList<>();

        void add(String name, int price, int quantity) {
            items.add(new Item(name, price, quantity));
        }

        long total() {
            long sum = 0;
            for (int i = 0; i < items.size(); i++) {
                sum += items.get(i).cost();
            }
            return sum;
        }

        @Override
        public String toString() {
            return items.toString();
        }

        class Item {
            private final String name;
            private final int price;
            private final int quantity;

            Item(String name, int price, int quantity) {
                this.name = name;
                this.price = price;
                this.quantity = quantity;
            }

            long cost() {
                return (long) price * quantity;
            }

            @Override
            public String toString() {
                return name + " × " + quantity + ": " + cost() + " грн";
            }
        }
    }
}
