package cli;

import ai.Opponent;
import ai.RandomOpponent;
import db.BoardRepository;
import io.BoardPrinter;
import logic.Game;
import model.*;
import util.GameLogger;

import java.util.Scanner;

/**
 * Text command interface: edit the board, save and load it, and play the
 * human against the machine. It only parses commands and delegates the
 * real work to the other layers.
 */
public class CommandInterface {
    private Board board;
    private Game game;
    private final Opponent bot = new RandomOpponent();
    private final Scanner in = new Scanner(System.in);
    private final BoardRepository repo = new BoardRepository("boards.db");

    /**
     * Creates the interface for a starting board.
     *
     * @param board the board to start with
     */
    public CommandInterface(Board board) {
        this.board = board;
        this.game = new Game(board);
        GameLogger.info("Game started");
    }

    /** Starts a fresh game on the current board (human moves first). */
    private void restartGame() {
        this.game = new Game(board);
        GameLogger.info("Game restarted");
    }

    /**
     * Runs the command loop until the user quits or someone wins.
     * Commands: show, move, exit, new, add, remove, save, loadDB, list, quit.
     */
    public void run() {
        System.out.println("Commands: show | move <id> <steps> | exit <id> | new <r> <c> | "
                + "add <id> <r> <c> <len> <H/V> [owner] | remove <id> | "
                + "save <name> | loadDB <name> | list | quit");
        while (true) {
            System.out.print("> ");
            if (!in.hasNextLine()) break;
            String line = in.nextLine().trim();
            if (line.isEmpty()) continue;
            String[] p = line.split("\\s+");

            try {
                switch (p[0]) {
                    case "show" -> BoardPrinter.print(board);
                    case "move" -> humanTurn(new Move(p[1], Integer.parseInt(p[2])));
                    case "exit" -> humanTurn(new Move(p[1], 0, true));
                    case "new" -> {
                        board = new Board(Integer.parseInt(p[1]), Integer.parseInt(p[2]));
                        restartGame();
                        System.out.println("New empty board");
                    }
                    case "add" -> {
                        Orientation o = p[5].equals("H") ? Orientation.HORIZONTAL : Orientation.VERTICAL;
                        String owner = p.length > 6 ? p[6] : "NONE";
                        Vehicle v = new Vehicle(p[1], Integer.parseInt(p[2]), Integer.parseInt(p[3]),
                                Integer.parseInt(p[4]), o, !owner.equals("NONE"), owner);
                        board.addVehicle(v);
                        restartGame();
                        GameLogger.info("Vehicle added: " + p[1]);
                    }
                    case "remove" -> {
                        board.removeVehicle(p[1]);
                        restartGame();
                        GameLogger.info("Vehicle removed: " + p[1]);
                    }
                    case "save" -> {
                        repo.save(p[1], board);
                        System.out.println("Saved '" + p[1] + "'");
                        GameLogger.info("Board saved as '" + p[1] + "'");
                    }
                    case "loadDB" -> {
                        board = repo.load(p[1]);
                        restartGame();
                        System.out.println("Loaded '" + p[1] + "'");
                        GameLogger.info("Board loaded from DB: '" + p[1] + "'");
                    }
                    case "list" -> System.out.println("Saved boards: " + repo.list());
                    case "quit" -> {
                        GameLogger.info("Player quit");
                        return;
                    }
                    default -> System.out.println("Unknown command");
                }
            } catch (ArrayIndexOutOfBoundsException | NumberFormatException e) {
                System.out.println("Bad command format");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                GameLogger.warn("Rejected: " + e.getMessage());
            } catch (java.sql.SQLException e) {
                System.out.println("DB error: " + e.getMessage());
                GameLogger.warn("DB error: " + e.getMessage());
            }

            if (game.isOver()) {
                System.out.println("Winner: " + game.getWinner());
                return;
            }
        }
    }

    /**
     * Plays the human's move and, if the game continues, the machine's reply.
     *
     * @param m the human's move
     */
    private void humanTurn(Move m) {
        game.play(m);
        System.out.println("You: " + m);
        if (game.isOver()) return;

        Move reply = bot.chooseMove(board);
        if (reply == null) {
            System.out.println("Machine has no moves");
            GameLogger.info("Machine has no moves");
            return;
        }
        game.play(reply);
        System.out.println("Machine: " + reply);
        BoardPrinter.print(board);
    }
}