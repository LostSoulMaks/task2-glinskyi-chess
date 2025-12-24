package ru.cs.vsu.oop.task2.plotnikov_m;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    private Game game;

    @BeforeEach
    void setUp() {
        game = new Game();
    }

    @Test
    void testGameInitialization() {
        assertNotNull(game.getBoard());
        assertEquals(Color.WHITE, game.getCurrentPlayer());
        assertFalse(game.isGameOver());
    }

    @Test
    void testMakeMove() {
        boolean moveMade = false;
        for (Piece piece : game.getBoard().getPieces().values()) {
            if (piece.getColor() == Color.WHITE) {
                var possibleMoves = piece.getPossibleMoves(game.getBoard());
                if (!possibleMoves.isEmpty()) {
                    boolean result = game.makeMove(piece.getPosition(), possibleMoves.get(0));
                    assertTrue(result, "Move should be valid");
                    assertEquals(Color.BLACK, game.getCurrentPlayer());
                    moveMade = true;
                    break;
                }
            }
        }
        assertTrue(moveMade, "Should be able to make at least one move");
    }

    @Test
    void testInvalidMove() {
        HexCoordinate from = new HexCoordinate(0, -4);
        HexCoordinate to = new HexCoordinate(10, 10);
        
        boolean result = game.makeMove(from, to);
        assertFalse(result);
    }

    @Test
    void testWrongPlayerMove() {
        HexCoordinate from = new HexCoordinate(0, 4);
        HexCoordinate to = new HexCoordinate(0, 3);
        
        boolean result = game.makeMove(from, to);
        assertFalse(result);
    }

    @Test
    void testGameOverAfterKingCapture() {
        Game testGame = new Game();
        testGame.getBoard().setPiece(new HexCoordinate(0, -5), null);
        testGame.checkGameOverManually();
        
        assertTrue(testGame.isGameOver());
    }
}

