// Enzo Dutra - 241072044
package FactoryMethod;

public class SMSNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("sms sent: " + message);
    }
}