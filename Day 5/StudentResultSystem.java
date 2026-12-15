
class Person {

    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {

    int rollNumber;
    String department;

    Student(String name, int age, int roll, String dept) {

        super(name, age);

        rollNumber = roll;
        department = dept;
    }

    void display() {

        super.display();

        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Department: " + department);
    }
}

class GraduateStudent extends Student {

    double cgpa;
    String thesisTitle;

    GraduateStudent(String name, int age, int roll,
                    String dept, double cgpa, String thesis) {

        super(name, age, roll, dept);

        this.cgpa = cgpa;
        this.thesisTitle = thesis;
    }

    String getResult() {

        if (cgpa >= 8.5) {
            return "Distinction";
        } else if (cgpa >= 7) {
            return "First Class";
        } else {
            return "Pass";
        }
    }

    void display() {

        super.display();

        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis: " + thesisTitle);
        System.out.println("Result: " + getResult());
    }
}

public class StudentResultSystem {

    public static void main(String[] args) {

        GraduateStudent s1 =
            new GraduateStudent("Sam", 22, 101,
                                "CSE", 9.2, "AI");

        GraduateStudent s2 =
            new GraduateStudent("Arun", 23, 102,
                                "ECE", 7.5, "Robotics");

        GraduateStudent s3 =
            new GraduateStudent("Ravi", 24, 103,
                                "IT", 6.5, "Cloud Computing");

        s1.display();

        System.out.println("\n----------------");

        s2.display();

        System.out.println("\n----------------");

        s3.display();
    }
}
