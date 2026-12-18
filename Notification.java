class Notification {

    protected void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}

class EmailNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("Email: " + message);
    }
}

class SMSNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("SMS: " + message);
    }
}

class PushNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}

public class Main {

    static void send(Notification n) {
        n.sendNotification("Welcome Employee!");
    }

    public static void main(String[] args) {

        send(new EmailNotification());
        send(new SMSNotification());
        send(new PushNotification());
    }
}
