class Vehicle {
    protected void startEngine() {
        System.out.println("Vehicle is starting");
    }

    public double calculateMileage() {
        return 0;
    }

    public void displayVehicleDetails() {
        System.out.println("General vehicle");
    }

    public final void serviceVehicle() {
        System.out.println("Vehicle servicing");
    }
}

class PetrolCar extends Vehicle {
    @Override
    public void startEngine() {
        System.out.println("Petrol engine ignition started");
    }

    @Override
    public double calculateMileage() {
        return 18.5; // km per litre
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Petrol Car");
    }
}

class ElectricCar extends Vehicle {
    @Override
    protected void startEngine() {
        System.out.println("Electric motor activated");
    }

    @Override
    public double calculateMileage() {
        return 6.2; // km per kWh
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Electric Car");
    }
}

class HybridCar extends Vehicle {
    @Override
    public void startEngine() {
        System.out.println("Hybrid petrol and electric system started");
    }

    @Override
    public double calculateMileage() {
        return 25.0; // illustrative mileage
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Hybrid Car");
    }
}

public class Q5_VehicleOverriding {
    public static void main(String[] args) {
        Vehicle vehicle;

        vehicle = new PetrolCar();
        vehicle.startEngine();
        vehicle.displayVehicleDetails();
        System.out.println("Mileage: " + vehicle.calculateMileage());

        vehicle = new ElectricCar();
        vehicle.startEngine();
        vehicle.displayVehicleDetails();
        System.out.println("Mileage: " + vehicle.calculateMileage());

        vehicle = new HybridCar();
        vehicle.startEngine();
        vehicle.displayVehicleDetails();
        System.out.println("Mileage: " + vehicle.calculateMileage());

        vehicle.serviceVehicle();
    }
}

/*
Rules for the proposed changes:
1. protected startEngine() -> private startEngine(): invalid; access is reduced.
2. protected calculateMileage() -> public calculateMileage(): valid; access is widened.
3. public displayVehicleDetails() -> protected displayVehicleDetails(): invalid;
   access is reduced.
4. public final serviceVehicle() -> child public serviceVehicle(): invalid;
   a final method cannot be overridden.
*/
