
class Examination {

    public void calculateResult() {
        System.out.println("General Examination Result");
    }

    // Static method
    public static void examType() {
        System.out.println("General Examination");
    }

    // Overloaded methods
    public void display(int marks) {
        System.out.println("Marks: " + marks);
    }

    public void display(String name) {
        System.out.println("Student Name: " + name);
    }
}

class TheoryExamination extends Examination {

    // Method Overriding
    @Override
    public void calculateResult() {

        double written = 80;
        double internal = 90;

        double result = (written * 0.80) +
                        (internal * 0.20);

        System.out.println("Theory Result: " + result);
    }

    // Method Hiding
    public static void examType() {
        System.out.println("Theory Examination");
    }
}

class PracticalExamination extends Examination {

    @Override
    public void calculateResult() {

        double practical = 90;
        double viva = 80;

        double result = (practical * 0.60) +
                        (viva * 0.40);

        System.out.println("Practical Result: " + result);
    }
}

class ProjectExamination extends Examination {

    @Override
    public void calculateResult() {

        double project = 85;
        double presentation = 90;

        double result = (project * 0.70) +
                        (presentation * 0.30);

        System.out.println("Project Result: " + result);
    }
}

public class ResultCalculation {

    public static void main(String[] args) {

        // 1. Runtime Polymorphism

        Examination[] exams = new Examination[3];

        exams[0] = new TheoryExamination();
        exams[1] = new PracticalExamination();
        exams[2] = new ProjectExamination();

        System.out.println("===== Method Overriding =====");

        for (int i = 0; i < exams.length; i++) {
            exams[i].calculateResult();
        }

        // 2. Method Hiding

        System.out.println("\n===== Method Hiding =====");

        Examination e = new TheoryExamination();

        Examination.examType();

        TheoryExamination.examType();

        // 3. Compile-Time Method Selection

        System.out.println("\n===== Method Overloading =====");

        e.display(95);

        e.display("Arun");

        // 4. Reference and Actual Object

        System.out.println("\n===== Reference and Object =====");

        Examination obj = new TheoryExamination();

        obj.calculateResult();
    }
}
