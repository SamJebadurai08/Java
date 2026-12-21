public class UniversityEmployeeManagement {
    
}
abstract class Employee {

    final int empId;
    String name;

    Employee(int empId, String name) {
        this.empId = empId;
        this.name = name;
    }

    abstract double calculateSalary();

    void display() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + calculateSalary());
    }
}

class TeachingStaff extends Employee {

    double basicSalary;
    double allowance;

    TeachingStaff(int id, String name, double basic, double allowance) {
        super(id, name);
        this.basicSalary = basic;
        this.allowance = allowance;
    }

    double calculateSalary() {
        return basicSalary + allowance;
    }
}

class AdministrativeStaff extends Employee {

    double basicSalary;
    double bonus;

    AdministrativeStaff(int id, String name, double basic, double bonus) {
        super(id, name);
        this.basicSalary = basic;
        this.bonus = bonus;
    }

    double calculateSalary() {
        return basicSalary + bonus;
    }
}

class UniversityEmployeeManagementApp {
    public static void main(String[] args) {

        Employee e1 = new TeachingStaff(101, "Arun", 30000, 5000);
        Employee e2 = new AdministrativeStaff(102, "Kumar", 25000, 3000);

        e1.display();
        System.out.println();

        e2.display();
    }
}