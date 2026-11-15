import cli.CommandInterface;
import io.LevelLoader;
import model.Board;

public class Main {
    public static void main(String[] args) {
        Board b = LevelLoader.loadOrDefault("level1.txt");
        new CommandInterface(b).run();
    }
}