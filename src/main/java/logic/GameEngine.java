package logic;

import model.*;

/** Stateless rules of the game: validating and applying moves, and exits. */
public class GameEngine {

    /**
     * Checks whether a move is legal on the given board.
     *
     * @param board the current board
     * @param move  the move to check
     * @return true if the vehicle exists and the move is a valid slide or a
     *         valid Hero Car exit
     */
    public static boolean isValidMove(Board board, Move move) {
        Vehicle v = findVehicle(board, move.getVehicleId());
        if (v == null) return false;

        if (move.isExit()) {
            return v.isHero() && canExit(board, v);
        }
        if (move.getSteps() == 0) return false;

        for (Move m : MoveGenerator.movesFor(board, v)) {
            if (!m.isExit() && m.getSteps() == move.getSteps()) return true;
        }
        return false;
    }

    /**
     * Applies a move to the board: slides the vehicle, or removes the Hero
     * Car from the board for an exit move.
     *
     * @param board the board to modify
     * @param move  the move to apply
     * @throws IllegalArgumentException if the move is not valid
     */
    public static void applyMove(Board board, Move move) {
        if (!isValidMove(board, move)) {
            throw new IllegalArgumentException("Illegal move: " + move);
        }
        Vehicle v = findVehicle(board, move.getVehicleId());

        if (move.isExit()) {
            board.getVehicles().remove(v);
            return;
        }
        if (v.getOrientation() == Orientation.HORIZONTAL) {
            v.setPosition(v.getRow(), v.getCol() + move.getSteps());
        } else {
            v.setPosition(v.getRow() + move.getSteps(), v.getCol());
        }
    }

    /**
     * Tells whether a player has won, meaning that player's Hero Car is no
     * longer on the board.
     *
     * @param board  the current board
     * @param player the player to check
     * @return true if the player's Hero Car has left the board
     */
    public static boolean isWinner(Board board, Player player) {
        for (Vehicle v : board.getVehicles()) {
            if (v.isHero() && v.getOwner().equals(player.name())) {
                return false;
            }
        }
        return true;
    }

    /**
     * Checks whether a Hero Car has a clear path to its exit. The human's
     * exit is the right edge, the machine's exit is the left edge.
     *
     * @param board the current board
     * @param hero  the Hero Car to check
     * @return true if every cell between the car and its exit edge is empty
     */
    public static boolean canExit(Board board, Vehicle hero) {
        int row = hero.getRow();
        if (hero.getOwner().equals(Player.HUMAN.name())) {
            for (int c = hero.getCol() + hero.getLength(); c < board.getCols(); c++) {
                if (!board.isCellEmpty(row, c)) return false;
            }
        } else {
            for (int c = hero.getCol() - 1; c >= 0; c--) {
                if (!board.isCellEmpty(row, c)) return false;
            }
        }
        return true;
    }

    /**
     * Finds a vehicle by id.
     *
     * @param board the board to search
     * @param id    the vehicle id
     * @return the vehicle, or null if there is none with that id
     */
    private static Vehicle findVehicle(Board board, String id) {
        for (Vehicle v : board.getVehicles()) {
            if (v.getId().equals(id)) return v;
        }
        return null;
    }
}