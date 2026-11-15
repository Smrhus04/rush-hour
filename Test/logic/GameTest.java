package logic;

import ai.RandomOpponent;
import model.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    private Board board() {
        Board b = new Board(6, 12);
        b.addVehicle(new Vehicle("A", 2, 0, 2, Orientation.HORIZONTAL, true, "HUMAN"));
        b.addVehicle(new Vehicle("B", 4, 10, 2, Orientation.HORIZONTAL, true, "MACHINE"));
        return b;
    }

    @Test
    void humanCannotExitMachineHero() {
        Game g = new Game(board());
        assertThrows(IllegalArgumentException.class,
                () -> g.play(new Move("B", 0, true)));
    }

    @Test
    void machineNeverExitsHumanHero() {
        Board b = board();
        RandomOpponent bot = new RandomOpponent(3);
        for (int i = 0; i < 300; i++) {
            Move m = bot.chooseMove(b);
            assertFalse(m.isExit() && m.getVehicleId().equals("A"));
        }
    }

    @Test
    void humanWinsByExitingOwnHero() {
        Game g = new Game(board());
        g.play(new Move("A", 0, true));
        assertEquals(Player.HUMAN, g.getWinner());
    }
}