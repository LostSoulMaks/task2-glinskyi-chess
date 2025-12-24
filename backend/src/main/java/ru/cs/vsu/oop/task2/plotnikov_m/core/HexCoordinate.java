package ru.cs.vsu.oop.task2.plotnikov_m;

import java.util.Objects;

public class HexCoordinate {
    private final int q;
    private final int r;
    private final int s;

    public HexCoordinate(int q, int r) {
        this.q = q;
        this.r = r;
        this.s = -q - r;
    }

    public int getQ() {
        return q;
    }

    public int getR() {
        return r;
    }

    public int getS() {
        return s;
    }

    public HexCoordinate add(HexCoordinate other) {
        return new HexCoordinate(this.q + other.q, this.r + other.r);
    }

    public HexCoordinate subtract(HexCoordinate other) {
        return new HexCoordinate(this.q - other.q, this.r - other.r);
    }

    public int distance(HexCoordinate other) {
        HexCoordinate diff = this.subtract(other);
        return (Math.abs(diff.q) + Math.abs(diff.r) + Math.abs(diff.s)) / 2;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        HexCoordinate that = (HexCoordinate) o;
        return q == that.q && r == that.r;
    }

    @Override
    public int hashCode() {
        return Objects.hash(q, r);
    }

    @Override
    public String toString() {
        return "(" + q + "," + r + ")";
    }
}

