package com.t04g06.spaceinvaders.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ShipTest {
    private Ship ship;

    @BeforeEach
    public void setUp() {
        ship = new Ship(5,5);
    }

    @Test
    public void testConstructor() {
        Position pos = ship.getPosition();
        assertEquals(5, pos.getX());
        assertEquals(5, pos.getY());
    }

    @Test
    public void testMoveLeft() {
        ship.moveLeft();
        Position pos = ship.getPosition();
        assertEquals(4, pos.getX());
        assertEquals(5, pos.getY());
    }

    @Test public void testMoveRight() {
        ship.moveRight();
        Position pos = ship.getPosition();
        assertEquals(6,pos.getX());
        assertEquals(5, pos.getY());
    }

    @Test
    public void testMoveUp() {
        ship.moveUp();
        Position pos = ship.getPosition();
        assertEquals(5,pos.getX());
        assertEquals(4, pos.getY());
    }

    @Test
    public void testMoveDown() {
        ship.moveDown();
        Position pos = ship.getPosition();
        assertEquals(5,pos.getX());
        assertEquals(6, pos.getY());
    }

    @Test
    public void testSetPosition(){
        Position newPos = new Position(6,7);
        ship.setPosition(newPos);
        Position actualPos = ship.getPosition();
        assertEquals(6, actualPos.getX());
        assertEquals(7, actualPos.getY());
    }
}
