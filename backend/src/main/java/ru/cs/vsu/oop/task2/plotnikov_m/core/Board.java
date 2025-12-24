package ru.cs.vsu.oop.task2.plotnikov_m;

import java.util.HashMap;
import java.util.Map;

public class Board {
    private static final int BOARD_SIZE = 11;
    private Map<HexCoordinate, Piece> pieces;

    public Board() {
        this.pieces = new HashMap<>();
    }

    public Piece getPiece(HexCoordinate coord) {
        return pieces.get(coord);
    }

    public void setPiece(HexCoordinate coord, Piece piece) {
        if (piece == null) {
            pieces.remove(coord);
        } else {
            pieces.put(coord, piece);
        }
    }

    public boolean isValidCoordinate(HexCoordinate coord) {
        int q = coord.getQ();
        int r = coord.getR();
        int s = coord.getS();
        
        int absQ = Math.abs(q);
        int absR = Math.abs(r);
        int absS = Math.abs(s);
        
        return absQ <= BOARD_SIZE / 2 && absR <= BOARD_SIZE / 2 && absS <= BOARD_SIZE / 2;
    }

    public boolean isEmpty(HexCoordinate coord) {
        return !pieces.containsKey(coord);
    }

    public boolean isOccupiedByColor(HexCoordinate coord, Color color) {
        Piece piece = getPiece(coord);
        return piece != null && piece.getColor() == color;
    }

    public void movePiece(HexCoordinate from, HexCoordinate to) {
        Piece piece = getPiece(from);
        if (piece != null) {
            setPiece(from, null);
            setPiece(to, piece);
            piece.setPosition(to);
        }
    }

    public Map<HexCoordinate, Piece> getPieces() {
        return new HashMap<>(pieces);
    }
}

