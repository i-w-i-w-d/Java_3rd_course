import java.util.StringJoiner;

class Ulyanov3_6 {
    public static void main(String[] args) throws Exception {
        String[] words = {"Java", "Масив", "Рядок"};
        StringBuilder joined = new StringBuilder();
        for (int j = 0; j < words.length; j++) {
            joined.append(words[j]);
            if (j + 1 < words.length) {
                joined.append(", ");
            }
        }
        System.out.println(joined);
        for (int j = 0; j < words.length; j++) {
            System.out.printf("[%d] %s%n", j, words[j]);
        }
    }

}
