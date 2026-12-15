
class Staff {

    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {

        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    double calculatePay() {
        return salary;
    }

    void display() {

        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + salary);
        System.out.println("Total Pay: " + calculatePay());
    }
}

class Doctor extends Staff {

    String specialization;
    double consultationFee;

    Doctor(int id, String name, double salary,
           String specialization, double fee) {

        super(id, name, salary);

        this.specialization = specialization;
        this.consultationFee = fee;
    }

    double calculatePay() {
        return salary + consultationFee * 10;
    }
}

class Nurse extends Staff {

    String shift;
    int wardNumber;

    Nurse(int id, String name, double salary,
          String shift, int ward) {

        super(id, name, salary);

        this.shift = shift;
        this.wardNumber = ward;
    }

    double calculatePay() {

        if (shift.equalsIgnoreCase("Night")) {
            return salary + 3000;
        }

        return salary;
    }
}

class Technician extends Staff {

    String labName;
    int certifications;

    Technician(int id, String name, double salary,
               String lab, int certifications) {

        super(id, name, salary);

        this.labName = lab;
        this.certifications = certifications;
    }

    double calculatePay() {
        return salary + certifications * 1000;
    }
}

public class HospitalStaffManagement {

    public static void main(String[] args) {

        Staff[] staff = {

            new Doctor(101, "Sam", 50000,
                       "Cardiology", 500),

            new Nurse(102, "Arun", 30000,
                      "Night", 5),

            new Technician(103, "Ravi", 25000,
                           "Blood Lab", 3)
        };

        for (Staff s : staff) {

            System.out.println("\n----------------");

            s.display();
        }
    }
}
