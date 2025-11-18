package OOPS.override;

class Notification {
    String recipient;
    String message;

    public Notification(String recipient, String message){
        this.recipient = recipient;
        this.message = message;
    }

    public void send(){
        System.out.println("Default notification sent.");
    }

    public String getRecipient(){
        return recipient;
    }

    public String getMessage(){
        return message;
    }
}

class EmailNotification extends Notification{
    public EmailNotification(String recipient, String message){
        super(recipient, message);
    }

    @Override
    public void send() {
        System.out.println("Email sent to " + getRecipient() + " with body: " + getMessage());
    }
}

class SMSNotification extends Notification{
    public SMSNotification(String recipient, String message){
        super(recipient, message);
    }

    @Override
    public void send() {
        System.out.println("SMS sent to " + getRecipient() + " with body: " + getMessage());
    }
}

class PushNotification extends Notification{
    public PushNotification(String recipient, String message){
        super(recipient, message);
    }

    @Override
    public void send() {
        System.out.println("Push notification sent to device " + getRecipient() + " with alert: " + getMessage());
    }
}

// Main class to test the implementation
public class Demo {
    public static void main(String[] args) {
        // Create different notification objects
        Notification email = new EmailNotification("john@example.com", "Welcome to our platform!");
        Notification sms = new SMSNotification("+1234567890", "Your OTP is 9876");
        Notification push = new PushNotification("device_xyz123", "New message received");

        // Store them in an array (polymorphism)
        Notification[] allNotifications = {email, sms, push};

        // Send all notifications using a loop
        System.out.println("Sending notifications:");
        for (Notification notification : allNotifications) {
            notification.send(); // Runtime polymorphism - calls the appropriate send() method
        }
    }
}