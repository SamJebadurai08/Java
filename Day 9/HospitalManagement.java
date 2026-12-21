public class HospitalManagement {
    
}
abstract class Patient {

    final int patientId;
    String name;

    Patient(int id, String name) {
        patientId = id;
        this.name = name;
    }

    abstract double calculateCharge();

    void display() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Treatment Charge: " + calculateCharge());
    }
}

class Inpatient extends Patient {

    double dailyCharge;
    int days;

    Inpatient(int id, String name, double charge, int days) {
        super(id, name);
        dailyCharge = charge;
        this.days = days;
    }

    double calculateCharge() {
        return dailyCharge * days;
    }
}

class Outpatient extends Patient {

    double consultationFee;
    double treatmentFee;

    Outpatient(int id, String name, double consultation, double treatment) {
        super(id, name);
        consultationFee = consultation;
        treatmentFee = treatment;
    }

    double calculateCharge() {
        return consultationFee + treatmentFee;
    }
}

class HospitalManagementApp {
    public static void main(String[] args) {

        Patient p1 = new Inpatient(101, "Arun", 2000, 3);

        Patient p2 = new Outpatient(102, "Bala", 500, 1500);

        p1.display();

        System.out.println();

        p2.display();
    }
}