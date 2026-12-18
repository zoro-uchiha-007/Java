class Employee {
    int employeeId;
    String employeeName;
    double basicSalary;

    Employee(int id, String name, double salary) {
        employeeId = id;
        employeeName = name;
        basicSalary = salary;
    }

    protected double calculateSalary() {
        return basicSalary;
    }
}

class PermanentEmployee extends Employee {
    PermanentEmployee(int id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    public double calculateSalary() {
        return basicSalary + (basicSalary * 0.20) + (basicSalary * 0.10);
    }
}

class ContractEmployee extends Employee {
    int workingDays;
    double dailyWage;

    ContractEmployee(int id, String name, int days, double wage) {
        super(id, name, 0);
        workingDays = days;
        dailyWage = wage;
    }

    @Override
    public double calculateSalary() {
        return workingDays * dailyWage;
    }
}

class Intern extends Employee {
    Intern(int id, String name) {
        super(id, name, 0);
    }

    @Override
    public double calculateSalary() {
        return 12000;
    }
}

public class Q1_EmployeeOverriding {
    public static void main(String[] args) {
        Employee e;

        e = new PermanentEmployee(101, "Arun", 30000);
        System.out.println("Permanent Employee Salary: " + e.calculateSalary());

        e = new ContractEmployee(102, "Bala", 20, 800);
        System.out.println("Contract Employee Salary: " + e.calculateSalary());

        e = new Intern(103, "Charan");
        System.out.println("Intern Stipend: " + e.calculateSalary());
    }
}

/*
Overriding access rules:
1. Base protected -> child protected or public is valid.
2. Base protected -> child private is invalid (cannot reduce visibility).
3. A child method may widen access, but cannot make it more restrictive.
*/
