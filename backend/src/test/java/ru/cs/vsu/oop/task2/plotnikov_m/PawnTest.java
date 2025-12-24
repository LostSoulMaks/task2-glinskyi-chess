package ru.cs.vsu.oop.task2.plotnikov_m;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PawnTest {

    private Board board;
    private Pawn whitePawn;
    private Pawn blackPawn;

    @BeforeEach
    void setUp() {
        board = new Board();
        whitePawn = new Pawn(Color.WHITE, new HexCoordinate(0, 0));
        blackPawn = new Pawn(Color.BLACK, new HexCoordinate(0, 1));
        board.setPiece(new HexCoordinate(0, 0), whitePawn);
        board.setPiece(new HexCoordinate(0, 1), blackPawn);
    }

    @Test
    void testWhitePawnMoves() {
        var moves = whitePawn.getPossibleMoves(board);
        assertTrue(moves.size() > 0);
    }

    @Test
    void testPawnCannotMoveBackward() {
        var moves = whitePawn.getPossibleMoves(board);
        assertFalse(moves.contains(new HexCoordinate(0, 1)));
    }

    @Test
    void testPawnCanCapture() {
        board.setPiece(new HexCoordinate(1, 0), new Pawn(Color.BLACK, new HexCoordinate(1, 0)));
        var moves = whitePawn.getPossibleMoves(board);
        assertTrue(moves.contains(new HexCoordinate(1, 0)));
    }
}

