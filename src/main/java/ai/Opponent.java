package ai;

import model.Board;
import model.Move;

/** Strategy for choosing the machine's next move. */
public interface Opponent {

    /**
     * Chooses the machine's move on the given board.
     *
     * @param board the current board
     * @return the chosen move, or null if no move is possible
     */
    Move chooseMove(Board board);
}