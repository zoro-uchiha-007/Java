import java.util.Arrays;

final class Booking {
    private final String guestName;
    private final int roomNumber;
    private final String[] services;

    Booking(String guestName, int roomNumber, String[] services) {
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.services = services.clone();
    }

    Booking(Booking other) {
        this(other.guestName, other.roomNumber, other.services);
    }

    String getGuestName() {
        return guestName;
    }

    int getRoomNumber() {
        return roomNumber;
    }

    String[] getServices() {
        return services.clone();
    }

    public String toString() {
        return guestName + " room " + roomNumber + " " + Arrays.toString(services);
    }
}

public class Q8 {
    public static void main(String[] args) {
        String[] original = {"spa", "breakfast"};
        Booking b = new Booking("Arun", 101, original);
        System.out.println("Initial: " + b);

        original[0] = "HACKED";
        System.out.println("After changing original array: " + b);

        String[] fromGetter = b.getServices();
        fromGetter[1] = "HACKED";
        System.out.println("After changing getter array: " + b);

        Booking copy = new Booking(b);
        System.out.println("Copy: " + copy);
        System.out.println("Same internal array? " + (b.getServices() == copy.getServices()));
    }
}
