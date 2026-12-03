import cli.CommandInterface;
import io.LevelLoader;
import model.Board;

/** Entry point: loads level1.txt (or the default board) and starts the CLI. */
public class Main {

    /**
     * Starts the program.
     *
     * @param args unused
     */
    public static void main(String[] args) {
        Board b = LevelLoader.loadOrDefault("level1.txt");
        new CommandInterface(b).run();
    }
}