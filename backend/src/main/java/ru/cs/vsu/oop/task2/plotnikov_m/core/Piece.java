package ru.cs.vsu.oop.task2.plotnikov_m;

import java.util.List;

public abstract class Piece {
    protected Color color;
    protected HexCoordinate position;

    public Piece(Color color, HexCoordinate position) {
        this.color = color;
        this.position = position;
    }

    public Color getColor() {
        return color;
    }

    public HexCoordinate getPosition() {
        return position;
    }

    public void setPosition(HexCoordinate position) {
        this.position = position;
    }

    public abstract List<HexCoordinate> getPossibleMoves(Board board);

    public abstract String getSymbol();
}

