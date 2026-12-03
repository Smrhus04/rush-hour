package util;

import java.io.IOException;
import java.util.logging.*;

/** Writes game events (moves, winner, saves, errors) to the file game.log. */
public class GameLogger {
    private static final Logger LOGGER = Logger.getLogger("rushhour");

    static {
        try {
            LOGGER.setUseParentHandlers(false);
            FileHandler fh = new FileHandler("game.log", true);
            fh.setFormatter(new SimpleFormatter());
            LOGGER.addHandler(fh);
            LOGGER.setLevel(Level.INFO);
        } catch (IOException e) {
            System.out.println("Could not open game.log: " + e.getMessage());
        }
    }

    /**
     * Logs an informational message.
     *
     * @param msg the message to log
     */
    public static void info(String msg) { LOGGER.info(msg); }

    /**
     * Logs a warning message.
     *
     * @param msg the message to log
     */
    public static void warn(String msg) { LOGGER.warning(msg); }
}