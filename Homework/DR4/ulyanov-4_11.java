import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

class Ulyanov4_11 {
    public static void main(String[] args) {
        Department department = new Department("Відділ розробки");
        department.addEmployee("Розробник", "Олена Коваль");
        department.addEmployee("Розробник", "Іван Романюк");
        department.addEmployee("Керівник", "Марія Бондар");
        department.addPosition("Тестувальник");

        if (args.length > 0) {
            System.out.println(department.employeesFor(args[0]));
        } else {
            System.out.println(department);
        }
    }
}

class Department {
    private final String name;
    private final Map<String, Position> positions = new LinkedHashMap<>();

    Department() {
        this("Відділ");
    }

    Department(String name) {
        this.name = name;
    }

    void addPosition(String title) {
        positions.putIfAbsent(title, new Position(title));
    }

    void addEmployee(String title, String employee) {
        addPosition(title);
        List<String> employees = positions.get(title).employees;
        if (!employees.contains(employee)) {
            employees.add(employee);
        }
    }

    List<String> employeesFor(String title) {
        Position position = positions.get(title);
        return position == null ? List.of() : List.copyOf(position.employees);
    }

    @Override
    public String toString() {
        return name + ": " + positions.values();
    }

    @Override
    public boolean equals(Object object) {
        return object instanceof Department other &&
                name.equals(other.name) && positions.equals(other.positions);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, positions);
    }

    class Position {
        private final String title;
        private final List<String> employees;

        Position(String title) {
            this(title, List.of());
        }

        Position(String title, List<String> employees) {
            this.title = title;
            this.employees = new ArrayList<>(employees);
        }

        @Override
        public String toString() {
            return title + " — " + employees;
        }

        @Override
        public boolean equals(Object object) {
            return object instanceof Position other &&
                    title.equals(other.title) && employees.equals(other.employees);
        }

        @Override
        public int hashCode() {
            return Objects.hash(title, employees);
        }
    }
}
