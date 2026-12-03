package storozhuk.console;

import storozhuk.flowers.StorozhukBouquet410;
import java.util.Scanner;

class Storozhuk4_10 {
    public static void main(String[] args) {
        StorozhukBouquet410 bouquet = new StorozhukBouquet410(20);
        System.out.println("Букет із пакуванням: " + bouquet.price() + " грн");
        System.out.println("За свіжістю:");
        bouquet.showByFreshness();
        System.out.println("Введіть межі довжини стебла або завершіть введення.");
        Scanner input = new Scanner(System.in);
        if (input.hasNextInt()) {
            int from = input.nextInt();
            int to = input.nextInt();
            System.out.println("У заданому діапазоні:");
            bouquet.showByLength(from, to);
        }
    }
}
