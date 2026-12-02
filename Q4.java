public class Q4 {
    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    static int countSetBits(int n) {
        int count = 0;
        while (n != 0) {
            count += n & 1;
            n >>>= 1;
        }
        return count;
    }

    static boolean isOdd(int n) {
        return (n & 1) == 1;
    }

    static int multiplyBy8(int n) {
        return n << 3;
    }

    static int divideBy4(int n) {
        return n >> 2;
    }

    public static void main(String[] args) {
        int a = 12, b = 25;
        System.out.println("Before swap: a=" + a + " b=" + b);
        a ^= b;
        b ^= a;
        a ^= b;
        System.out.println("After swap: a=" + a + " b=" + b);

        int[] tests = {1, 6, 16, 37, 64, 100};
        for (int n : tests) {
            System.out.println(n + " -> powerOfTwo=" + isPowerOfTwo(n)
                    + " setBits=" + countSetBits(n)
                    + " odd=" + isOdd(n)
                    + " x8=" + multiplyBy8(n)
                    + " /4=" + divideBy4(n));
        }

        int neg = -16;
        System.out.println(neg + " >> 2 = " + (neg >> 2));
        System.out.println(neg + " >>> 2 = " + (neg >>> 2));
    }
}
