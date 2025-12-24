package ru.cs.vsu.oop.task2.plotnikov_m;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BoardTest {

    private Board board;

    @BeforeEach
    void setUp() {
        board = new Board();
    }

    @Test
    void testIsValidCoordinate() {
        assertTrue(board.isValidCoordinate(new HexCoordinate(0, 0)));
        assertTrue(board.isValidCoordinate(new HexCoordinate(5, -5)));
        assertFalse(board.isValidCoordinate(new HexCoordinate(10, 10)));
    }

    @Test
    void testSetAndGetPiece() {
        HexCoordinate coord = new HexCoordinate(0, 0);
        Piece king = new King(Color.WHITE, coord);
        
        board.setPiece(coord, king);
        assertEquals(king, board.getPiece(coord));
    }

    @Test
    void testIsEmpty() {
        HexCoordinate coord = new HexCoordinate(0, 0);
        assertTrue(board.isEmpty(coord));
        
        board.setPiece(coord, new King(Color.WHITE, coord));
        assertFalse(board.isEmpty(coord));
    }

    @Test
    void testIsOccupiedByColor() {
        HexCoordinate coord = new HexCoordinate(0, 0);
        board.setPiece(coord, new King(Color.WHITE, coord));
        
        assertTrue(board.isOccupiedByColor(coord, Color.WHITE));
        assertFalse(board.isOccupiedByColor(coord, Color.BLACK));
    }

    @Test
    void testMovePiece() {
        HexCoordinate from = new HexCoordinate(0, 0);
        HexCoordinate to = new HexCoordinate(1, 0);
        Piece king = new King(Color.WHITE, from);
        
        board.setPiece(from, king);
        board.movePiece(from, to);
        
        assertNull(board.getPiece(from));
        assertEquals(king, board.getPiece(to));
        assertEquals(to, king.getPosition());
    }
}

