package ru.cs.vsu.oop.task2.plotnikov_m;

import java.util.ArrayList;
import java.util.List;

public class King extends Piece {
    private static final HexCoordinate[] DIRECTIONS = {
        new HexCoordinate(1, 0),
        new HexCoordinate(1, -1),
        new HexCoordinate(0, -1),
        new HexCoordinate(-1, 0),
        new HexCoordinate(-1, 1),
        new HexCoordinate(0, 1)
    };

    public King(Color color, HexCoordinate position) {
        super(color, position);
    }

    @Override
    public List<HexCoordinate> getPossibleMoves(Board board) {
        List<HexCoordinate> moves = new ArrayList<>();
        
        for (HexCoordinate dir : DIRECTIONS) {
            HexCoordinate newPos = position.add(dir);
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
        return color == Color.WHITE ? "K" : "k";
    }
}

