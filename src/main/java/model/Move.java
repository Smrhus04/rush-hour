package model;

/**
 * A single move: slide one vehicle along its axis by a number of cells,
 * or take a Hero Car out of the board through its exit.
 */
public class Move {
    private final String vehicleId;
    private final int steps;
    private final boolean exit;

    /**
     * Creates a normal sliding move.
     *
     * @param vehicleId id of the vehicle to move
     * @param steps     cells to slide; positive = right/down, negative = left/up
     */
    public Move(String vehicleId, int steps) {
        this(vehicleId, steps, false);
    }

    /**
     * Creates a move that may be an exit move.
     *
     * @param vehicleId id of the vehicle to move
     * @param steps     cells to slide (ignored for exit moves)
     * @param exit      true if the vehicle leaves the board
     */
    public Move(String vehicleId, int steps, boolean exit) {
        this.vehicleId = vehicleId;
        this.steps = steps;
        this.exit = exit;
    }

    /** @return the id of the vehicle this move applies to */
    public String getVehicleId() { return vehicleId; }

    /** @return the number of cells to slide (signed) */
    public int getSteps() { return steps; }

    /** @return true if this move takes a Hero Car out of the board */
    public boolean isExit() { return exit; }

    /** @return a readable form such as "A 3" or "A EXIT" */
    @Override
    public String toString() {
        return exit ? vehicleId + " EXIT" : vehicleId + " " + steps;
    }
}