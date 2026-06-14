// Enzo Dutra - 241072044
package Adapter;

public class LegacyLogger {
    public void log(String level, String text) {
        System.out.println("[" + level + "] " + text);
    }
}
