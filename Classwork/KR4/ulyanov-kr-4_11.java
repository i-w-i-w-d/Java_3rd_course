class Ulyanov4_11 {
    public static void main(String[] args) throws Exception {
        Edition[] editions = {new Handbook("Кишеньковий довідник", 120),
                new Encyclopedia("Світ науки", 400)};
        for (Edition item : editions) {
            System.out.println(item.describe());
        }
    }

    interface Edition {
        String describe();
    }

    abstract static class Book implements Edition {
        private final String title;
        private final int pages;

        Book(String title, int pages) {
            this.title = title;
            this.pages = pages;
        }

        abstract String kind();

        public String describe() {
            return kind() + ": " + title + ", " + pages + " стор.";
        }
    }

    static class Handbook extends Book {
        Handbook(String title, int pages) {
            super(title, pages);
        }

        String kind() {
            return "Довідник";
        }
    }

    static class Encyclopedia extends Book {
        Encyclopedia(String title, int pages) {
            super(title, pages);
        }

        String kind() {
            return "Енциклопедія";
        }
    }
}
