public class Q15 {
    static class Vehicle {
        String plate, type, ownerName;

        Vehicle(String plate) {
            this(plate, "CAR");
        }

        Vehicle(String plate, String type) {
            this(plate, type, "Unknown");
        }

        Vehicle(String plate, String type, String ownerName) {
            this.plate = plate;
            this.type = type;
            this.ownerName = ownerName;
        }

        Vehicle(Vehicle other) {
            this(other.plate, other.type, other.ownerName);
        }
    }

    static class ParkingTicket {
        static final int VALET = 1, COVERED = 2, EV_CHARGING = 4;

        Vehicle vehicle;
        int extras;

        ParkingTicket(Vehicle vehicle, int extras) {
            this.vehicle = vehicle;
            this.extras = extras;
        }

        long rate() {
            return vehicle.type.equals("BIKE") ? 1000L : vehicle.type.equals("CAR") ? 2000L : 5000L;
        }

        long extrasCost() {
            long cost = 0;
            cost += (extras & VALET) != 0 ? 5000L : 0L;
            cost += (extras & COVERED) != 0 ? 2000L : 0L;
            cost += (extras & EV_CHARGING) != 0 ? 3000L : 0L;
            return cost;
        }

        long calculateFee(int hours) {
            return calculateFee((long) hours * 60);
        }

        long calculateFee(long minutes) {
            long hours = (minutes + 59) / 60;
            hours = hours < 1 ? 1 : hours;
            return hours * rate() + extrasCost();
        }

        long calculateFee(long entryMillis, long exitMillis) {
            return calculateFee((exitMillis - entryMillis) / 60000L);
        }

        long calculateFee(long minutes, String code) {
            long fee = calculateFee(minutes);
            long percent = code.equals("SAVE10") ? 10 : code.equals("HALF") ? 50 : 0;
            return fee - (fee * percent * 2 + 100) / 200;
        }

        static String format(long paise) {
            return String.format("Rs. %d.%02d", paise / 100, paise % 100);
        }
    }

    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("TN01A1111", "BIKE", "Asha");
        Vehicle v2 = new Vehicle("TN02B2222");
        Vehicle v3 = new Vehicle("TN03C3333", "TRUCK", "Ravi");
        Vehicle v4 = new Vehicle(v2);
        Vehicle v5 = new Vehicle("TN05E5555", "CAR", "Meena");

        long t0 = 1700000000000L;

        System.out.println(v1.plate + " BIKE 3h: " + ParkingTicket.format(new ParkingTicket(v1, 0).calculateFee(3)));
        System.out.println(v2.plate + " CAR 150min: " + ParkingTicket.format(new ParkingTicket(v2, ParkingTicket.COVERED).calculateFee(150L)));
        System.out.println(v3.plate + " TRUCK 5h valet+ev: " + ParkingTicket.format(new ParkingTicket(v3, ParkingTicket.VALET | ParkingTicket.EV_CHARGING).calculateFee(5)));
        System.out.println(v4.plate + " CAR copy 90min: " + ParkingTicket.format(new ParkingTicket(v4, 0).calculateFee(t0, t0 + 90L * 60000L)));
        System.out.println(v5.plate + " CAR 4h SAVE10: " + ParkingTicket.format(new ParkingTicket(v5, 7).calculateFee(240L, "SAVE10")));
        System.out.println(v5.plate + " CAR 4h HALF: " + ParkingTicket.format(new ParkingTicket(v5, 0).calculateFee(240L, "HALF")));
        System.out.println(v1.plate + " BIKE 10min: " + ParkingTicket.format(new ParkingTicket(v1, 0).calculateFee(10L)));
    }
}
