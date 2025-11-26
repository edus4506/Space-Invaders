package com.t04g06.spaceinvaders.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class PositionTest {

    @Test
    public void testConstructorAndGetter() {
        Position pos = new Position(3, 6);
        assertEquals(3, pos.getX());
    }

    @Test
    public void testEquals() {
        Position pos1 = new Position(3, 6);
        Position pos2 = new Position(3, 6);
        assertEquals(pos1, pos2);
    }

    @Test
    public void testNotEquals() {
        Position pos1 = new Position(3, 6);
        Position pos2 = new Position(3, 7);
        assertNotEquals(pos1, pos2);
    }
}
