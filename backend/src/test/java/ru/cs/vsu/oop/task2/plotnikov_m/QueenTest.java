package ru.cs.vsu.oop.task2.plotnikov_m;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QueenTest {

    private Board board;
    private Queen queen;

    @BeforeEach
    void setUp() {
        board = new Board();
        queen = new Queen(Color.WHITE, new HexCoordinate(0, 0));
        board.setPiece(new HexCoordinate(0, 0), queen);
    }

    @Test
    void testPossibleMoves() {
        var moves = queen.getPossibleMoves(board);
        assertTrue(moves.size() > 0);
    }

    @Test
    void testBlockedByOwnPiece() {
        board.setPiece(new HexCoordinate(1, 0), new Pawn(Color.WHITE, new HexCoordinate(1, 0)));
        var moves = queen.getPossibleMoves(board);
        assertFalse(moves.contains(new HexCoordinate(1, 0)));
    }

    @Test
    void testCanCapture() {
        board.setPiece(new HexCoordinate(2, 0), new Pawn(Color.BLACK, new HexCoordinate(2, 0)));
        var moves = queen.getPossibleMoves(board);
        assertTrue(moves.contains(new HexCoordinate(2, 0)));
    }
}

