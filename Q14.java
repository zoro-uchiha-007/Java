class Shape {
    String render() {
        return "Shape";
    }
}

class Circle extends Shape {
    String render() {
        return "Circle";
    }
}

class Square extends Shape {
    String render() {
        return "Square";
    }
}

class Renderer {
    String draw(Shape s) {
        return "draw(Shape)";
    }

    String draw(Circle c) {
        return "draw(Circle)";
    }

    String draw(Square s) {
        return "draw(Square)";
    }
}

class FixedRenderer {
    String draw(Shape s) {
        return "draw -> " + s.render();
    }
}

public class Q14 {
    public static void main(String[] args) {
        Renderer broken = new Renderer();
        FixedRenderer fixed = new FixedRenderer();

        Shape[] shapes = {new Circle(), new Square(), new Shape()};
        String[] actual = {"Circle", "Square", "Shape"};

        System.out.println(String.format("%-10s | %-15s | %s", "Object", "Broken", "Fixed"));
        for (int i = 0; i < shapes.length; i++) {
            System.out.println(String.format("%-10s | %-15s | %s", actual[i], broken.draw(shapes[i]), fixed.draw(shapes[i])));
        }

        Circle c = new Circle();
        System.out.println("Declared as Circle: " + broken.draw(c));
        Shape s = c;
        System.out.println("Declared as Shape:  " + broken.draw(s));
    }
}
