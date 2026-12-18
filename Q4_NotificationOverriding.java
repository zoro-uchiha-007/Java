class Notification {
    protected void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}

class EmailNotification extends Notification {
    @Override
    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}

class SMSNotification extends Notification {
    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}

class PushNotification extends Notification {
    @Override
    public void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}

public class Q4_NotificationOverriding {
    static void send(Notification notification, String message) {
        notification.sendNotification(message);
    }

    public static void main(String[] args) {
        send(new EmailNotification(), "Meeting at 10 AM");
        send(new SMSNotification(), "Your OTP is 1234");
        send(new PushNotification(), "You have a new update");
    }
}

/*
The incorrect version sendNotification(Object message) does not override
sendNotification(String message). It is a different method (overloading).

Changing a parameter type creates a different method signature.
Changing only the return type does not create a valid overload.
Use @Override so the compiler reports an error if the method does not
actually override a superclass method.
*/
