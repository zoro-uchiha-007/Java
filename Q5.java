public class Q5 {
    static void show(String label, Object o) {
        System.out.println(label + " = " + o + " (" + o.getClass().getSimpleName() + ")");
    }

    public static void main(String[] args) {
        byte a = 10, b = 20;
        show("byte + byte", a + b);

        char c = 'A';
        show("char + int", c + 1);

        int x = 3;
        x *= 2.5;
        show("x = 3; x *= 2.5", x);

        show("7 / 2", 7 / 2);
        show("7 / 2.0", 7 / 2.0);

        int big = 16777217;
        float f = big;
        show("int 16777217 as float", f);
        show("float back to int", (int) f);
    }
}
