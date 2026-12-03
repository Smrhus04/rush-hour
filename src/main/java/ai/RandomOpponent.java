package ai;

import logic.MoveGenerator;
import model.*;

import java.util.List;
import java.util.Random;

/**
 * Machine opponent that picks uniformly at random among all moves the
 * machine may legally make in one turn.
 */
public class RandomOpponent implements Opponent {
    private final Random random;

    /** Creates an opponent with a random seed. */
    public RandomOpponent() {
        this.random = new Random();
    }

    /**
     * Creates an opponent with a fixed seed, so tests are repeatable.
     *
     * @param seed the seed of the random generator
     */
    public RandomOpponent(long seed) {
        this.random = new Random(seed);
    }

    /**
     * Picks one of the machine's legal moves with equal probability.
     *
     * @param board the current board
     * @return a random legal move, or null if the machine has no moves
     */
    @Override
    public Move chooseMove(Board board) {
        List<Move> all = MoveGenerator.allMoves(board, Player.MACHINE);
        if (all.isEmpty()) return null;
        return all.get(random.nextInt(all.size()));
    }
}