package util;

import java.io.IOException;
import java.util.logging.*;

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

    public static void info(String msg) { LOGGER.info(msg); }
    public static void warn(String msg) { LOGGER.warning(msg); }
}