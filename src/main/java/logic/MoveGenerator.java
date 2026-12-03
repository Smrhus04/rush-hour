package logic;

import model.*;

import java.util.ArrayList;
import java.util.List;

/** Generates the valid moves of a vehicle or of a whole board. */
public class MoveGenerator {

    /**
     * Lists every valid move of one vehicle: slides of any length along its
     * axis through contiguous empty cells, plus an exit move if it is a Hero
     * Car with a clear path to its exit.
     *
     * @param board the current board
     * @param v     the vehicle to generate moves for
     * @return all valid moves of the vehicle (may be empty)
     */
    public static List<Move> movesFor(Board board, Vehicle v) {
        List<Move> moves = new ArrayList<>();
        int dr = (v.getOrientation() == Orientation.VERTICAL) ? 1 : 0;
        int dc = (v.getOrientation() == Orientation.HORIZONTAL) ? 1 : 0;

        int r = v.getRow() + dr * v.getLength();
        int c = v.getCol() + dc * v.getLength();
        int steps = 1;
        while (board.isCellEmpty(r, c)) {
            moves.add(new Move(v.getId(), steps));
            r += dr;
            c += dc;
            steps++;
        }

        r = v.getRow() - dr;
        c = v.getCol() - dc;
        steps = 1;
        while (board.isCellEmpty(r, c)) {
            moves.add(new Move(v.getId(), -steps));
            r -= dr;
            c -= dc;
            steps++;
        }

        if (v.isHero() && GameEngine.canExit(board, v)) {
            moves.add(new Move(v.getId(), 0, true));
        }
        return moves;
    }

    /**
     * Lists the valid moves of every vehicle on the board, including exit
     * moves of both Hero Cars.
     *
     * @param board the current board
     * @return all valid moves on the board
     */
    public static List<Move> allMoves(Board board) {
        List<Move> all = new ArrayList<>();
        for (Vehicle v : board.getVehicles()) {
            all.addAll(movesFor(board, v));
        }
        return all;
    }

    /**
     * Lists the moves a given player may make: any slide of any vehicle, but
     * an exit move only for that player's own Hero Car.
     *
     * @param board  the current board
     * @param player the player about to move
     * @return all moves available to the player
     */
    public static List<Move> allMoves(Board board, Player player) {
        List<Move> all = new ArrayList<>();
        for (Vehicle v : board.getVehicles()) {
            for (Move m : movesFor(board, v)) {
                if (m.isExit() && !v.getOwner().equals(player.name())) continue;
                all.add(m);
            }
        }
        return all;
    }
}