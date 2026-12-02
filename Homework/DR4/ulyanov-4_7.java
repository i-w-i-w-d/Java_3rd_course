import java.util.List;

class Ulyanov4_7 {
    public static void main(String[] args) {
        City capital = new City("Столичне");
        City port = new City("Приморське");
        City hill = new City("Гірське");

        Region central = new Region(capital, List.of(
                new District("Столичний", 1200, List.of(capital)),
                new District("Гірський", 700, List.of(hill))));
        Region coastal = new Region(port, List.of(
                new District("Приморський", 900, List.of(port))));
        Country country = new Country(capital, List.of(central, coastal));

        System.out.println("Столиця: " + country.capital().name());
        System.out.println("Кількість областей: " + country.regionCount());
        System.out.println("Площа: " + country.area() + " км²");
        System.out.println("Обласні центри: " + String.join(", ", country.regionalCenters()));
    }
}

record City(String name) {
    City() {
        this("Без назви");
    }
}

record District(String name, long area, List<City> cities) {
    District(String name, long area, City city) {
        this(name, area, List.of(city));
    }
}

record Region(City center, List<District> districts) {
    Region(City center, District district) {
        this(center, List.of(district));
    }

    long area() {
        return districts.stream().mapToLong(District::area).sum();
    }
}

record Country(City capital, List<Region> regions) {
    Country(City capital, Region region) {
        this(capital, List.of(region));
    }

    int regionCount() {
        return regions.size();
    }

    long area() {
        return regions.stream().mapToLong(Region::area).sum();
    }

    List<String> regionalCenters() {
        return regions.stream().map(region -> region.center().name()).toList();
    }
}
