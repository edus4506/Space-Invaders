package com.t04g06.spaceinvaders.model;

import com.t04g06.spaceinvaders.model.Levels.LevelOneSpace;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SpaceTest {

    @Test
    public void testConstructor() {
        LevelOneSpace space = new LevelOneSpace(150, 50);

        assertNotNull(space.getShip());
        assertNotNull(space.getEnemies());
        assertEquals(7, space.getEnemies().size());
    }

    @Test
    public void testSpaceBounds() {
        LevelOneSpace space = new LevelOneSpace(150, 50);

        assertEquals(0, space.getMinX());
        assertEquals(145, space.getMaxX());
    }
}