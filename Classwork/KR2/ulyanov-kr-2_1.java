class Ulyanov2_1 {
    public static void main(String[] args) throws Exception {
        int a = 0b1011, b = 0x80000009;
        System.out.printf("a=%s b=%s%n", bits(a), bits(b));
        System.out.printf("AND=%s OR=%s XOR=%s%n", bits(a & b), bits(a | b), bits(a ^ b));
        for (int n : new int[]{a, b}) {
            System.out.printf("NOT=%s LEFT=%s RIGHT=%s UNSIGNED=%s%n",
                    bits(~n), bits(n << 2), bits(n >> 2), bits(n >>> 2));
        }
    }
    static String bits(int number) {
        return Integer.toBinaryString(number);
    }
}