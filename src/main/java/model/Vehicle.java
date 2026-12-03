package model;

/**
 * A vehicle on the board: a 1-dimensional block of a fixed length that can
 * only slide along its fixed orientation. A vehicle may be a Hero Car
 * (owned by a player) or a neutral obstacle.
 */
public class Vehicle {
    private final String id;
    private int row;
    private int col;
    private final int length;
    private final Orientation orientation;
    private final boolean hero;
    private final String owner;

    /**
     * Creates a vehicle.
     *
     * @param id          unique identifier of the vehicle on its board
     * @param row         row of the vehicle's first cell (0-based)
     * @param col         column of the vehicle's first cell (0-based)
     * @param length      number of cells the vehicle covers
     * @param orientation fixed direction of the vehicle
     * @param hero        true if this is a player's Hero Car
     * @param owner       name of the owning player ("HUMAN", "MACHINE") or "NONE"
     */
    public Vehicle(String id, int row, int col, int length, Orientation orientation, boolean hero, String owner) {
        this.id = id;
        this.row = row;
        this.col = col;
        this.length = length;
        this.orientation = orientation;
        this.hero = hero;
        this.owner = owner;
    }

    /** @return the unique id of this vehicle */
    public String getId() { return id; }

    /** @return the row of the vehicle's first cell */
    public int getRow() { return row; }

    /** @return the column of the vehicle's first cell */
    public int getCol() { return col; }

    /** @return the number of cells this vehicle covers */
    public int getLength() { return length; }

    /** @return the fixed orientation of this vehicle */
    public Orientation getOrientation() { return orientation; }

    /** @return true if this vehicle is a Hero Car */
    public boolean isHero() { return hero; }

    /** @return the owner's name, or "NONE" for a neutral obstacle */
    public String getOwner() { return owner; }

    /**
     * Moves the vehicle's first cell to a new position.
     * Validation is the caller's responsibility (see GameEngine).
     *
     * @param row the new row of the first cell
     * @param col the new column of the first cell
     */
    public void setPosition(int row, int col) {
        this.row = row;
        this.col = col;
    }
}