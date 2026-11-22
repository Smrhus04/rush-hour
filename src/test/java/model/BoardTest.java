package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {

    private Board board() {
        Board b = new Board(6, 12);
        b.addVehicle(new Vehicle("A", 2, 0, 2, Orientation.HORIZONTAL, true, "HUMAN"));
        b.addVehicle(new Vehicle("C", 0, 5, 3, Orientation.VERTICAL, false, "NONE"));
        return b;
    }

    @Test
    void occupiedCellsAreNotEmpty() {
        Board b = board();
        assertFalse(b.isCellEmpty(2, 0));
        assertFalse(b.isCellEmpty(2, 1));
        assertFalse(b.isCellEmpty(1, 5));
    }

    @Test
    void freeCellsAreEmpty() {
        assertTrue(board().isCellEmpty(2, 2));
    }

    @Test
    void outsideCellsAreNotEmpty() {
        Board b = board();
        assertFalse(b.isCellEmpty(-1, 0));
        assertFalse(b.isCellEmpty(0, 12));
        assertFalse(b.isCellEmpty(6, 0));
    }

    @Test
    void getVehicleAtReturnsRightVehicle() {
        assertEquals("C", board().getVehicleAt(2, 5).getId());
        assertNull(board().getVehicleAt(5, 11));
    }

    @Test
    void removeVehicleFreesItsCells() {
        Board b = board();
        b.removeVehicle("C");
        assertTrue(b.isCellEmpty(0, 5));
    }
}