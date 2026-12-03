package logic;

import model.*;
import util.GameLogger;

/**
 * One game in progress: owns the turn order (the human starts) and detects
 * the winner when a player takes their Hero Car out of the board.
 */
public class Game {
    private final Board board;
    private Player current = Player.HUMAN;
    private Player winner = null;

    /**
     * Starts a game on the given board.
     *
     * @param board the starting board
     */
    public Game(Board board) { this.board = board; }

    /** @return the board being played */
    public Board getBoard() { return board; }

    /** @return the player whose turn it is */
    public Player getCurrentPlayer() { return current; }

    /** @return the winner, or null while the game is still running */
    public Player getWinner() { return winner; }

    /** @return true once a player has won */
    public boolean isOver() { return winner != null; }

    /**
     * Plays a move for the current player, logs it, then passes the turn or
     * records the win.
     *
     * @param move the move to play
     * @throws IllegalStateException    if the game is already over
     * @throws IllegalArgumentException if the move is illegal, or tries to
     *         exit a Hero Car that does not belong to the current player
     */
    public void play(Move move) {
        if (isOver()) throw new IllegalStateException("Game is over");
        if (move.isExit()) {
            Vehicle v = board.getVehicles().stream()
                    .filter(x -> x.getId().equals(move.getVehicleId()))
                    .findFirst().orElse(null);
            if (v == null || !v.getOwner().equals(current.name())) {
                throw new IllegalArgumentException("You can only exit your own Hero Car");
            }
        }
        GameEngine.applyMove(board, move);
        GameLogger.info(current + " played " + move);
        if (move.isExit()) {
            winner = current;
            GameLogger.info("Winner: " + winner);
            return;
        }
        current = (current == Player.HUMAN) ? Player.MACHINE : Player.HUMAN;
    }
}