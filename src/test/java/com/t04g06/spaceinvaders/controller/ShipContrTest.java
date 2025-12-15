package com.t04g06.spaceinvaders.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.Ship;
import com.t04g06.spaceinvaders.model.Levels.LevelOneSpace;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class ShipContrTest {

    private Ship ship;
    private LevelOneSpace space;
    private ShipController controller;

    @BeforeEach
    void setUp() {
        ship = mock(Ship.class);
        space = mock(LevelOneSpace.class);
        controller = new ShipController(ship, space);
    }

    @Test
    void testMoveLeftWithinBounds() {
        Position pos = mock(Position.class);
        when(ship.getPosition()).thenReturn(pos);
        when(pos.x()).thenReturn(5);

        KeyStroke key = new KeyStroke(KeyType.ArrowLeft);
        controller.handleInput(key);

        verify(ship, times(1)).moveLeft();
    }

    @Test
    void testMoveLeftAtMinX() {
        Position pos = mock(Position.class);
        when(ship.getPosition()).thenReturn(pos);
        when(pos.x()).thenReturn(0);

        KeyStroke key = new KeyStroke(KeyType.ArrowLeft);
        controller.handleInput(key);

        verify(ship, never()).moveLeft();
    }

    @Test
    void testMoveRightWithinBounds() {
        Position pos = mock(Position.class);
        when(ship.getPosition()).thenReturn(pos);
        when(pos.x()).thenReturn(5);
        when(space.getWidth()).thenReturn(20);

        KeyStroke key = new KeyStroke(KeyType.ArrowRight);
        controller.handleInput(key);

        verify(ship, times(1)).moveRight();
    }

    @Test
    void testMoveRightAtMaxX() {
        Position pos = mock(Position.class);
        when(ship.getPosition()).thenReturn(pos);
        when(pos.x()).thenReturn(13);
        when(space.getWidth()).thenReturn(20);

        KeyStroke key = new KeyStroke(KeyType.ArrowRight);
        controller.handleInput(key);

        verify(ship, never()).moveRight();
    }
}
