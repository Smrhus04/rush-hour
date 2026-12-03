package io;

import model.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Builds boards from a level file, or from the hardcoded default level.
 * File format: first line "rows cols", then one vehicle per line:
 * "id row col length H|V owner" where owner is HUMAN, MACHINE or NONE.
 */
public class LevelLoader {

    /**
     * Loads a board from a text file.
     *
     * @param path path of the level file
     * @return the loaded board
     * @throws IOException if the file is missing, empty or malformed
     */
    public static Board load(String path) throws IOException {
        List<String> lines = Files.readAllLines(Path.of(path));
        if (lines.isEmpty()) throw new IOException("Empty file");

        String[] dim = lines.get(0).trim().split("\\s+");
        Board board = new Board(Integer.parseInt(dim[0]), Integer.parseInt(dim[1]));

        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) continue;
            String[] p = line.split("\\s+");
            if (p.length != 6) throw new IOException("Bad line " + (i + 1) + ": " + line);

            Orientation o = p[4].equals("H") ? Orientation.HORIZONTAL : Orientation.VERTICAL;
            boolean hero = !p[5].equals("NONE");
            Vehicle v = new Vehicle(p[0], Integer.parseInt(p[1]), Integer.parseInt(p[2]),
                    Integer.parseInt(p[3]), o, hero, p[5]);
            board.addVehicle(v);
        }
        return board;
    }

    /**
     * Builds the hardcoded default board: Hero A (human), Hero B (machine)
     * and neutral obstacle C on a 6 x 12 grid.
     *
     * @return the default board
     */
    public static Board defaultBoard() {
        Board b = new Board(6, 12);
        b.addVehicle(new Vehicle("A", 2, 0, 2, Orientation.HORIZONTAL, true, "HUMAN"));
        b.addVehicle(new Vehicle("B", 4, 10, 2, Orientation.HORIZONTAL, true, "MACHINE"));
        b.addVehicle(new Vehicle("C", 0, 5, 3, Orientation.VERTICAL, false, "NONE"));
        return b;
    }

    /**
     * Tries to load a level file and falls back to the default board if the
     * file cannot be read or is invalid.
     *
     * @param path path of the level file
     * @return the loaded board, or the default board on any failure
     */
    public static Board loadOrDefault(String path) {
        try {
            return load(path);
        } catch (Exception e) {
            System.out.println("Could not load '" + path + "' (" + e.getMessage() + "), using default board.");
            return defaultBoard();
        }
    }
}