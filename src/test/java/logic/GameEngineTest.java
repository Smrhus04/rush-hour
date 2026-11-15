package logic;

import model.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameEngineTest {

    private Board board() {
        Board b = new Board(6, 12);
        b.addVehicle(new Vehicle("A", 2, 0, 2, Orientation.HORIZONTAL, true, "HUMAN"));
        b.addVehicle(new Vehicle("B", 0, 5, 3, Orientation.VERTICAL, false, "NONE"));
        return b;
    }

    @Test
    void validSlideMovesVehicle() {
        Board b = board();
        GameEngine.applyMove(b, new Move("A", 3));
        assertEquals(3, b.getVehicles().get(0).getCol());
    }

    @Test
    void longSlideIsAllowed() {
        assertTrue(GameEngine.isValidMove(board(), new Move("A", 3)));
    }

    @Test
    void collisionIsRejected() {
        assertFalse(GameEngine.isValidMove(board(), new Move("A", 5)));
    }

    @Test
    void movingOutsideBoardIsRejected() {
        assertFalse(GameEngine.isValidMove(board(), new Move("A", -1)));
    }

    @Test
    void zeroStepsIsRejected() {
        assertFalse(GameEngine.isValidMove(board(), new Move("A", 0)));
    }

    @Test
    void unknownVehicleIsRejected() {
        assertFalse(GameEngine.isValidMove(board(), new Move("Z", 1)));
    }

    @Test
    void illegalMoveThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> GameEngine.applyMove(board(), new Move("A", 5)));
    }

    @Test
    void exitBlockedWhenPathIsBlocked() {
        assertFalse(GameEngine.isValidMove(board(), new Move("A", 0, true)));
    }

    @Test
    void exitAllowedWhenPathIsClear() {
        Board b = new Board(6, 12);
        b.addVehicle(new Vehicle("A", 2, 0, 2, Orientation.HORIZONTAL, true, "HUMAN"));
        assertTrue(GameEngine.isValidMove(b, new Move("A", 0, true)));
    }

    @Test
    void humanStartsAndTurnsAlternate() {
        Game g = new Game(board());
        assertEquals(Player.HUMAN, g.getCurrentPlayer());
        g.play(new Move("B", 3));
        assertEquals(Player.MACHINE, g.getCurrentPlayer());
    }

    @Test
    void exitMoveEndsGameWithWinner() {
        Board b = new Board(6, 12);
        b.addVehicle(new Vehicle("A", 2, 0, 2, Orientation.HORIZONTAL, true, "HUMAN"));
        Game g = new Game(b);
        g.play(new Move("A", 0, true));
        assertTrue(g.isOver());
        assertEquals(Player.HUMAN, g.getWinner());
    }
}
