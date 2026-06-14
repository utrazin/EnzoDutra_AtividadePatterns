// Enzo Dutra - 241072044
package Adapter;

public class Application {
    private final Logger logger;

    public Application(Logger logger) {
        this.logger = logger;
    }

    public void run() {
        logger.info("starting application");
        logger.error("failed to connect to database");
    }
}
