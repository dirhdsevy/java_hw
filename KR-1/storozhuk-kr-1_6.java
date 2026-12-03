class Storozhuk1_6 {
    public static void main(String[] args) throws Exception {
        Storozhuk1_6 defaults = new Storozhuk1_6();
        System.out.println("int = " + defaults.number);
        System.out.println("char = U+" + String.format("%04X", (int) defaults.letter));
        System.out.println("String = " + defaults.text);
        System.out.println("hello, world");
    }
    int number;
    char letter;
    String text;
}
