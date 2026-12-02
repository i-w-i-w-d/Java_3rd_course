class Ulyanov3_15 {
    public static void main(String[] args) {
        if (args.length != 1 || !args[0].matches("[0-9]{11}")) {
            System.out.println("Передайте 11 цифр UPC одним аргументом.");
            return;
        }

        String code = args[0];
        int sum = 0;
        for (int i = 0; i < code.length(); i++) {
            int digit = code.charAt(i) - '0';
            sum += digit * (i % 2 == 0 ? 3 : 1);
        }

        int checkDigit = (10 - sum % 10) % 10;
        System.out.println(code + checkDigit);
    }
}
