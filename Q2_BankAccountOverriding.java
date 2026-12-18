class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int number, double amount) {
        accountNumber = number;
        balance = amount;
    }

    public double withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            return balance;
        }

        System.out.println("Insufficient balance.");
        return balance;
    }
}

class SavingsAccount extends BankAccount {
    SavingsAccount(int number, double amount) {
        super(number, amount);
    }

    @Override
    public double withdraw(double amount) {
        if (amount > 0 && balance - amount >= 5000) {
            balance -= amount;
            return balance;
        }

        System.out.println("Withdrawal rejected: minimum balance of Rs.5000 must remain.");
        return balance;
    }
}

class CurrentAccount extends BankAccount {
    CurrentAccount(int number, double amount) {
        super(number, amount);
    }

    @Override
    public double withdraw(double amount) {
        if (amount > 0 && amount <= balance + 50000) {
            balance -= amount;
            return balance;
        }

        System.out.println("Withdrawal rejected: overdraft limit exceeded.");
        return balance;
    }
}

class SeniorCitizenAccount extends BankAccount {
    SeniorCitizenAccount(int number, double amount) {
        super(number, amount);
    }

    @Override
    public double withdraw(double amount) {
        if (amount > 0 && amount <= balance + 2000) {
            balance -= amount;
            return balance;
        }

        System.out.println("Withdrawal rejected: additional benefit limit exceeded.");
        return balance;
    }
}

public class Q2_BankAccountOverriding {
    public static void main(String[] args) {
        BankAccount account;

        account = new SavingsAccount(1001, 20000);
        System.out.println("Savings balance: " + account.withdraw(5000));

        account = new CurrentAccount(1002, 10000);
        System.out.println("Current balance: " + account.withdraw(30000));

        account = new SeniorCitizenAccount(1003, 10000);
        System.out.println("Senior citizen balance: " + account.withdraw(11000));
    }
}

/*
Overriding rule examples:
1. Base double withdraw(double), child int withdraw(double): invalid return type.
2. Base throws IOException, child throws Exception: invalid because Exception is broader.
3. Base protected, child public: valid because access is widened.
4. Base withdraw(double), child withdraw(int): not overriding; it is overloading.
*/
