package ai;

import logic.GameEngine;
import model.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RandomOpponentTest {

    private Board board() {
        Board b = new Board(6, 12);
        b.addVehicle(new Vehicle("A", 2, 0, 2, Orientation.HORIZONTAL, true, "HUMAN"));
        b.addVehicle(new Vehicle("C", 0, 5, 3, Orientation.VERTICAL, false, "NONE"));
        return b;
    }

    @Test
    void alwaysReturnsAValidMove() {
        Board b = board();
        RandomOpponent bot = new RandomOpponent(1);
        for (int i = 0; i < 50; i++) {
            Move m = bot.chooseMove(b);
            assertNotNull(m);
            assertTrue(GameEngine.isValidMove(b, m));
        }
    }

    @Test
    void sameSeedGivesSameMove() {
        Board b = board();
        assertEquals(new RandomOpponent(7).chooseMove(b).toString(),
                new RandomOpponent(7).chooseMove(b).toString());
    }

    @Test
    void returnsNullWhenNoMoves() {
        Board b = new Board(1, 2);
        b.addVehicle(new Vehicle("A", 0, 0, 2, Orientation.HORIZONTAL, false, "NONE"));
        assertNull(new RandomOpponent().chooseMove(b));
    }
}