public class EmployeeAttendance {
    
}
abstract class Employee {

    String name;
    final String policyCode;
    int presentDays;
    int absentDays;

    Employee(String name, String code) {
        this.name = name;
        policyCode = code;
    }

    void recordAttendance(int present, int absent) {
        presentDays = present;
        absentDays = absent;
    }

    abstract double calculateDeduction();

    void report() {
        System.out.println("Name: " + name);
        System.out.println("Policy Code: " + policyCode);
        System.out.println("Present Days: " + presentDays);
        System.out.println("Absent Days: " + absentDays);
        System.out.println("Deduction: " + calculateDeduction());
    }
}

class PermanentEmployee extends Employee {

    PermanentEmployee(String name, String code) {
        super(name, code);
    }

    double calculateDeduction() {
        return absentDays * 500;
    }
}

class ContractEmployee extends Employee {

    ContractEmployee(String name, String code) {
        super(name, code);
    }

    double calculateDeduction() {
        return absentDays * 300;
    }
}

class EmployeeAttendanceApp {
    public static void main(String[] args) {

        Employee e1 = new PermanentEmployee("Arun", "P101");
        Employee e2 = new ContractEmployee("Bala", "C101");

        e1.recordAttendance(25, 5);
        e2.recordAttendance(27, 3);

        e1.report();

        System.out.println();

        e2.report();
    }
}