class Employee {
    int employeeId;
    String name;
    double salary;

    static int nextId = 1001;
    static int totalEmployees = 0;

    Employee(String name, double salary) {
        this.employeeId = nextId;
        nextId++;
        this.name = name;
        this.salary = salary;
        totalEmployees++;
    }

    void display() {
        System.out.println("ID: " + employeeId
                + ", Name: " + name
                + ", Salary: " + salary);
    }

    static int getTotalEmployees() {
        return totalEmployees;
    }
}

public class EmployeePayrollManagementSystem {
    public static void main(String[] args) {
        Employee e1 = new Employee("Arun", 25000);
        Employee e2 = new Employee("Bala", 30000);
        Employee e3 = new Employee("Charan", 28000);
        Employee e4 = new Employee("Divya", 35000);
        Employee e5 = new Employee("Ezhil", 32000);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        System.out.println("Total employees: " + Employee.getTotalEmployees());
    }
}