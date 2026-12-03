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

class Storozhuk7_10 {
    public static void main(String[] args) throws IOException {
        List<StorozhukPoint> points = new ArrayList<>();
        try (Scanner input = new Scanner(Path.of("input03.txt"))) {
            int n = input.nextInt();
            for (int i = 0; i < n; i++) {
                points.add(new StorozhukPoint(input.nextBigDecimal().stripTrailingZeros(),
                        input.nextBigDecimal().stripTrailingZeros()));
            }
        }

        Map<StorozhukLine, Set<StorozhukPoint>> lines = new HashMap<>();
        for (int i = 0; i < points.size(); i++) {
            StorozhukPoint first = points.get(i);
            for (int j = i + 1; j < points.size(); j++) {
                StorozhukPoint second = points.get(j);
                if (!first.equals(second)) {
                    StorozhukLine line = through(first, second);
                    Set<StorozhukPoint> onLine = lines.computeIfAbsent(line, key -> new HashSet<>());
                    onLine.add(first);
                    onLine.add(second);
                }
            }
        }

        List<String> output = new ArrayList<>();
        for (Map.Entry<StorozhukLine, Set<StorozhukPoint>> entry : lines.entrySet()) {
            StorozhukLine line = entry.getKey();
            output.add(line.a() + "x + (" + line.b() + ")y + (" + line.c() +
                    ") = 0; точок: " + entry.getValue().size());
        }
        output.sort(null);
        Files.write(Path.of("output-7_10.txt"), output);
    }

    static StorozhukLine through(StorozhukPoint first, StorozhukPoint second) {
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
        return new StorozhukLine(integerA.divide(divisor), integerB.divide(divisor), integerC.divide(divisor));
    }
}

record StorozhukPoint(BigDecimal x, BigDecimal y) {}

record StorozhukLine(BigInteger a, BigInteger b, BigInteger c) {}
