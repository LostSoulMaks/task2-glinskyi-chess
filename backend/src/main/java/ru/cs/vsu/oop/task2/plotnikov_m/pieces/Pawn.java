package ru.cs.vsu.oop.task2.plotnikov_m;

import java.util.ArrayList;
import java.util.List;

public class Pawn extends Piece {
    private static final HexCoordinate[] FORWARD_DIRECTIONS_WHITE = {
        new HexCoordinate(0, 1),
        new HexCoordinate(-1, 1)
    };
    
    private static final HexCoordinate[] FORWARD_DIRECTIONS_BLACK = {
        new HexCoordinate(0, -1),
        new HexCoordinate(1, -1)
    };
    
    private static final HexCoordinate[] CAPTURE_DIRECTIONS_WHITE = {
        new HexCoordinate(1, 0),
        new HexCoordinate(-1, 1)
    };
    
    private static final HexCoordinate[] CAPTURE_DIRECTIONS_BLACK = {
        new HexCoordinate(-1, 0),
        new HexCoordinate(1, -1)
    };

    public Pawn(Color color, HexCoordinate position) {
        super(color, position);
    }

    @Override
    public List<HexCoordinate> getPossibleMoves(Board board) {
        List<HexCoordinate> moves = new ArrayList<>();
        
        HexCoordinate[] forwardDirs = color == Color.WHITE ? FORWARD_DIRECTIONS_WHITE : FORWARD_DIRECTIONS_BLACK;
        HexCoordinate[] captureDirs = color == Color.WHITE ? CAPTURE_DIRECTIONS_WHITE : CAPTURE_DIRECTIONS_BLACK;
        
        for (HexCoordinate dir : forwardDirs) {
            HexCoordinate newPos = position.add(dir);
            if (board.isValidCoordinate(newPos) && board.isEmpty(newPos)) {
                moves.add(newPos);
            }
        }
        
        for (HexCoordinate dir : captureDirs) {
            HexCoordinate newPos = position.add(dir);
            if (board.isValidCoordinate(newPos)) {
                Piece target = board.getPiece(newPos);
                if (target != null && target.getColor() != this.color) {
                    moves.add(newPos);
                }
            }
        }
        
        return moves;
    }

    @Override
    public String getSymbol() {
        return color == Color.WHITE ? "P" : "p";
    }
}

