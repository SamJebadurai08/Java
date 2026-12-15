
class Notification {

    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    void send() {
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
    }
}

class EmailNotification extends Notification {

    String subject;
    boolean attachment;

    EmailNotification(String recipient, String message,
                      String subject, boolean attachment) {

        super(recipient, message);

        this.subject = subject;
        this.attachment = attachment;
    }

    // Copy constructor
    EmailNotification(EmailNotification e) {
        this(e.recipient, e.message, e.subject, e.attachment);
    }

    void send() {
        System.out.println("\nEMAIL");
        super.send();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification extends Notification {

    String phoneNumber;
    int characterLimit;

    SMSNotification(String recipient, String message,
                    String phone, int limit) {

        super(recipient, message);

        this.phoneNumber = phone;
        this.characterLimit = limit;
    }

    // Copy constructor
    SMSNotification(SMSNotification s) {
        this(s.recipient, s.message,
             s.phoneNumber, s.characterLimit);
    }

    void send() {

        System.out.println("\nSMS");

        String finalMessage = message;

        if (message.length() > characterLimit) {
            finalMessage = message.substring(0, characterLimit);
        }

        System.out.println("Recipient: " + recipient);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Message: " + finalMessage);
    }
}

class PushNotification extends Notification {

    String deviceId;
    String priority;

    PushNotification(String recipient, String message,
                     String deviceId, String priority) {

        super(recipient, message);

        this.deviceId = deviceId;
        this.priority = priority;
    }

    // Copy constructor
    PushNotification(PushNotification p) {
        this(p.recipient, p.message, p.deviceId, p.priority);
    }

    void send() {
        System.out.println("\nPUSH");
        super.send();
        System.out.println("Device ID: " + deviceId);
        System.out.println("Priority: " + priority);
    }
}

public class NotificationService {

    public static void main(String[] args) {

        EmailNotification email =
            new EmailNotification(
                "Sam", "Your order is confirmed",
                "Order Update", true
            );

        SMSNotification sms =
            new SMSNotification(
                "Sam", "Your order is confirmed",
                "9876543210", 10
            );

        PushNotification push =
            new PushNotification(
                "Sam", "Your order is confirmed",
                "DEVICE101", "HIGH"
            );

        // Copy each channel with its own additional details.
        EmailNotification emailCopy =
            new EmailNotification(email);

        SMSNotification smsCopy =
            new SMSNotification(sms);

        PushNotification pushCopy =
            new PushNotification(push);

        // Common parent references demonstrate polymorphism.
        Notification[] notifications = {
            emailCopy, smsCopy, pushCopy
        };

        for (Notification n : notifications) {
            n.send();
        }
    }
}
