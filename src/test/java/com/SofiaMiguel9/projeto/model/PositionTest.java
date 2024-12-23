package com.SofiaMiguel9.projeto.model;

import static org.junit.jupiter.api.Assertions.*;

import com.SofiaMiguel9.projeto.model.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PositionTest {

    private Position position;

    @BeforeEach
    void setUp() {
        position = new Position(5, 10); // Initialize Position with x=5, y=10 before each test
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals(5, position.getX(), "X coordinate should be 5");
        assertEquals(10, position.getY(), "Y coordinate should be 10");
    }

    @Test
    void testGetLeft() {
        Position left = position.getLeft();
        assertEquals(4, left.getX(), "Left position should have x = 4");
        assertEquals(10, left.getY(), "Left position should have the same y coordinate");
    }

    @Test
    void testGetRight() {
        Position right = position.getRight();
        assertEquals(6, right.getX(), "Right position should have x = 6");
        assertEquals(10, right.getY(), "Right position should have the same y coordinate");
    }

    @Test
    void testGetDown() {
        Position down = position.getDown();
        assertEquals(5, down.getX(), "Down position should have the same x coordinate");
        assertEquals(11, down.getY(), "Down position should have y = 11");
    }

    @Test
    void testEqualsAndHashCode() {
        Position position1 = new Position(5, 10);
        Position position2 = new Position(5, 10);
        Position position3 = new Position(6, 10);

        // Test equality
        assertTrue(position1.equals(position2), "Positions with same x and y should be equal");
        assertFalse(position1.equals(position3), "Positions with different x or y should not be equal");

        // Test hashCode
        assertEquals(position1.hashCode(), position2.hashCode(), "Positions with same x and y should have same hash code");
        assertNotEquals(position1.hashCode(), position3.hashCode(), "Positions with different x or y should have different hash codes");
    }
}
