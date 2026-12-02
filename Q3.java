class SafeMath {
    static long add(int a, int b) {
        long r = (long) a + b;
        if (r != (int) r) {
            throw new ArithmeticException("int overflow in add: " + a + " + " + b + " = " + r);
        }
        return r;
    }

    static long multiply(int a, int b) {
        long r = (long) a * b;
        if (r != (int) r) {
            throw new ArithmeticException("int overflow in multiply: " + a + " * " + b + " = " + r);
        }
        return r;
    }

    static byte toByte(int value) {
        if (value < -128 || value > 127) {
            throw new ArithmeticException("byte truncation: " + value + " does not fit in a byte");
        }
        return (byte) value;
    }
}

public class Q3 {
    public static void main(String[] args) {
        try {
            System.out.println(SafeMath.add(Integer.MAX_VALUE, 1));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
        try {
            System.out.println(SafeMath.multiply(100000, 100000));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
        try {
            System.out.println(SafeMath.toByte(200));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
        System.out.println(SafeMath.add(5, 6));
        System.out.println(SafeMath.multiply(1000, 1000));
        System.out.println(SafeMath.toByte(100));
    }
}
