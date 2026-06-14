// Enzo Dutra - 241072044
package FactoryMethod;

public class EmailNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("e-mail sent: " + message);
    }
}