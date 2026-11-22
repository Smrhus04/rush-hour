package ai;

import logic.MoveGenerator;
import model.*;

import java.util.List;
import java.util.Random;

public class RandomOpponent implements Opponent {
    private final Random random;

    public RandomOpponent() {
        this.random = new Random();
    }

    // نمرر seed عشان نقدر نختبره بنتيجة ثابتة
    public RandomOpponent(long seed) {
        this.random = new Random(seed);
    }
@Override
    public Move chooseMove(Board board) {
        List<Move> all = MoveGenerator.allMoves(board, Player.MACHINE);
        if (all.isEmpty()) return null;
        return all.get(random.nextInt(all.size()));
    }
}