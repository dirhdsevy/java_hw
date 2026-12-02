import java.util.Scanner;

class Storozhuk1_19 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Введіть x0 y0, x y, a b c:");
        double x0 = input.nextDouble();
        double y0 = input.nextDouble();
        double x = input.nextDouble();
        double y = input.nextDouble();
        double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();

        System.out.println("До точки: " + Math.hypot(x - x0, y - y0));

        if (a == 0 && b == 0) {
            System.out.println("Коефіцієнти не задають пряму.");
        } else {
            double distance = Math.abs(a * x0 + b * y0 + c) / Math.hypot(a, b);
            System.out.println("До прямої: " + distance);
        }

        double determinant = 1 - a * b;
        if (determinant == 0) {
            System.out.println("Прямі не мають єдиної точки перетину.");
        } else {
            double intersectionX = c * (b - 1) / determinant;
            double intersectionY = c * (a - 1) / determinant;
            System.out.println("До точки перетину: " +
                    Math.hypot(intersectionX - x0, intersectionY - y0));
        }
    }
}
