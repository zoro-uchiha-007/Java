class Student {
    int rollNo;
    String name;
    String course;
    double fees;
    String email;

    Student(int rollNo, String name) {
        this(rollNo, name, "General");
    }

    Student(int rollNo, String name, String course) {
        this(rollNo, name, course, 50000.0);
    }

    Student(int rollNo, String name, String course, double fees) {
        this(rollNo, name, course, fees, name.toLowerCase().replace(" ", ".") + rollNo + "@college.edu");
    }

    Student(int rollNo, String name, String course, double fees, String email) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.fees = fees;
        this.email = email;
    }

    Student(Student other) {
        this(other.rollNo, other.name, other.course, other.fees, other.email);
    }

    void display() {
        System.out.println(rollNo + " | " + name + " | " + course + " | " + fees + " | " + email);
    }
}

public class Q7 {
    public static void main(String[] args) {
        Student s1 = new Student(1, "Asha Rao");
        Student s2 = new Student(2, "Ravi Kumar", "Physics");
        Student s3 = new Student(3, "Meena Iyer", "Maths", 65000.0);
        Student s4 = new Student(4, "John Paul", "Biology", 72000.0, "john@mail.com");
        Student s5 = new Student(s3);

        s1.display();
        s2.display();
        s3.display();
        s4.display();
        s5.display();

        s3.name = "Changed Name";
        s3.fees = 1.0;
        System.out.println("After changing original:");
        s3.display();
        s5.display();
    }
}
