class Ulyanov1_6 {
    public static void main(String[] args) throws Exception {
        Ulyanov1_6 example = new Ulyanov1_6();
        Object[] values = {example.number, (int) example.letter, example.text};
        String[] types = {"int", "char", "String"};
        for (int j = 0; j < values.length; j++) {
            System.out.println(types[j] + " = " + values[j]);
        }
        System.out.println("hello, world");
    }
    int number;
    char letter;
    String text;
}