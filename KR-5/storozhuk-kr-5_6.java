import java.util.Scanner;

class Storozhuk5_6 {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in);
        String text = in.nextLine();
        String basic = text.replaceAll("[0-9]", "").replace("+", "++").replace("-", "--");
        System.out.println(basic);
        System.out.println(text.replaceAll("\\+(?=[0-9])", ""));
        System.out.println(text.replace("св", "с"));
        System.out.println(text.replace("ph", "f"));
        System.out.println(text.replaceAll(" +", " "));
    }

}
