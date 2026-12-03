import java.io.*;

class Storozhuk3_7 {
    public static void main(String[] args) throws Exception {
        int lines = 0;
        long symbols = 0;
        long words = 0;
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String line;
        while ((line = reader.readLine()) != null) {
            lines++;
            symbols += line.codePointCount(0, line.length());
            if (!line.isBlank()) {
                words += line.strip().split("(?U)\\s+").length;
            }
        }
        System.out.printf("Символів: %d%nСлів: %d%nРядків: %d%n", symbols, words, lines);
    }

}
