import java.util.Scanner;

class Storozhuk2_12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double sum = 0;

        for (int i = 0; ; i++) {
            System.out.print("a[" + i + "]= ");
            double number = input.nextDouble();
            if (number == 0) {
                break;
            }
            sum += number;
        }

        System.out.println("Сума: " + sum);
    }
}
