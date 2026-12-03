import java.util.*;

class Storozhuk4_9 {
    public static void main(String[] args) throws Exception {
        Text text = new Text("Подорож");
        text.add(new Sentence(new Word("Поїздка"), new Word("почалась")));
        text.add(new Sentence(new Word("Вже"), new Word("світає")));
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
