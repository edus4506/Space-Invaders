package com.t04g06.spaceinvaders.controller;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.model.Bullet;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.Ship;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BulletControllerTest {

    private BulletController bulletController;
    private Ship ship;
    private Position shipPosition;
    private TextGraphics graphics;

    @BeforeEach
    void setUp() {
        bulletController = new BulletController();
        ship = mock(Ship.class);
        shipPosition = mock(Position.class);
        when(ship.getPosition()).thenReturn(shipPosition);
        graphics = mock(TextGraphics.class);
    }

    @Test
    void shoot_createsBulletWhenNoneExists() {
        when(shipPosition.getX()).thenReturn(5);
        when(shipPosition.getY()).thenReturn(10);

        bulletController.shoot(ship);

        Bullet bullet = bulletController.getCurrentBullet();
        assertNotNull(bullet);
        assertTrue(bullet.isActive());
        assertEquals(7, bullet.getPosition().getX());
        assertEquals(8, bullet.getPosition().getY());
    }

    @Test
    void shoot_doesNotCreateNewBulletWhenActive() {
        when(shipPosition.getX()).thenReturn(5);
        when(shipPosition.getY()).thenReturn(10);

        bulletController.shoot(ship);
        Bullet firstBullet = bulletController.getCurrentBullet();

        bulletController.shoot(ship);
        Bullet secondBullet = bulletController.getCurrentBullet();

        assertSame(firstBullet, secondBullet);
    }

    @Test
    void update_movesBulletUpAndDraws() {
        when(ship.getPosition()).thenReturn(shipPosition);
        when(shipPosition.getX()).thenReturn(5);
        when(shipPosition.getY()).thenReturn(10);

        bulletController.shoot(ship);

        bulletController.update(graphics);

        Bullet bullet = bulletController.getCurrentBullet();
        assertEquals(7, bullet.getPosition().getY());

        bullet.draw(graphics);
        verify(graphics, atLeastOnce()).setForegroundColor(any());
        verify(graphics, atLeast(3)).putString(anyInt(), anyInt(), anyString());
    }

}
