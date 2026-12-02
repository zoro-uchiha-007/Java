class Printer {
    void print(int x) {
        System.out.println("print(int): " + x);
    }

    void print(long x) {
        System.out.println("print(long): " + x);
    }

    void print(double x) {
        System.out.println("print(double): " + x);
    }

    void print(char x) {
        System.out.println("print(char): " + x);
    }

    void print(String x) {
        System.out.println("print(String): " + x);
    }

    void print(int[] x) {
        System.out.println("print(int[]): " + x);
    }

    void print(Object x) {
        System.out.println("print(Object): " + x);
    }

    void print(String... x) {
        System.out.println("print(String...): length " + x.length);
    }
}

public class Q12 {
    public static void main(String[] args) {
        Printer p = new Printer();

        short s = 5;
        byte b = 6;
        float f = 1.5f;
        p.print(s);
        p.print(b);
        p.print(f);

        Integer boxedInt = 10;
        Character boxedChar = 'z';
        p.print(boxedInt);
        p.print(boxedChar);

        p.print((String) null);
        p.print((Object) null);
        p.print((int[]) null);

        p.print("a", "b");
        p.print(new String[]{"a", "b"});
        p.print("a");
        p.print('c');
        p.print(10L);
    }
}
