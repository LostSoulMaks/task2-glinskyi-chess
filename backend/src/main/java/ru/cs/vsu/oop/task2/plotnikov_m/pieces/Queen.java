package ru.cs.vsu.oop.task2.plotnikov_m;

import java.util.ArrayList;
import java.util.List;

public class Queen extends Piece {
    private static final HexCoordinate[] DIRECTIONS = {
        new HexCoordinate(1, 0),
        new HexCoordinate(1, -1),
        new HexCoordinate(0, -1),
        new HexCoordinate(-1, 0),
        new HexCoordinate(-1, 1),
        new HexCoordinate(0, 1)
    };

    public Queen(Color color, HexCoordinate position) {
        super(color, position);
    }

    @Override
    public List<HexCoordinate> getPossibleMoves(Board board) {
        List<HexCoordinate> moves = new ArrayList<>();
        
        for (HexCoordinate dir : DIRECTIONS) {
            HexCoordinate current = position.add(dir);
            while (board.isValidCoordinate(current)) {
                Piece target = board.getPiece(current);
                if (target == null) {
                    moves.add(new HexCoordinate(current.getQ(), current.getR()));
                } else {
                    if (target.getColor() != this.color) {
                        moves.add(new HexCoordinate(current.getQ(), current.getR()));
                    }
                    break;
                }
                current = current.add(dir);
            }
        }
        
        return moves;
    }

    @Override
    public String getSymbol() {
        return color == Color.WHITE ? "Q" : "q";
    }
}

