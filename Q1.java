	
class Permissions {
    static final int ENTER = 1, LOCK = 2, GUEST = 4, FREEZE = 8;

    static int grant(int current, int flag) {
        return current | flag;
    }

    static int revoke(int current, int flag) {
        return current & ~flag;
    }

    static boolean has(int current, int flag) {
        return (current & flag) == flag;
    }

    static int toggle(int current, int flag) {
        return current ^ flag;
    }

    static String describe(int current) {
        String s = "";
        s += has(current, ENTER) ? "ENTER|" : "";
        s += has(current, LOCK) ? "LOCK|" : "";
        s += has(current, GUEST) ? "GUEST|" : "";
        s += has(current, FREEZE) ? "FREEZE|" : "";
        return s.isEmpty() ? "NONE" : s.substring(0, s.length() - 1);
    }
}

public class Q1 {
    public static void main(String[] args) {
        int p = 0;
        System.out.println("Start: " + Permissions.describe(p));
        p = Permissions.grant(p, Permissions.ENTER);
        p = Permissions.grant(p, Permissions.GUEST);
        System.out.println("Grant ENTER, GUEST: " + Permissions.describe(p));
        p = Permissions.toggle(p, Permissions.LOCK);
        System.out.println("Toggle LOCK: " + Permissions.describe(p));
        p = Permissions.revoke(p, Permissions.ENTER);
        System.out.println("Revoke ENTER: " + Permissions.describe(p));
        System.out.println("Has GUEST? " + Permissions.has(p, Permissions.GUEST));
    }
}
