package io;

import model.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class LevelLoaderTest {

    @Test
    void validFileLoadsBoardAndVehicles(@TempDir Path dir) throws IOException {
        Path f = dir.resolve("level.txt");
        Files.writeString(f, "6 12\nA 2 0 2 H HUMAN\nC 0 5 3 V NONE\n");
        Board b = LevelLoader.load(f.toString());
        assertEquals(6, b.getRows());
        assertEquals(12, b.getCols());
        assertEquals(2, b.getVehicles().size());
        assertTrue(b.getVehicles().get(0).isHero());
    }

    @Test
    void missingFileFallsBackToDefault() {
        Board b = LevelLoader.loadOrDefault("does-not-exist.txt");
        assertEquals(LevelLoader.defaultBoard().getVehicles().size(), b.getVehicles().size());
    }

    @Test
    void corruptFileFallsBackToDefault(@TempDir Path dir) throws IOException {
        Path f = dir.resolve("bad.txt");
        Files.writeString(f, "6 12\nA 2 zero 2 H HUMAN\n");
        Board b = LevelLoader.loadOrDefault(f.toString());
        assertEquals(6, b.getRows());
        assertEquals(LevelLoader.defaultBoard().getVehicles().size(), b.getVehicles().size());
    }

    @Test
    void emptyFileFallsBackToDefault(@TempDir Path dir) throws IOException {
        Path f = dir.resolve("empty.txt");
        Files.writeString(f, "");
        assertEquals(12, LevelLoader.loadOrDefault(f.toString()).getCols());
    }
}