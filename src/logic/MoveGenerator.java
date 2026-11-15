package logic;

import model.*;
import java.util.ArrayList;
import java.util.List;

public class MoveGenerator {

    public static List<Move> movesFor(Board board, Vehicle v) {
        List<Move> moves = new ArrayList<>();
        int dr = (v.getOrientation() == Orientation.VERTICAL) ? 1 : 0;
        int dc = (v.getOrientation() == Orientation.HORIZONTAL) ? 1 : 0;

        int r = v.getRow() + dr * v.getLength();
        int c = v.getCol() + dc * v.getLength();
        int steps = 1;
        while (board.isCellEmpty(r, c)) {
            moves.add(new Move(v.getId(), steps));
            r += dr;
            c += dc;
            steps++;
        }

        r = v.getRow() - dr;
        c = v.getCol() - dc;
        steps = 1;
        while (board.isCellEmpty(r, c)) {
            moves.add(new Move(v.getId(), -steps));
            r -= dr;
            c -= dc;
            steps++;
        }

        // حركة الخروج للـ Hero إذا طريقه مفتوح
        if (v.isHero() && GameEngine.canExit(board, v)) {
            moves.add(new Move(v.getId(), 0, true));
        }
        return moves;
    }
    public static List<Move> allMoves(Board board, Player player) {
        List<Move> all = new ArrayList<>();
        for (Vehicle v : board.getVehicles()) {
            for (Move m : movesFor(board, v)) {
                if (m.isExit() && !v.getOwner().equals(player.name())) continue;
                all.add(m);
            }
        }
        return all;
    }


}