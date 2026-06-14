// Enzo Dutra - 241072044
package FactoryMethod;

public class Main {
    public static void main(String[] args) {
        NotificationService service;

        service = new NotificationService(
                new EmailNotificationFactory());
        service.sendNotification("welcome to the system!");

        service = new NotificationService(
                new SMSNotificationFactory());
        service.sendNotification("welcome to the system!");

        service = new NotificationService(
                new PushNotificationFactory());
        service.sendNotification("welcome to the system!");
    }
}