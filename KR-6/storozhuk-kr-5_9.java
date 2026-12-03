import java.nio.file.*;
import java.util.*;

class Storozhuk5_9 {
    public static void main(String[] args) throws Exception {
        List<String> lines = Files.readAllLines(Path.of("input01.txt"));
        System.out.println("Слів: " + countWords(lines));
        Files.write(Path.of("output-5_9.txt"), cleaned(lines));
    }

    static List<String> words(String line) {
        return line.isBlank() ? List.of() : Arrays.asList(line.strip().split(" +"));
    }

    static long countWords(List<String> lines) {
        long count = 0;
        for (String line : lines) {
            count += words(line).size();
        }
        return count;
    }

    static List<String> cleaned(List<String> lines) {
        List<String> result = new ArrayList<>();
        for (String line : lines) {
            List<String> kept = new ArrayList<>();
            for (String word : words(line)) {
                if (word.codePointCount(0, word.length()) != 1 || !Character.isLetter(word.codePointAt(0))) {
                    kept.add(word);
                }
            }
            result.add(String.join(" ", kept));
        }
        return result;
    }
}
