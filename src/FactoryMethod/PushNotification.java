// Enzo Dutra - 241072044
package FactoryMethod;

public class PushNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("push sent: " + message);
    }
}
