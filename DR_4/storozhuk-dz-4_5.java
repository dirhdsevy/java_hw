import java.util.Scanner;

class Storozhuk4_5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Введіть x y vx vy a для кожної точки, потім час. a — прискорення вздовж руху.");
        MovingPoint first = readPoint(input);
        MovingPoint second = readPoint(input);
        double time = input.nextDouble();
        if (time < 0 || !first.validAcceleration() || !second.validAcceleration()) {
            System.out.println("Час і прискорення мають бути невід’ємними. Для нерухомої точки a = 0.");
            return;
        }

        System.out.println("Швидкість першої точки: " + first.speedAt(time));
        System.out.println("Прискорення першої точки: " + first.acceleration());
        System.out.println("Швидкість другої точки: " + second.speedAt(time));
        System.out.println("Прискорення другої точки: " + second.acceleration());
        System.out.println("Траєкторії перетинаються: " + first.intersects(second));
        System.out.println("Відстань: " + first.distanceTo(second, time));
    }

    private static MovingPoint readPoint(Scanner input) {
        return new MovingPoint(input.nextDouble(), input.nextDouble(),
                input.nextDouble(), input.nextDouble(), input.nextDouble());
    }
}

record MovingPoint(double x, double y, double vx, double vy, double acceleration) {
    MovingPoint(double x, double y) {
        this(x, y, 0, 0, 0);
    }

    double speed() {
        return Math.hypot(vx, vy);
    }

    double speedAt(double time) {
        return speed() + acceleration * time;
    }

    boolean validAcceleration() {
        return acceleration >= 0 && (acceleration == 0 || speed() > 0);
    }

    double distanceTo(MovingPoint other, double time) {
        double firstFactor = displacementFactor(time);
        double secondFactor = other.displacementFactor(time);
        double dx = x + vx * firstFactor - (other.x + other.vx * secondFactor);
        double dy = y + vy * firstFactor - (other.y + other.vy * secondFactor);
        return Math.hypot(dx, dy);
    }

    private double displacementFactor(double time) {
        return acceleration == 0 ? time : time * (1 + acceleration * time / (2 * speed()));
    }

    boolean intersects(MovingPoint other) {
        double dx = other.x - x;
        double dy = other.y - y;

        if (speed() == 0) {
            return other.contains(x, y);
        }
        if (other.speed() == 0) {
            return contains(other.x, other.y);
        }

        double determinant = cross(vx, vy, other.vx, other.vy);
        if (determinant != 0) {
            double firstTime = cross(dx, dy, other.vx, other.vy) / determinant;
            double secondTime = cross(dx, dy, vx, vy) / determinant;
            return firstTime >= 0 && secondTime >= 0;
        }

        return cross(dx, dy, vx, vy) == 0 &&
                (vx * other.vx + vy * other.vy > 0 || dx * vx + dy * vy >= 0);
    }

    private boolean contains(double pointX, double pointY) {
        double dx = pointX - x;
        double dy = pointY - y;
        if (speed() == 0) {
            return dx == 0 && dy == 0;
        }
        return cross(dx, dy, vx, vy) == 0 && dx * vx + dy * vy >= 0;
    }

    private static double cross(double ax, double ay, double bx, double by) {
        return ax * by - ay * bx;
    }
}
