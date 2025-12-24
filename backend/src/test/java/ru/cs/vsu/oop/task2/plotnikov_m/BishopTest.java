package ru.cs.vsu.oop.task2.plotnikov_m;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BishopTest {

    private Board board;
    private Bishop bishop;

    @BeforeEach
    void setUp() {
        board = new Board();
        bishop = new Bishop(Color.WHITE, new HexCoordinate(0, 0));
        board.setPiece(new HexCoordinate(0, 0), bishop);
    }

    @Test
    void testPossibleMoves() {
        var moves = bishop.getPossibleMoves(board);
        assertTrue(moves.size() > 0);
    }

    @Test
    void testMovesDiagonally() {
        var moves = bishop.getPossibleMoves(board);
        assertTrue(moves.contains(new HexCoordinate(1, -1)));
    }
}

