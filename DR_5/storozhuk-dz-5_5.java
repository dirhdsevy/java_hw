import java.util.Scanner;

class Storozhuk5_5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String email = input.nextLine();
        String name = "[A-Za-z0-9._-]{1,32}";
        boolean valid = email.matches(name + "@" + name + "\\.(?:[a-z]{2}|com|net|org)");
        System.out.println(valid ? "Валідна адреса" : "Невалідна адреса");
    }
}
