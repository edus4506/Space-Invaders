package com.t04g06.spaceinvaders.controller;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.model.Levels.LevelOneSpace;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BulletControllerTest {

    private BulletController bulletController;
    private Ship ship;
    private Position shipPosition;
    private TextGraphics graphics;
    private LevelOneSpace space;

    @BeforeEach
    void setUp() {
        space = mock(LevelOneSpace.class);
        when(space.getBullets()).thenReturn(new ArrayList<>());

        bulletController = new BulletController(space);

        ship = mock(Ship.class);
        shipPosition = mock(Position.class);
        when(ship.getPosition()).thenReturn(shipPosition);

        graphics = mock(TextGraphics.class);
    }

    @Test
    void shoot_addsBulletToSpace() {
        when(shipPosition.x()).thenReturn(5);
        when(shipPosition.y()).thenReturn(10);

        bulletController.shoot(ship);

        assertEquals(1, space.getBullets().size());
        Bullet b = space.getBullets().get(0);

        assertEquals(7, b.getPosition().x());
        assertEquals(8, b.getPosition().y());
    }

    @Test
    void update_movesBulletsUp() {
        when(shipPosition.x()).thenReturn(5);
        when(shipPosition.y()).thenReturn(10);

        bulletController.shoot(ship);
        Bullet b = space.getBullets().get(0);

        bulletController.update(graphics);

        assertEquals(7, b.getPosition().x());
        assertEquals(7, b.getPosition().y());
    }

    @Test
    void update_drawsBullets() {
        when(shipPosition.x()).thenReturn(5);
        when(shipPosition.y()).thenReturn(10);

        bulletController.shoot(ship);

        bulletController.update(graphics);

        verify(graphics, atLeastOnce()).putString(anyInt(), anyInt(), anyString());
    }
}
