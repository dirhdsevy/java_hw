import java.io.*;
import java.util.Arrays;

class Storozhuk6_8 {
    public static void main(String[] args) throws Exception {
        Institute institute = new Institute("Інститут науки",
                new Faculty[]{new Faculty("Математика"), new Faculty("Хімія")});
        String file = "output-6_8.bin";
        try (var output = new ObjectOutputStream(new FileOutputStream(file))) {
            output.writeObject(institute);
        }
        Institute restored;
        try (var input = new ObjectInputStream(new FileInputStream(file))) {
            restored = (Institute) input.readObject();
        }
        System.out.println(restored.name());
        for (Faculty faculty : restored.faculties()) {
            System.out.println(faculty.name());
        }
    }

    record Faculty(String name) implements Serializable {}

    record Institute(String name, Faculty[] faculties) implements Serializable {}
}
