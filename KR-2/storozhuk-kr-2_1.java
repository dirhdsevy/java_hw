class Storozhuk2_1 {
    public static void main(String[] args) throws Exception {
        int a = 0x0000000A, b = 0x80000003;
        String[] labels = {"a", "b", "~a", "~b", "&", "|", "^", "a << 1", "b << 1",
                "a >> 1", "b >> 1", "a >>> 1", "b >>> 1"};
        int[] results = {a, b, ~a, ~b, a & b, a | b, a ^ b, a << 1, b << 1,
                a >> 1, b >> 1, a >>> 1, b >>> 1};
        for (int j = 0; j < results.length; j++) {
            System.out.println(labels[j] + " = " + Integer.toBinaryString(results[j]));
        }
    }

}
