package ru.cs.vsu.oop.task2.plotnikov_m;

import java.util.List;

public class Game {
    private Board board;
    private Color currentPlayer;
    private boolean gameOver;

    public Game() {
        this.board = new Board();
        this.currentPlayer = Color.WHITE;
        this.gameOver = false;
        initializeBoard();
    }

    private void initializeBoard() {
        for (int r = -5; r <= 5; r++) {
            int qStart = Math.max(-5, -r - 5);
            int qEnd = Math.min(5, -r + 5);
            
            for (int q = qStart; q <= qEnd; q++) {
                HexCoordinate coord = new HexCoordinate(q, r);
                
                if (r == 5) {
                    if (q == 0) board.setPiece(coord, new King(Color.BLACK, coord));
                    else if (q == -1 || q == 1) board.setPiece(coord, new Queen(Color.BLACK, coord));
                    else if (q == -2 || q == 2) board.setPiece(coord, new Rook(Color.BLACK, coord));
                    else if (q == -3 || q == 3) board.setPiece(coord, new Bishop(Color.BLACK, coord));
                    else if (q == -4 || q == 4) board.setPiece(coord, new Knight(Color.BLACK, coord));
                } else if (r == 4) {
                    board.setPiece(coord, new Pawn(Color.BLACK, coord));
                } else if (r == -4) {
                    board.setPiece(coord, new Pawn(Color.WHITE, coord));
                } else if (r == -5) {
                    if (q == 0) board.setPiece(coord, new King(Color.WHITE, coord));
                    else if (q == -1 || q == 1) board.setPiece(coord, new Queen(Color.WHITE, coord));
                    else if (q == -2 || q == 2) board.setPiece(coord, new Rook(Color.WHITE, coord));
                    else if (q == -3 || q == 3) board.setPiece(coord, new Bishop(Color.WHITE, coord));
                    else if (q == -4 || q == 4) board.setPiece(coord, new Knight(Color.WHITE, coord));
                }
            }
        }
    }

    public boolean makeMove(HexCoordinate from, HexCoordinate to) {
        if (gameOver) {
            return false;
        }

        Piece piece = board.getPiece(from);
        if (piece == null || piece.getColor() != currentPlayer) {
            return false;
        }

        List<HexCoordinate> possibleMoves = piece.getPossibleMoves(board);
        if (!possibleMoves.contains(to)) {
            return false;
        }

        board.movePiece(from, to);
        currentPlayer = (currentPlayer == Color.WHITE) ? Color.BLACK : Color.WHITE;
        
        checkGameOver();
        
        return true;
    }

    private void checkGameOver() {
        boolean whiteKingExists = false;
        boolean blackKingExists = false;

        for (Piece piece : board.getPieces().values()) {
            if (piece instanceof King) {
                if (piece.getColor() == Color.WHITE) {
                    whiteKingExists = true;
                } else {
                    blackKingExists = true;
                }
            }
        }

        if (!whiteKingExists || !blackKingExists) {
            gameOver = true;
        }
    }

    public boolean isInCheck(Color color) {
        HexCoordinate kingPos = findKing(color);
        if (kingPos == null) {
            return false;
        }

        Color opponentColor = (color == Color.WHITE) ? Color.BLACK : Color.WHITE;
        
        for (Piece piece : board.getPieces().values()) {
            if (piece.getColor() == opponentColor) {
                List<HexCoordinate> moves = piece.getPossibleMoves(board);
                if (moves.contains(kingPos)) {
                    return true;
                }
            }
        }

        return false;
    }

    private HexCoordinate findKing(Color color) {
        for (Piece piece : board.getPieces().values()) {
            if (piece instanceof King && piece.getColor() == color) {
                return piece.getPosition();
            }
        }
        return null;
    }

    public Board getBoard() {
        return board;
    }

    public void checkGameOverManually() {
        checkGameOver();
    }

    public Color getCurrentPlayer() {
        return currentPlayer;
    }

    public boolean isGameOver() {
        return gameOver;
    }
}

