import java.util.Scanner;
import java.util.regex.Pattern;

class Storozhuk5_8 {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        System.out.println(add(input.nextLine(), input.nextLine()));
    }

    static int add(String a, String b) {
        return Math.addExact(parse(a), parse(b));
    }

    static int parse(String text) {
        var matcher = Pattern.compile("[0-9]+").matcher(text);
        int sum = 0;
        while (matcher.find()) {
            sum = Math.addExact(sum, Integer.parseInt(matcher.group()));
        }
        return sum;
    }
}
