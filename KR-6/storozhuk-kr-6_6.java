import java.nio.file.*;
import java.io.*;

class Storozhuk6_6 {
    public static void main(String[] args) throws Exception {
        convert(Path.of("input01.txt"), Path.of("output-6_6.txt"));
    }

    static void convert(Path source, Path target) throws IOException {
        try (var in = Files.newBufferedReader(source); var out = Files.newBufferedWriter(target)) {
            int c;
            while ((c = in.read()) != -1) {
                out.write(c == '0' ? '1' : c == '1' ? '0' : c);
            }
        }
    }
}
