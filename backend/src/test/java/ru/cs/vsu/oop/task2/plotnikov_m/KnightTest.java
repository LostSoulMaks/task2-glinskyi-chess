package ru.cs.vsu.oop.task2.plotnikov_m;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class KnightTest {

    private Board board;
    private Knight knight;

    @BeforeEach
    void setUp() {
        board = new Board();
        knight = new Knight(Color.WHITE, new HexCoordinate(0, 0));
        board.setPiece(new HexCoordinate(0, 0), knight);
    }

    @Test
    void testPossibleMoves() {
        var moves = knight.getPossibleMoves(board);
        assertEquals(6, moves.size());
    }

    @Test
    void testCanJumpOverPieces() {
        board.setPiece(new HexCoordinate(1, 0), new Pawn(Color.WHITE, new HexCoordinate(1, 0)));
        var moves = knight.getPossibleMoves(board);
        assertEquals(6, moves.size());
    }
}

