class Calculator {
    int add(int a, int b) {
        System.out.println("add(int, int)");
        return a + b;
    }

    double add(double a, double b) {
        System.out.println("add(double, double)");
        return a + b;
    }

    double add(int a, double b) {
        System.out.println("add(int, double)");
        return a + b;
    }

    int add(int a, int b, int c) {
        System.out.println("add(int, int, int)");
        return a + b + c;
    }

    int add(int... nums) {
        System.out.println("add(int...)");
        int sum = 0;
        for (int n : nums) {
            sum += n;
        }
        return sum;
    }

    double area(double radius) {
        System.out.println("area(circle)");
        return Math.PI * radius * radius;
    }

    double area(double length, double width) {
        System.out.println("area(rectangle)");
        return length * width;
    }

    double area(double base, double height, boolean triangle) {
        System.out.println("area(triangle)");
        return 0.5 * base * height;
    }
}

public class Q11 {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println(c.add(2, 3));
        System.out.println(c.add(2.5, 3.5));
        System.out.println(c.add(2, 3.5));
        System.out.println(c.add(1, 2, 3));
        System.out.println(c.add(1, 2, 3, 4, 5));
        System.out.println(c.add(5, 10L));
        System.out.println(c.add('a', 1));
        System.out.println(c.add());
        System.out.println(c.area(2));
        System.out.println(c.area(4, 5));
        System.out.println(c.area(6, 3, true));
    }
}
