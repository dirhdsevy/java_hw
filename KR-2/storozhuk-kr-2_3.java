import java.util.Scanner;

class Storozhuk2_3 {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int k = in.nextInt();
        if (n < 1 || k < 0 || k > n) {
            return;
        }
        System.out.println("Перестановки:");
        permutations(new int[n], new boolean[n + 1], 0);
        System.out.println("Комбінації:");
        combinations(new int[k], 0, 1, n);
    }
    static void permutations(int[] values, boolean[] used, int depth) {
        if (depth == values.length) {
            print(values);
            return;
        }
        for (int n = 1; n < used.length; n++) {
            if (!used[n]) {
                values[depth] = n;
                used[n] = true;
                permutations(values, used, depth + 1);
                used[n] = false;
            }
        }
    }

    static void combinations(int[] values, int depth, int start, int n) {
        if (depth == values.length) {
            print(values);
            return;
        }
        for (int value = start; value <= n - values.length + depth + 1; value++) {
            values[depth] = value;
            combinations(values, depth + 1, value + 1, n);
        }
    }

    static void print(int[] values) {
        StringBuilder line = new StringBuilder();
        for (int value : values) {
            if (line.length() > 0) {
                line.append(' ');
            }
            line.append(value);
        }
        System.out.println(line);
    }
}
