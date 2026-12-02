import java.util.Arrays;
import java.util.Scanner;

class Storozhuk3_8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Введіть n і елементи матриці:");
        int n = input.nextInt();
        int[][] rows = new int[n][n];
        int[][] columns = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                rows[i][j] = input.nextInt();
                columns[j][i] = rows[i][j];
            }
        }

        for (int i = 0; i < n; i++) {
            Arrays.sort(rows[i]);
            Arrays.sort(columns[i]);
        }

        System.out.println("Відсортовані рядки:");
        for (int[] row : rows) {
            System.out.println(Arrays.toString(row));
        }

        System.out.println("Відсортовані стовпці:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(columns[j][i] + (j + 1 < n ? " " : "\n"));
            }
        }
    }
}
