package ru.cs.vsu.oop.task2.plotnikov_m;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class KingTest {

    private Board board;
    private King king;

    @BeforeEach
    void setUp() {
        board = new Board();
        king = new King(Color.WHITE, new HexCoordinate(0, 0));
        board.setPiece(new HexCoordinate(0, 0), king);
    }

    @Test
    void testPossibleMoves() {
        var moves = king.getPossibleMoves(board);
        assertEquals(6, moves.size());
    }

    @Test
    void testBlockedMove() {
        board.setPiece(new HexCoordinate(1, 0), new Pawn(Color.WHITE, new HexCoordinate(1, 0)));
        var moves = king.getPossibleMoves(board);
        assertEquals(5, moves.size());
    }

    @Test
    void testCaptureMove() {
        board.setPiece(new HexCoordinate(1, 0), new Pawn(Color.BLACK, new HexCoordinate(1, 0)));
        var moves = king.getPossibleMoves(board);
        assertTrue(moves.contains(new HexCoordinate(1, 0)));
    }
}

