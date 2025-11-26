package com.t04g06.spaceinvaders.controller;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.Ship;
import com.t04g06.spaceinvaders.model.Space;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class ShipContrTest {

    private Ship ship;
    private Space space;
    private ShipController controller;

    @BeforeEach
    void setUp() {
        ship = mock(Ship.class);
        space = mock(Space.class);
        controller = new ShipController(ship, space);
    }

    @Test
    void testMoveLeftWithinBounds() {
        Position pos = mock(Position.class);
        when(ship.getPosition()).thenReturn(pos);
        when(pos.getX()).thenReturn(5);
        when(space.getMinX()).thenReturn(0);

        KeyStroke key = new KeyStroke(KeyType.ArrowLeft);
        controller.handleInput(key);

        verify(ship, times(1)).moveLeft();
    }

    @Test
    void testMoveLeftAtMinX() {
        Position pos = mock(Position.class);
        when(ship.getPosition()).thenReturn(pos);
        when(pos.getX()).thenReturn(0);
        when(space.getMinX()).thenReturn(0);

        KeyStroke key = new KeyStroke(KeyType.ArrowLeft);
        controller.handleInput(key);

        verify(ship, never()).moveLeft();
    }

    @Test
    void testMoveRightWithinBounds() {
        Position pos = mock(Position.class);
        when(ship.getPosition()).thenReturn(pos);
        when(pos.getX()).thenReturn(5);
        when(space.getMaxX()).thenReturn(10);

        KeyStroke key = new KeyStroke(KeyType.ArrowRight);
        controller.handleInput(key);

        verify(ship, times(1)).moveRight();
    }

    @Test
    void testMoveRightAtMaxX() {
        Position pos = mock(Position.class);
        when(ship.getPosition()).thenReturn(pos);
        when(pos.getX()).thenReturn(10);
        when(space.getMaxX()).thenReturn(10);

        KeyStroke key = new KeyStroke(KeyType.ArrowRight);
        controller.handleInput(key);

        verify(ship, never()).moveRight();
    }

    @Test
    void testMoveUpWithinBounds() {
        Position pos = mock(Position.class);
        when(ship.getPosition()).thenReturn(pos);
        when(pos.getY()).thenReturn(5);
        when(space.getMinY()).thenReturn(0);

        KeyStroke key = new KeyStroke(KeyType.ArrowUp);
        controller.handleInput(key);

        verify(ship, times(1)).moveUp();
    }

    @Test
    void testMoveUpAtMinY() {
        Position pos = mock(Position.class);
        when(ship.getPosition()).thenReturn(pos);
        when(pos.getY()).thenReturn(0);
        when(space.getMinY()).thenReturn(0);

        KeyStroke key = new KeyStroke(KeyType.ArrowUp);
        controller.handleInput(key);

        verify(ship, never()).moveUp();
    }

    @Test
    void testMoveDownWithinBounds() {
        Position pos = mock(Position.class);
        when(ship.getPosition()).thenReturn(pos);
        when(pos.getY()).thenReturn(5);
        when(space.getMaxY()).thenReturn(10);

        KeyStroke key = new KeyStroke(KeyType.ArrowDown);
        controller.handleInput(key);

        verify(ship, times(1)).moveDown();
    }

    @Test
    void testMoveDownAtMaxY() {
        Position pos = mock(Position.class);
        when(ship.getPosition()).thenReturn(pos);
        when(pos.getY()).thenReturn(10);
        when(space.getMaxY()).thenReturn(10);

        KeyStroke key = new KeyStroke(KeyType.ArrowDown);
        controller.handleInput(key);

        verify(ship, never()).moveDown();
    }
}