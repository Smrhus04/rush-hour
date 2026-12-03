package model;

import java.util.ArrayList;
import java.util.List;

/**
 * A fixed N x M grid holding the vehicles of a Rush Hour game.
 * Rows and columns are 0-based internally.
 */
public class Board {
    private final int rows;
    private final int cols;
    private final List<Vehicle> vehicles = new ArrayList<>();

    /**
     * Creates an empty board.
     *
     * @param rows number of rows (N)
     * @param cols number of columns (M)
     */
    public Board(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
    }

    /** @return the number of rows */
    public int getRows() { return rows; }

    /** @return the number of columns */
    public int getCols() { return cols; }

    /** @return the live list of vehicles on this board */
    public List<Vehicle> getVehicles() { return vehicles; }

    /**
     * Adds a vehicle after validating it.
     *
     * @param v the vehicle to add
     * @throws IllegalArgumentException if the length is below 1, the id is
     *         already used, the vehicle leaves the board, or it overlaps
     *         another vehicle
     */
    public void addVehicle(Vehicle v) {
        if (v.getLength() < 1) {
            throw new IllegalArgumentException("Vehicle length must be at least 1");
        }
        for (Vehicle other : vehicles) {
            if (other.getId().equals(v.getId())) {
                throw new IllegalArgumentException("Duplicate vehicle id: " + v.getId());
            }
        }
        for (int i = 0; i < v.getLength(); i++) {
            int r = v.getRow() + (v.getOrientation() == Orientation.VERTICAL ? i : 0);
            int c = v.getCol() + (v.getOrientation() == Orientation.HORIZONTAL ? i : 0);
            if (!isInside(r, c)) {
                throw new IllegalArgumentException("Vehicle " + v.getId() + " is outside the board");
            }
            if (getVehicleAt(r, c) != null) {
                throw new IllegalArgumentException("Vehicle " + v.getId() + " overlaps another vehicle");
            }
        }
        vehicles.add(v);
    }

    /**
     * Checks whether a cell lies within the board boundaries.
     *
     * @param r row index
     * @param c column index
     * @return true if the cell is inside the board
     */
    public boolean isInside(int r, int c) {
        return r >= 0 && r < rows && c >= 0 && c < cols;
    }

    /**
     * Finds the vehicle covering a cell.
     *
     * @param r row index
     * @param c column index
     * @return the vehicle covering the cell, or null if it is empty
     */
    public Vehicle getVehicleAt(int r, int c) {
        for (Vehicle v : vehicles) {
            if (v.getOrientation() == Orientation.HORIZONTAL) {
                if (v.getRow() == r && c >= v.getCol() && c < v.getCol() + v.getLength()) {
                    return v;
                }
            } else {
                if (v.getCol() == c && r >= v.getRow() && r < v.getRow() + v.getLength()) {
                    return v;
                }
            }
        }
        return null;
    }

    /**
     * Checks whether a cell is inside the board and free of vehicles.
     *
     * @param r row index
     * @param c column index
     * @return true if the cell is inside the board and unoccupied
     */
    public boolean isCellEmpty(int r, int c) {
        return isInside(r, c) && getVehicleAt(r, c) == null;
    }

    /**
     * Removes the vehicle with the given id, if present.
     *
     * @param id the id of the vehicle to remove
     */
    public void removeVehicle(String id) {
        vehicles.removeIf(v -> v.getId().equals(id));
    }

    /** Removes all vehicles from the board. */
    public void clear() {
        vehicles.clear();
    }
}