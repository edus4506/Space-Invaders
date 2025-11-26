package com.t04g06.spaceinvaders.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class SpaceTest {

    @Test
    public void testConstructor() {
        Space space = new Space(150, 50);
        Ship ship = space.getShip();
        Enemy enemy = space.getEnemy();
        assertNotNull(ship, "Ship should not be null");
        assertNotNull(enemy, "Enemy should not be null");
    }

    @Test
    public void testSpaceBounds(){
        Space space = new Space(150, 50);
        assertEquals(0, space.getMinX());
        assertEquals(40, space.getMinY());
        assertEquals(145, space.getMaxX());
        assertEquals(46, space.getMaxY());
    }
}