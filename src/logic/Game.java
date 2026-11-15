package logic;

import model.*;
import util.GameLogger;

public class Game {
    private final Board board;
    private Player current = Player.HUMAN;
    private Player winner = null;

    public Game(Board board) { this.board = board; }

    public Board getBoard() { return board; }
    public Player getCurrentPlayer() { return current; }
    public Player getWinner() { return winner; }
    public boolean isOver() { return winner != null; }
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