class Notification {

    void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}

class EmailNotification extends Notification {

    @Override
    void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}

class SMSNotification extends Notification {

    @Override
    void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}

class PushNotification extends Notification {

    @Override
    void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}

public class EmployeeNotification {

    // Accepts parent class reference
    static void send(Notification n, String message) {
        n.sendNotification(message);
    }

    public static void main(String[] args) {

        Notification n1 = new EmailNotification();
        Notification n2 = new SMSNotification();
        Notification n3 = new PushNotification();

        send(n1, "Welcome Employee");
        send(n2, "Your OTP is 1234");
        send(n3, "New application update");
    }
}