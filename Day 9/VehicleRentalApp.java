abstract class Vehicle {

    final String registrationNumber;
    double rate;

    Vehicle(String number, double rate) {
        registrationNumber = number;
        this.rate = rate;
    }

    abstract double calculateRent(int days);

    void display() {
        System.out.println("Registration: " + registrationNumber);
    }
}

class Car extends Vehicle {

    Car(String number, double rate) {
        super(number, rate);
    }

    double calculateRent(int days) {
        return (rate * days) + (rate * days * 0.10);
    }
}

class Bike extends Vehicle {

    Bike(String number, double rate) {
        super(number, rate);
    }

    double calculateRent(int days) {
        return rate * days;
    }
}

class VehicleRentalApp {
    public static void main(String[] args) {

        Vehicle v1 = new Car("TN38AB1234", 2000);
        Vehicle v2 = new Bike("TN38CD5678", 500);

        v1.display();
        System.out.println("Car Rent: " + v1.calculateRent(3));

        System.out.println();

        v2.display();
        System.out.println("Bike Rent: " + v2.calculateRent(3));
    }
}