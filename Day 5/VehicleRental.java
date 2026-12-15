
class Vehicle {

    String registrationNumber;
    String brand;
    double rentPerDay;

    // Default constructor
    Vehicle() {
        registrationNumber = "TN00AA0000";
        brand = "Unknown";
        rentPerDay = 1000;

        System.out.println("Vehicle default constructor");
    }

    // Parameterized constructor
    Vehicle(String reg, String brand, double rent) {
        this.registrationNumber = reg;
        this.brand = brand;
        this.rentPerDay = rent;

        System.out.println("Vehicle parameterized constructor");
    }

    // Copy constructor
    Vehicle(Vehicle v) {
        this(v.registrationNumber, v.brand, v.rentPerDay);

        System.out.println("Vehicle copy constructor");
    }
}

class Car extends Vehicle {

    int seats;
    boolean ac;

    // Default constructor
    Car() {
        super();

        seats = 4;
        ac = false;

        System.out.println("Car default constructor");
    }

    // Parameterized constructor
    Car(String reg, String brand, double rent, int seats, boolean ac) {
        super(reg, brand, rent);

        this.seats = seats;
        this.ac = ac;

        System.out.println("Car parameterized constructor");
    }

    // Copy constructor
    Car(Car c) {
        super(c);

        this.seats = c.seats;
        this.ac = c.ac;

        System.out.println("Car copy constructor");
    }

    // Calculate rent
    double calculateRent(int days) {

        double total = rentPerDay * days;

        if (ac) {
            total = total + total * 0.10;
        }

        return total;
    }

    // Display details
    void display() {

        System.out.println("Registration: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: " + rentPerDay);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
    }
}

public class VehicleRental {

    public static void main(String[] args) {

        // 1. Parameterized constructor
        System.out.println("Full Details:");

        Car c1 = new Car("TN01AB1234", "Toyota", 2000, 5, true);

        c1.display();

        System.out.println("Rent for 3 days: " + c1.calculateRent(3));


        // 2. Default constructor
        System.out.println("\nDefault Details:");

        Car c2 = new Car();

        c2.display();


        // 3. Copy constructor
        System.out.println("\nCopy Details:");

        Car c3 = new Car(c2);

        c3.display();
    }
}
