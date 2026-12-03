import java.util.StringJoiner;

class Storozhuk3_6 {
    public static void main(String[] args) throws Exception {
        String[] words = {"Київ", "Львів", "Харків"};
        for (int j = 0; j < words.length; j++) {
            System.out.print((j == 0 ? "" : ", ") + words[j]);
        }
        System.out.println();
        for (int j = 0; j < words.length; j++) {
            System.out.printf("[%d] %s%n", j, words[j]);
        }
    }

}
