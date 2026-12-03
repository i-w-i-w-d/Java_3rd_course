import java.util.*;

class Ulyanov4_9 {
    public static void main(String[] args) throws Exception {
        Text text = new Text("Новий день");
        for (Sentence item : List.of(new Sentence(new Word("Зійшло"), new Word("сонце")),
                new Sentence(new Word("Місто"), new Word("прокинулось")))) {
            text.add(item);
        }
        text.printTitle();
        text.print();
    }

    record Word(String value) {}

    record Sentence(Word... words) {
        String content() {
            StringJoiner line = new StringJoiner(" ");
            for (Word word : words) {
                line.add(word.value());
            }
            return line + ".";
        }
    }

    static class Text {
        private final String title;
        private final List<Sentence> sentences = new ArrayList<>();

        Text(String title) {
            this.title = title;
        }

        void add(Sentence sentence) {
            sentences.add(sentence);
        }

        void printTitle() {
            System.out.println(title);
        }

        void print() {
            for (Sentence sentence : sentences) {
                System.out.println(sentence.content());
            }
        }
    }
}
