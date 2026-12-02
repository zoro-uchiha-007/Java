class Vehicle {
    static {
        System.out.println("1. Vehicle static block");
    }

    {
        System.out.println("3. Vehicle instance block");
    }

    String brand;

    Vehicle(String brand) {
        System.out.println("4. Vehicle constructor start");
        this.brand = brand;
        describe();
        System.out.println("5. Vehicle constructor end");
    }

    void describe() {
        System.out.println("Vehicle brand=" + brand);
    }
}

class Car extends Vehicle {
    static {
        System.out.println("2. Car static block");
    }

    String label = "Car";
    int wheels;

    {
        System.out.println("6. Car instance block");
    }

    Car() {
        this(4);
        System.out.println("8. Car no-arg constructor end");
    }

    Car(int wheels) {
        super("Generic");
        System.out.println("7. Car(int) constructor");
        this.wheels = wheels;
    }

    void describe() {
        System.out.println("Car.describe: brand=" + brand + " label=" + label + " wheels=" + wheels);
    }
}

class VehicleFixed {
    String brand;

    VehicleFixed(String brand) {
        this.brand = brand;
    }

    void describe() {
        System.out.println("VehicleFixed brand=" + brand);
    }
}

class CarFixed extends VehicleFixed {
    String label = "Car";
    int wheels;

    CarFixed() {
        this(4);
    }

    CarFixed(int wheels) {
        super("Generic");
        this.wheels = wheels;
        describe();
    }

    void describe() {
        System.out.println("CarFixed.describe: brand=" + brand + " label=" + label + " wheels=" + wheels);
    }
}

public class Q9 {
    public static void main(String[] args) {
        System.out.println("--- first new Car() ---");
        new Car();
        System.out.println("--- second new Car() ---");
        new Car();
        System.out.println("--- fixed version ---");
        new CarFixed();
    }
}
