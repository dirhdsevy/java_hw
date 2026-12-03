import java.util.*;

class Storozhuk2_5 {
    public static void main(String[] args) throws Exception {
        int limit = args.length == 0 ? 87539319 : Integer.parseInt(args[0]);
        Map<Long, List<String>> pairs = new TreeMap<>();
        for (long a = 1; cube(a) + cube(a) <= limit; a++) {
            for (long b = a; cube(a) + cube(b) <= limit; b++) {
                long sum = cube(a) + cube(b);
                pairs.computeIfAbsent(sum, key -> new ArrayList<>()).add(a + "^3 + " + b + "^3");
            }
        }
        for (var entry : pairs.entrySet()) {
            if (entry.getValue().size() > 1) {
                System.out.println(entry.getKey() + " = " + String.join(" = ", entry.getValue()));
            }
        }
    }

    static long cube(long n) {
        return n * n * n;
    }
}
