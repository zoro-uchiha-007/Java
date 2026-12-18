class Examination {
    void calculateResult() {
        System.out.println("General examination result");
    }

    static void examType() {
        System.out.println("General examination");
    }

    final void rules() {
        System.out.println("Common examination rules");
    }
}

class TheoryExamination extends Examination {
    @Override
    void calculateResult() {
        double written = 80;
        double internal = 90;
        double result = written * 0.80 + internal * 0.20;
        System.out.println("Theory Result: " + result);
    }

    // Static method is hidden, not overridden.
    static void examType() {
        System.out.println("Theory examination");
    }
}

class PracticalExamination extends Examination {
    @Override
    void calculateResult() {
        double practical = 85;
        double viva = 90;
        double result = practical * 0.60 + viva * 0.40;
        System.out.println("Practical Result: " + result);
    }
}

class ProjectExamination extends Examination {
    @Override
    void calculateResult() {
        double project = 90;
        double presentation = 80;
        double result = project * 0.70 + presentation * 0.30;
        System.out.println("Project Result: " + result);
    }
}

public class Q3_ExaminationPolymorphism {
    public static void main(String[] args) {
        Examination[] exams = {
            new TheoryExamination(),
            new PracticalExamination(),
            new ProjectExamination()
        };

        for (Examination exam : exams) {
            exam.calculateResult();
        }

        Examination e = new TheoryExamination();
        e.examType(); // Static method is selected using reference type.
        e.rules();
    }
}

/*
Key points:
1. e.calculateResult() executes the TheoryExamination version because the actual
   object type decides an overridden instance method at runtime.
2. Static methods are hidden, not overridden; selection uses reference type.
3. A final method cannot be overridden.
4. Constructors cannot be overridden because constructors are not inherited.
5. Overloading is selected at compile time using the declared types and arguments.
*/
