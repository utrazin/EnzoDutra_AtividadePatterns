// Enzo Dutra - 241072044
package FactoryMethod;

public class PushNotificationFactory extends NotificationFactory {
    @Override
    public Notification createNotification() {
        return new PushNotification();
    }
}