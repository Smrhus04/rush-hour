package db;

import model.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

class BoardRepositoryTest {

    private Board board() {
        Board b = new Board(6, 12);
        b.addVehicle(new Vehicle("A", 2, 0, 2, Orientation.HORIZONTAL, true, "HUMAN"));
        b.addVehicle(new Vehicle("C", 0, 5, 3, Orientation.VERTICAL, false, "NONE"));
        return b;
    }

    @Test
    void saveThenLoadReturnsSameBoard(@TempDir Path dir) throws SQLException {
        BoardRepository repo = new BoardRepository(dir.resolve("t.db").toString());
        repo.save("one", board());
        Board loaded = repo.load("one");
        assertEquals(6, loaded.getRows());
        assertEquals(12, loaded.getCols());
        assertEquals(2, loaded.getVehicles().size());
        Vehicle c = loaded.getVehicleAt(1, 5);
        assertEquals("C", c.getId());
        assertEquals(Orientation.VERTICAL, c.getOrientation());
    }

    @Test
    void savingSameNameReplacesOldBoard(@TempDir Path dir) throws SQLException {
        BoardRepository repo = new BoardRepository(dir.resolve("t.db").toString());
        repo.save("one", board());
        Board smaller = new Board(4, 4);
        repo.save("one", smaller);
        assertEquals(4, repo.load("one").getRows());
        assertEquals(1, repo.list().size());
    }

    @Test
    void loadingUnknownNameThrows(@TempDir Path dir) {
        BoardRepository repo = new BoardRepository(dir.resolve("t.db").toString());
        assertThrows(IllegalArgumentException.class, () -> repo.load("nope"));
    }

    @Test
    void listReturnsSavedNames(@TempDir Path dir) throws SQLException {
        BoardRepository repo = new BoardRepository(dir.resolve("t.db").toString());
        repo.save("b", board());
        repo.save("a", board());
        assertEquals(java.util.List.of("a", "b"), repo.list());
    }
}