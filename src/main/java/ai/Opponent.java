package ai;

import model.Board;
import model.Move;

/** Strategy for choosing the machine's next move. */
public interface Opponent {
    Move chooseMove(Board board);
}
