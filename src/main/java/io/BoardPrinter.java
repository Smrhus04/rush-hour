package io;

import model.Board;
import model.Vehicle;

public class BoardPrinter {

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

    public static void print(Board board) {
        System.out.print(toText(board));
    }
}