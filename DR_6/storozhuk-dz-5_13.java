import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Storozhuk5_13 {
    public static void main(String[] args) throws IOException {
        String surname = args.length > 0 ? args[0] : "Шевченко";
        Student[] students = new Student[0];

        for (String line : Files.readAllLines(Path.of("input.txt"))) {
            if (!line.isBlank()) {
                students = addStudent(students, Student.fromLine(line));
            }
        }

        Path file = Path.of("students.txt");
        saveStudents(students, file);
        findBySurname(file, surname, Path.of("output.txt"));
        System.out.println("Найгірший середній бал: " + lowestAverageSurname(students));
    }

    static Student[] addStudent(Student[] students, Student student) {
        Student[] result = Arrays.copyOf(students, students.length + 1);
        result[students.length] = student;
        return result;
    }

    static void saveStudents(Student[] students, Path file) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Student student : students) {
            lines.add(student.toLine());
        }
        Files.write(file, lines);
    }

    static void findBySurname(Path file, String surname, Path result) throws IOException {
        List<String> matches = new ArrayList<>();
        for (String line : Files.readAllLines(file)) {
            Student student = Student.fromLine(line);
            if (student.surname().equalsIgnoreCase(surname)) {
                matches.add(line);
            }
        }
        Files.write(result, matches);
    }

    static String lowestAverageSurname(Student[] students) {
        Student lowest = null;
        for (Student student : students) {
            if (student.subjectCount() > 0 &&
                    (lowest == null || student.average() < lowest.average())) {
                lowest = student;
            }
        }
        return lowest == null ? "немає оцінок" : lowest.surname();
    }
}

class Student {
    private final String fullName;
    private final int year;
    private final String recordBook;
    private final int subjectCount;
    private final int[] grades;

    Student(String fullName, int year, String recordBook, int[] grades) {
        this.fullName = fullName;
        this.year = year;
        this.recordBook = recordBook;
        this.subjectCount = grades.length;
        this.grades = grades.clone();
    }

    static Student fromLine(String line) {
        String[] fields = line.split(";", -1);
        int[] grades = new int[Integer.parseInt(fields[3])];
        String[] values = fields[4].split(" ");
        for (int i = 0; i < grades.length; i++) {
            grades[i] = Integer.parseInt(values[i]);
        }
        return new Student(fields[0], Integer.parseInt(fields[1]), fields[2], grades);
    }

    String toLine() {
        StringBuilder line = new StringBuilder(fullName);
        line.append(';').append(year).append(';').append(recordBook)
                .append(';').append(subjectCount).append(';');

        for (int i = 0; i < grades.length; i++) {
            if (i > 0) {
                line.append(' ');
            }
            line.append(grades[i]);
        }
        return line.toString();
    }

    String surname() {
        return fullName.split("\\s+", 2)[0];
    }

    int subjectCount() {
        return subjectCount;
    }

    double average() {
        double sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return sum / subjectCount;
    }
}
