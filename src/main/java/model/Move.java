package model;

public class Move {
    private final String vehicleId;
    private final int steps;
    private final boolean exit;

    public Move(String vehicleId, int steps) {
        this(vehicleId, steps, false);
    }

    public Move(String vehicleId, int steps, boolean exit) {
        this.vehicleId = vehicleId;
        this.steps = steps;
        this.exit = exit;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public int getSteps() {
        return steps;
    }

    public boolean isExit() {
        return exit;
    }

    @Override
    public String toString() {
        return exit ? vehicleId + " EXIT" : vehicleId + " " + steps;
    }
}