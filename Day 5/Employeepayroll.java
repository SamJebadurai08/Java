
class Employee {

    int id;
    String name;
    double basicSalary;

    // Default constructor
    Employee() {
        System.out.println("Employee default constructor");
    }

    // Parameterized constructor
    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
    }
}

class Manager extends Employee {

    double bonusPercentage;
    int teamSize;

    // Default constructor
    Manager() {
        super();
        System.out.println("Manager default constructor");
    }

    // Parameterized constructor
    Manager(int id, String name, double salary,
            double bonus, int teamSize) {

        super(id, name, salary);

        this.bonusPercentage = bonus;
        this.teamSize = teamSize;
    }

    void calculateSalary() {
        double total = basicSalary +
                (basicSalary * bonusPercentage / 100);

        System.out.println("Total Salary: " + total);
    }

    void display() {
        super.display();

        System.out.println("Bonus: " + bonusPercentage + "%");
        System.out.println("Team Size: " + teamSize);

        calculateSalary();
    }
}

public class Employeepayroll {

    public static void main(String[] args) {

        Manager m1 = new Manager(
            101, "Sam", 50000, 20, 5
        );

        System.out.println("\nFull Details:");
        m1.display();

        System.out.println("\nPlaceholder Manager:");

        Manager m2 = new Manager();
        m2.display();
    }
}
