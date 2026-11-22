package logic;

import model.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MoveGeneratorTest {

    @Test
    void lonelyHorizontalVehicleMovesOnlyRight() {
        Board b = new Board(6, 12);
        Vehicle a = new Vehicle("A", 2, 0, 2, Orientation.HORIZONTAL, false, "NONE");
        b.addVehicle(a);
        assertEquals(10, MoveGenerator.movesFor(b, a).size());
    }

    @Test
    void verticalVehicleMovesUpAndDown() {
        Board b = new Board(6, 12);
        Vehicle v = new Vehicle("V", 2, 3, 2, Orientation.VERTICAL, false, "NONE");
        b.addVehicle(v);
        assertEquals(4, MoveGenerator.movesFor(b, v).size());
    }

    @Test
    void blockedVehicleHasNoMoves() {
        Board b = new Board(1, 4);
        Vehicle a = new Vehicle("A", 0, 0, 2, Orientation.HORIZONTAL, false, "NONE");
        b.addVehicle(a);
        b.addVehicle(new Vehicle("B", 0, 2, 1, Orientation.VERTICAL, false, "NONE"));
        assertEquals(0, MoveGenerator.movesFor(b, a).size());
    }

    @Test
    void heroWithClearPathGetsExitMove() {
        Board b = new Board(6, 12);
        Vehicle h = new Vehicle("A", 2, 0, 2, Orientation.HORIZONTAL, true, "HUMAN");
        b.addVehicle(h);
        assertTrue(MoveGenerator.movesFor(b, h).stream().anyMatch(Move::isExit));
    }

    @Test
    void playerMovesExcludeOpponentHeroExit() {
        Board b = new Board(6, 12);
        b.addVehicle(new Vehicle("A", 2, 0, 2, Orientation.HORIZONTAL, true, "HUMAN"));
        b.addVehicle(new Vehicle("B", 4, 10, 2, Orientation.HORIZONTAL, true, "MACHINE"));
        List<Move> machine = MoveGenerator.allMoves(b, Player.MACHINE);
        assertTrue(machine.stream().noneMatch(m -> m.isExit() && m.getVehicleId().equals("A")));
        assertTrue(machine.stream().anyMatch(m -> m.isExit() && m.getVehicleId().equals("B")));
    }
}