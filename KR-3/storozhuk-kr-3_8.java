import java.util.*;

class Storozhuk3_8 {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in);
        int[] numbers = new int[in.nextInt()];
        for (int j = 0; j < numbers.length; j++) {
            numbers[j] = in.nextInt();
        }
        List<Integer> starts = new ArrayList<>();
        int longest = 0;
        int start = 0;
        int direction = 0;
        for (int end = 0; end < numbers.length; end++) {
            if (end > 0) {
                int next = Integer.compare(numbers[end], numbers[end - 1]);
                if (next == 0) {
                    start = end;
                } else if (next != direction) {
                    start = end - 1;
                }
                direction = next;
            }
            int length = end - start + 1;
            if (length > longest) {
                longest = length;
                starts.clear();
            }
            if (length == longest) {
                starts.add(start);
            }
        }
        for (int position : starts) {
            StringJoiner line = new StringJoiner(" ");
            for (int j = position; j < position + longest; j++) {
                line.add(Integer.toString(numbers[j]));
            }
            System.out.println(line);
        }
    }

}
