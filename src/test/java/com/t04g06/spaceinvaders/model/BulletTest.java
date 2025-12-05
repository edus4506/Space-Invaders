package com.t04g06.spaceinvaders.model;

import com.googlecode.lanterna.graphics.TextGraphics;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BulletTest {

    private Bullet bullet;
    private TextGraphics graphics;

    @BeforeEach
    void setUp() {
        bullet = new Bullet(5, 5);
        graphics = mock(TextGraphics.class);
    }

    @Test
    void bulletIsActiveUponCreation() {
        assertTrue(bullet.isActive());
        assertEquals(5, bullet.getPosition().getX());
        assertEquals(5, bullet.getPosition().getY());
    }

    @Test
    void moveUpDecreasesY() {
        bullet.moveUp();
        assertEquals(4, bullet.getPosition().getY());
        assertEquals(5, bullet.getPosition().getX());
        assertTrue(bullet.isActive());
    }

    @Test
    void moveUpDeactivatesBulletWhenYBelowZero() {
        Bullet topBullet = new Bullet(3, 0);
        topBullet.moveUp();
        assertFalse(topBullet.isActive());
        assertEquals(0, topBullet.getPosition().getY() - 1 < 0 ? 0 : topBullet.getPosition().getY());
    }

    @Test
    void drawInvokesGraphicsMethodsWhenActive() {
        bullet.draw(graphics);
        verify(graphics, times(1)).setForegroundColor(any());
        verify(graphics, times(3)).putString(anyInt(), anyInt(), anyString());
    }

    @Test
    void drawDoesNothingWhenInactive() {
        Bullet inactiveBullet = new Bullet(2, 0);
        inactiveBullet.moveUp();
        inactiveBullet.draw(graphics);
        verify(graphics, never()).putString(anyInt(), anyInt(), anyString());
        verify(graphics, never()).setForegroundColor(any());
    }
}
