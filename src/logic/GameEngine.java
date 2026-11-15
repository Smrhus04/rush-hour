package logic;

import model.*;

public class GameEngine {

    public static boolean isValidMove(Board board, Move move) {
        Vehicle v = findVehicle(board, move.getVehicleId());
        if (v == null) return false;

        if (move.isExit()) {
            return v.isHero() && canExit(board, v);
        }
        if (move.getSteps() == 0) return false;

        for (Move m : MoveGenerator.movesFor(board, v)) {
            if (!m.isExit() && m.getSteps() == move.getSteps()) return true;
        }
        return false;
    }

    public static void applyMove(Board board, Move move) {
        if (!isValidMove(board, move)) {
            throw new IllegalArgumentException("Illegal move: " + move);
        }
        Vehicle v = findVehicle(board, move.getVehicleId());

        if (move.isExit()) {
            board.getVehicles().remove(v);   // الـ Hero يطلع من اللوحة
            return;
        }
        if (v.getOrientation() == Orientation.HORIZONTAL) {
            v.setPosition(v.getRow(), v.getCol() + move.getSteps());
        } else {
            v.setPosition(v.getRow() + move.getSteps(), v.getCol());
        }
    }

    // اللاعب فاز إذا ما عاد Hero حقه على اللوحة
    public static boolean isWinner(Board board, Player player) {
        for (Vehicle v : board.getVehicles()) {
            if (v.isHero() && v.getOwner().equals(player.name())) {
                return false;
            }
        }
        return true;
    }

    // الإنسان يخرج من اليمين، الآلة من اليسار
    public static boolean canExit(Board board, Vehicle hero) {
        int row = hero.getRow();
        if (hero.getOwner().equals(Player.HUMAN.name())) {
            for (int c = hero.getCol() + hero.getLength(); c < board.getCols(); c++) {
                if (!board.isCellEmpty(row, c)) return false;
            }
        } else {
            for (int c = hero.getCol() - 1; c >= 0; c--) {
                if (!board.isCellEmpty(row, c)) return false;
            }
        }
        return true;
    }

    private static Vehicle findVehicle(Board board, String id) {
        for (Vehicle v : board.getVehicles()) {
            if (v.getId().equals(id)) return v;
        }
        return null;
    }
}