import java.util.Collection;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

class Ulyanov7_5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Для кожної множини введіть кількість чисел і самі числа.");
        IntegerSet first = readSet(input);
        IntegerSet second = readSet(input);
        System.out.println("Перетин: " + first.intersection(second));
        System.out.println("Об’єднання: " + first.union(second));
    }

    static IntegerSet readSet(Scanner input) {
        int count = input.nextInt();
        Set<Integer> numbers = new TreeSet<>();
        for (int i = 0; i < count; i++) {
            numbers.add(input.nextInt());
        }
        return new IntegerSet(numbers);
    }
}

class IntegerSet {
    private final Set<Integer> numbers;

    IntegerSet(Collection<Integer> numbers) {
        this.numbers = new TreeSet<>(numbers);
    }

    IntegerSet intersection(IntegerSet other) {
        Set<Integer> result = new TreeSet<>(numbers);
        result.retainAll(other.numbers);
        return new IntegerSet(result);
    }

    IntegerSet union(IntegerSet other) {
        Set<Integer> result = new TreeSet<>(numbers);
        result.addAll(other.numbers);
        return new IntegerSet(result);
    }

    @Override
    public String toString() {
        return numbers.toString();
    }
}
