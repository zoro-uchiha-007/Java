import java.util.ArrayList;
import java.util.List;

class Account {
    String name;
    double balance;
    List<String> log = new ArrayList<>();

    Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    boolean transfer(double amount, Account to, String remark, boolean notifyBySms) {
        if (amount <= 0 || amount > balance) {
            log.add("FAILED: " + amount + " from " + name + " to " + to.name);
            return false;
        }
        balance -= amount;
        to.balance += amount;
        String msg = "Transferred " + amount + " from " + name + " to " + to.name + " [" + remark + "]"
                + (notifyBySms ? " SMS sent" : "");
        log.add(msg);
        to.log.add(msg);
        return true;
    }

    boolean transfer(double amount, Account to) {
        return transfer(amount, to, "-", false);
    }

    boolean transfer(double amount, Account to, String remark) {
        return transfer(amount, to, remark, false);
    }

    boolean transfer(double amount, Account to, boolean notifyBySms) {
        return transfer(amount, to, "-", notifyBySms);
    }

    boolean transfer(Account to, double amount) {
        return transfer(amount, to);
    }
}

public class Q13 {
    public static void main(String[] args) {
        Account a = new Account("Asha", 1000);
        Account b = new Account("Ravi", 500);

        a.transfer(100, b);
        a.transfer(50, b, "rent");
        a.transfer(25, b, true);
        a.transfer(b, 10);
        a.transfer(5000, b);

        System.out.println("Asha balance: " + a.balance);
        System.out.println("Ravi balance: " + b.balance);
        System.out.println("Asha log:");
        for (String s : a.log) {
            System.out.println("  " + s);
        }
        System.out.println("Ravi log:");
        for (String s : b.log) {
            System.out.println("  " + s);
        }
    }
}
