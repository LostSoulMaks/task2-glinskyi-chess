package ru.cs.vsu.oop.task2.plotnikov_m;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RookTest {

    private Board board;
    private Rook rook;

    @BeforeEach
    void setUp() {
        board = new Board();
        rook = new Rook(Color.WHITE, new HexCoordinate(0, 0));
        board.setPiece(new HexCoordinate(0, 0), rook);
    }

    @Test
    void testPossibleMoves() {
        var moves = rook.getPossibleMoves(board);
        assertTrue(moves.size() > 0);
    }

    @Test
    void testMovesInStraightLines() {
        var moves = rook.getPossibleMoves(board);
        assertTrue(moves.contains(new HexCoordinate(1, 0)));
        assertTrue(moves.contains(new HexCoordinate(0, -1)));
    }
}

