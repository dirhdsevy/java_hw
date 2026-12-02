import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;

class Storozhuk7_3 {
    public static void main(String[] args) throws IOException {
        List<String> lines = Files.readAllLines(Path.of("input01.txt"));
        lines.sort(Comparator.comparingInt(String::length));
        for (String line : lines) {
            System.out.println(line);
        }
    }
}
