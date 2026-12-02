import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

class Storozhuk7_15 {
    public static void main(String[] args) throws IOException {
        List<Point> points = new ArrayList<>();
        try (Scanner input = new Scanner(Path.of("input02.txt"))) {
            int n = input.nextInt();
            for (int i = 0; i < n; i++) {
                points.add(new Point(input.nextBigDecimal().stripTrailingZeros(),
                        input.nextBigDecimal().stripTrailingZeros()));
            }
        }

        Map<Line, Set<Point>> lines = new HashMap<>();
        for (int i = 0; i < points.size(); i++) {
            Point first = points.get(i);
            for (int j = i + 1; j < points.size(); j++) {
                Point second = points.get(j);
                if (!first.equals(second)) {
                    Line line = through(first, second);
                    Set<Point> onLine = lines.computeIfAbsent(line, key -> new HashSet<>());
                    onLine.add(first);
                    onLine.add(second);
                }
            }
        }

        List<String> output = new ArrayList<>();
        for (Map.Entry<Line, Set<Point>> entry : lines.entrySet()) {
            Line line = entry.getKey();
            output.add(line.a() + "x + (" + line.b() + ")y + (" + line.c() +
                    ") = 0; точок: " + entry.getValue().size());
        }
        output.sort(null);
        Files.write(Path.of("output.txt"), output);
    }

    static Line through(Point first, Point second) {
        BigDecimal a = second.y().subtract(first.y());
        BigDecimal b = first.x().subtract(second.x());
        BigDecimal c = a.multiply(first.x()).add(b.multiply(first.y())).negate();
        int scale = Math.max(a.scale(), Math.max(b.scale(), c.scale()));

        BigInteger integerA = a.setScale(scale).unscaledValue();
        BigInteger integerB = b.setScale(scale).unscaledValue();
        BigInteger integerC = c.setScale(scale).unscaledValue();
        BigInteger divisor = integerA.gcd(integerB).gcd(integerC);
        if (integerA.signum() < 0 || (integerA.signum() == 0 && integerB.signum() < 0)) {
            divisor = divisor.negate();
        }
        return new Line(integerA.divide(divisor), integerB.divide(divisor), integerC.divide(divisor));
    }
}

record Point(BigDecimal x, BigDecimal y) {}

record Line(BigInteger a, BigInteger b, BigInteger c) {}
