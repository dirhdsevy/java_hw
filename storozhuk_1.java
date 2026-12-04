import java.util.Locale;
import java.util.Scanner;
import java.util.function.DoubleBinaryOperator;

public class ArrayOperations {
    private final double[] a;
    private final double[] b;
    private final DoubleBinaryOperator accumulator;
    private final DoubleBinaryOperator pairOperation;

    public ArrayOperations(double[] a, double[] b,
                           DoubleBinaryOperator accumulator,
                           DoubleBinaryOperator pairOperation) {
        if (a.length != b.length || a.length == 0) {
            throw new IllegalArgumentException(
                "Arrays must be non-empty and have equal lengths.");
        }
        this.a = a;
        this.b = b;
        this.accumulator = accumulator;
        this.pairOperation = pairOperation;
    }

    public double calculate() {
        double result = pairOperation.applyAsDouble(a[0], b[0]);

        for (int i = 1; i < a.length; i++) {
            double pair = pairOperation.applyAsDouble(a[i], b[i]);
            result = accumulator.applyAsDouble(result, pair);
        }

        return result;
    }

    private static DoubleBinaryOperator operator(String sign) {
        switch (sign) {
            case "+": return (x, y) -> x + y;
            case "-": return (x, y) -> x - y;
            case "*": return (x, y) -> x * y;
            case "/": return (x, y) -> x / y;
            case "%": return (x, y) -> x % y;
            default: throw new IllegalArgumentException("Unknown operator: " + sign);
        }
    }

    private static double[] readArray(Scanner scanner) {
        int size = scanner.nextInt();
        if (size <= 0) {
            throw new IllegalArgumentException("Array size must be positive.");
        }

        double[] array = new double[size];
        for (int i = 0; i < size; i++) {
            array[i] = scanner.nextDouble();
        }
        return array;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in).useLocale(Locale.US)) {
            double[] a = readArray(scanner);
            double[] b = readArray(scanner);
            DoubleBinaryOperator accumulator = operator(scanner.next());
            DoubleBinaryOperator pairOperation = operator(scanner.next());

            ArrayOperations operations =
                new ArrayOperations(a, b, accumulator, pairOperation);
            System.out.println(operations.calculate());
        }
    }
}
