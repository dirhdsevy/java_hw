import java.util.Objects;

class Storozhuk4_10 {
    public static void main(String[] args) {
        Ship ship = new AircraftCarrier("Авіаносець", 1200, 40);
        System.out.println(ship);
        ship.sail();
    }
}

interface Ship {
    void sail();
}

abstract class Warship implements Ship {
    private final String name;
    private final int crewSize;

    Warship(String name, int crewSize) {
        this.name = name;
        this.crewSize = crewSize;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Warship other = (Warship) object;
        return crewSize == other.crewSize && name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, crewSize);
    }

    @Override
    public String toString() {
        return name + ", екіпаж: " + crewSize;
    }
}

final class AircraftCarrier extends Warship {
    private final int aircraftCount;

    AircraftCarrier(String name, int crewSize) {
        this(name, crewSize, 0);
    }

    AircraftCarrier(String name, int crewSize, int aircraftCount) {
        super(name, crewSize);
        this.aircraftCount = aircraftCount;
    }

    @Override
    public void sail() {
        System.out.println("Корабель вийшов у море.");
    }

    @Override
    public boolean equals(Object object) {
        return super.equals(object) && aircraftCount == ((AircraftCarrier) object).aircraftCount;
    }

    @Override
    public int hashCode() {
        return 31 * super.hashCode() + aircraftCount;
    }

    @Override
    public String toString() {
        return super.toString() + ", літаків на борту: " + aircraftCount;
    }
}
