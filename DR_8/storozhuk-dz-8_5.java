import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

class Storozhuk8_5 {
    public static void main(String[] args) throws InterruptedException {
        ConcurrentHashMap<Integer, Integer> squares = new ConcurrentHashMap<>();
        Thread first = new Thread(() -> cacheSquares(squares, 2, 4));
        Thread second = new Thread(() -> cacheSquares(squares, 3, 5));

        first.start();
        second.start();
        first.join();
        second.join();

        System.out.println("ConcurrentHashMap дає потокам спільний доступ до словника.");
        System.out.println("Для одночасної зміни HashMap потрібна зовнішня синхронізація.");
        System.out.println("ConcurrentHashMap не приймає null як ключ чи значення.");
        System.out.println("computeIfAbsent обчислює квадрат лише за відсутності ключа.");
        System.out.println("Кеш квадратів: " + new TreeMap<>(squares));
    }

    static void cacheSquares(ConcurrentHashMap<Integer, Integer> squares, int from, int to) {
        for (int number = from; number <= to; number++) {
            squares.computeIfAbsent(number, n -> n * n);
        }
    }
}
