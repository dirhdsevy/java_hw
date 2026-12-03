import java.nio.file.*;
import java.util.*;

class Storozhuk7_7 {
    public static void main(String[] args) throws Exception {
        ArrayList<String> lines = new ArrayList<>(Files.readAllLines(Path.of("input01.txt")));
        Collections.sort(lines);
        lines.forEach(System.out::println);
    }

}
