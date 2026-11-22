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
    }@Test
    void vehicleOutsideBoardIsRejected() {
        Board b = new Board(6, 12);
        assertThrows(IllegalArgumentException.class, () ->
                b.addVehicle(new Vehicle("X", 0, 11, 3, Orientation.HORIZONTAL, false, "NONE")));
        assertThrows(IllegalArgumentException.class, () ->
                b.addVehicle(new Vehicle("Y", 5, 0, 2, Orientation.VERTICAL, false, "NONE")));
    }

    @Test
    void overlappingVehicleIsRejected() {
        Board b = board();
        assertThrows(IllegalArgumentException.class, () ->
                b.addVehicle(new Vehicle("X", 2, 1, 2, Orientation.HORIZONTAL, false, "NONE")));
    }

    @Test
    void duplicateIdIsRejected() {
        Board b = board();
        assertThrows(IllegalArgumentException.class, () ->
                b.addVehicle(new Vehicle("A", 5, 5, 2, Orientation.HORIZONTAL, false, "NONE")));
    }

    @Test
    void validVehicleIsAccepted() {
        Board b = board();
        b.addVehicle(new Vehicle("X", 4, 4, 2, Orientation.HORIZONTAL, false, "NONE"));
        assertEquals(3, b.getVehicles().size());
    }
}