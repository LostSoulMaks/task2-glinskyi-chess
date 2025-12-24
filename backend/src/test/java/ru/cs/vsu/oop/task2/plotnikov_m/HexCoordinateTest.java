package ru.cs.vsu.oop.task2.plotnikov_m;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HexCoordinateTest {

    @Test
    void testCreation() {
        HexCoordinate coord = new HexCoordinate(1, 2);
        assertEquals(1, coord.getQ());
        assertEquals(2, coord.getR());
        assertEquals(-3, coord.getS());
    }

    @Test
    void testAdd() {
        HexCoordinate a = new HexCoordinate(1, 2);
        HexCoordinate b = new HexCoordinate(3, 4);
        HexCoordinate result = a.add(b);
        
        assertEquals(4, result.getQ());
        assertEquals(6, result.getR());
    }

    @Test
    void testSubtract() {
        HexCoordinate a = new HexCoordinate(5, 3);
        HexCoordinate b = new HexCoordinate(2, 1);
        HexCoordinate result = a.subtract(b);
        
        assertEquals(3, result.getQ());
        assertEquals(2, result.getR());
    }

    @Test
    void testDistance() {
        HexCoordinate a = new HexCoordinate(0, 0);
        HexCoordinate b = new HexCoordinate(3, 2);
        
        assertEquals(5, a.distance(b));
    }

    @Test
    void testEquals() {
        HexCoordinate a = new HexCoordinate(1, 2);
        HexCoordinate b = new HexCoordinate(1, 2);
        HexCoordinate c = new HexCoordinate(2, 1);
        
        assertEquals(a, b);
        assertNotEquals(a, c);
    }
}

