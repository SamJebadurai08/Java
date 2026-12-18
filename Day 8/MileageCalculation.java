class Vehicle {

    protected void startEngine() {
        System.out.println("Vehicle engine starting");
    }

    protected double calculateMileage() {
        return 0.0;
    }

    public void displayVehicleDetails() {
        System.out.println("Vehicle Details");
    }
}

class PetrolCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Petrol engine ignition started");
    }

    @Override
    public double calculateMileage() {
        return 18.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Vehicle Type: Petrol Car");
        System.out.println("Mileage: " + calculateMileage() + " km/litre");
    }
}

class ElectricCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Electric motor activated");
    }

    @Override
    public double calculateMileage() {
        return 7.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Vehicle Type: Electric Car");
        System.out.println("Mileage: " + calculateMileage() + " km/kWh");
    }
}

class HybridCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Petrol and electric power activated");
    }

    @Override
    public double calculateMileage() {
        return 25.0;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Vehicle Type: Hybrid Car");
        System.out.println("Mileage: " + calculateMileage() + " km/litre (equivalent)");
    }
}

public class MileageCalculation {

    public static void main(String[] args) {

        Vehicle v;

        v = new PetrolCar();

        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage());
        v.displayVehicleDetails();

        System.out.println();

        v = new ElectricCar();

        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage());
        v.displayVehicleDetails();

        System.out.println();

        v = new HybridCar();

        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage());
        v.displayVehicleDetails();
    }
}