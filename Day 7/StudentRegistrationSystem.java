class Student {
    int studentId;
    String name;
    static int totalStudents = 0;

    Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        totalStudents++;
    }

    void display() {
        System.out.println("Student ID: " + studentId + ", Name: " + name);
    }

    static int getTotalStudents() {
        return totalStudents;
    }
}

public class StudentRegistrationSystem {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Arun");
        Student s2 = new Student(102, "Bala");
        Student s3 = new Student(103, "Charan");
        Student s4 = new Student(104, "Deepa");

        s1.display();
        s2.display();
        s3.display();
        s4.display();

        System.out.println("Total registrations: " + Student.getTotalStudents());
    }
}