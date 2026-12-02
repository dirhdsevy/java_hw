import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

class Storozhuk8_3 {
    public static void main(String[] args) throws InterruptedException {
        if (args.length != 0 && args.length != 7) {
            System.out.println("Параметри: N кількість_авто t1 t2 t3 t4 m");
            return;
        }

        int[] settings = {2, 8, 1, 3, 4, 8, 10};
        for (int i = 0; i < args.length; i++) {
            settings[i] = Integer.parseInt(args[i]);
        }

        int spaces = settings[0];
        int cars = settings[1];
        int t1 = settings[2];
        int t2 = settings[3];
        int t3 = settings[4];
        int t4 = settings[5];
        int rate = settings[6];
        if (spaces < 1 || cars < 0 || t1 < 0 || t1 > t2 ||
                t3 < 0 || t3 > t4 || rate < 0) {
            System.out.println("Некоректні параметри.");
            return;
        }

        Parking parking = new Parking(spaces);
        List<Thread> threads = new ArrayList<>();
        for (int i = 1; i <= cars; i++) {
            pause(randomTime(t1, t2));
            int car = i;
            int duration = randomTime(t3, t4);
            Thread thread = new Thread(() -> park(parking, car, duration, rate));
            threads.add(thread);
            thread.start();
        }

        for (Thread thread : threads) {
            thread.join();
        }
        System.out.println("Заробіток: " + parking.revenue());
    }

    static int randomTime(int min, int max) {
        return (int) ThreadLocalRandom.current().nextLong(min, (long) max + 1);
    }

    static void pause(int time) throws InterruptedException {
        Thread.sleep(time * 100L);
    }

    static void park(Parking parking, int car, int duration, int rate) {
        int space = parking.arrive(car);
        if (space == -1) {
            return;
        }

        long payment = 0;
        try {
            pause(duration);
            payment = (long) duration * rate;
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        } finally {
            parking.leave(car, space, payment);
        }
    }
}

class Parking {
    private final List<Integer> freeSpaces = new ArrayList<>();
    private long revenue;

    Parking(int spaces) {
        for (int i = 1; i <= spaces; i++) {
            freeSpaces.add(i);
        }
    }

    synchronized int arrive(int car) {
        if (freeSpaces.isEmpty()) {
            System.out.println("Авто " + car + ": вільних місць немає.");
            return -1;
        }

        int index = ThreadLocalRandom.current().nextInt(freeSpaces.size());
        int space = freeSpaces.remove(index);
        System.out.println("Авто " + car + " зайняло місце " + space);
        return space;
    }

    synchronized void leave(int car, int space, long payment) {
        freeSpaces.add(space);
        revenue += payment;
        System.out.println("Авто " + car + " звільнило місце " + space + ", оплата: " + payment);
    }

    synchronized long revenue() {
        return revenue;
    }
}
