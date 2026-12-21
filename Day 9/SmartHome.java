public class SmartHome {
    
}
abstract class Device {

    final int deviceId;

    Device(int id) {
        deviceId = id;
    }

    abstract void switchOn();

    void switchOff() {
        System.out.println("Device switched OFF");
    }

    void display() {
        System.out.println("Device ID: " + deviceId);
    }
}

class Light extends Device {

    Light(int id) {
        super(id);
    }

    void switchOn() {
        System.out.println("Light is glowing");
    }
}

class Fan extends Device {

    Fan(int id) {
        super(id);
    }

    void switchOn() {
        System.out.println("Fan is rotating");
    }
}

class AirConditioner extends Device {

    AirConditioner(int id) {
        super(id);
    }

    void switchOn() {
        System.out.println("AC is cooling the room");
    }
}

class SmartHomeApp {
    public static void main(String[] args) {

        Device[] devices = {
            new Light(101),
            new Fan(102),
            new AirConditioner(103)
        };

        for (Device d : devices) {
            d.display();
            d.switchOn();
            d.switchOff();
            System.out.println();
        }
    }
}