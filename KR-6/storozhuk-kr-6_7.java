import java.io.*;
import java.nio.file.*;

class Storozhuk6_7 {
    public static void main(String[] args) throws Exception {
        double sum = 0;
        Path file = Path.of("input01.bin");
        long bytes = Files.size(file);
        if (bytes % Double.BYTES != 0) {
            throw new IOException("Неповний запис double.");
        }
        try (var input = new DataInputStream(new BufferedInputStream(Files.newInputStream(file)))) {
            for (long left = bytes; left > 0; left -= Double.BYTES) {
                sum += input.readDouble();
            }
        }
        System.out.println("Сума: " + sum);
    }

}
