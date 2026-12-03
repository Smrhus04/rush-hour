package io;

import model.Board;
import model.Vehicle;

/** Prints a board as text, one character per cell. */
public class BoardPrinter {

    /**
     * Renders the board as text: the first letter of a vehicle's id for an
     * occupied cell and a dot for an empty one.
     *
     * @param board the board to render
     * @return the text picture, one line per row
     */
    public static String toText(Board board) {
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < board.getRows(); r++) {
            for (int c = 0; c < board.getCols(); c++) {
                Vehicle v = board.getVehicleAt(r, c);
                sb.append(v == null ? '.' : v.getId().charAt(0)).append(' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    /**
     * Prints the board to standard output.
     *
     * @param board the board to print
     */
    public static void print(Board board) {
        System.out.print(toText(board));
    }
}