package ru.cs.vsu.oop.task2.plotnikov_m;

import java.util.ArrayList;
import java.util.List;

public class Knight extends Piece {
    private static final HexCoordinate[] MOVES = {
        new HexCoordinate(2, -1),
        new HexCoordinate(1, -2),
        new HexCoordinate(-1, -1),
        new HexCoordinate(-2, 1),
        new HexCoordinate(-1, 2),
        new HexCoordinate(1, 1)
    };

    public Knight(Color color, HexCoordinate position) {
        super(color, position);
    }

    @Override
    public List<HexCoordinate> getPossibleMoves(Board board) {
        List<HexCoordinate> moves = new ArrayList<>();
        
        for (HexCoordinate move : MOVES) {
            HexCoordinate newPos = position.add(move);
            if (board.isValidCoordinate(newPos)) {
                Piece target = board.getPiece(newPos);
                if (target == null || target.getColor() != this.color) {
                    moves.add(newPos);
                }
            }
        }
        
        return moves;
    }

    @Override
    public String getSymbol() {
        return color == Color.WHITE ? "N" : "n";
    }
}

