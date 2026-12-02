class Storozhuk3_15 {
    public static void main(String[] args) {
        if (args.length != 1 || !args[0].matches("[0-9]{11}")) {
            System.out.println("Передайте 11 цифр UPC одним аргументом.");
            return;
        }

        String code = args[0];
        long number = Long.parseLong(code);
        int oddSum = 0;
        int evenSum = 0;
        while (number > 0) {
            oddSum += (int) (number % 10);
            number /= 10;
            evenSum += (int) (number % 10);
            number /= 10;
        }

        int sum = 3 * oddSum + evenSum;
        int roundedSum = (sum + 9) / 10 * 10;
        System.out.println(code + (roundedSum - sum));
    }
}
