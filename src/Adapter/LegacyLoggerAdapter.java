// Enzo Dutra - 241072044
package Adapter;

public class LegacyLoggerAdapter implements Logger {
    private final LegacyLogger legacy;

    public LegacyLoggerAdapter(LegacyLogger legacy) {
        this.legacy = legacy;
    }

    @Override
    public void info(String message) {
        legacy.log("info", message);
    }

    @Override
    public void error(String message) {
        legacy.log("error", message);
    }
}
