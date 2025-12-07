package com.t04g06.spaceinvaders.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EnemyTest {


    private Enemy enemy;

    @BeforeEach
    void setUp() {
        enemy = new Enemy(5, 5);
    }

    @Test
    void testInitialPosition() {
        Position pos = enemy.getPosition();
        assertEquals(5, pos.x());
        assertEquals(5, pos.y());
    }

    @Test
    void testMoveLeft() {
        enemy.moveLeft();
        Position pos = enemy.getPosition();
        assertEquals(4, pos.x());
        assertEquals(5, pos.y());
    }

    @Test
    void testMoveRight() {
        enemy.moveRight();
        Position pos = enemy.getPosition();
        assertEquals(6, pos.x());
        assertEquals(5, pos.y());
    }

    @Test
    void testMoveDown() {
        enemy.moveDown();
        Position pos = enemy.getPosition();
        assertEquals(5, pos.x());
        assertEquals(15, pos.y());
    }

    @Test
    void testMultipleMoves() {
        enemy.moveLeft();
        enemy.moveRight();
        enemy.moveDown();
        Position pos = enemy.getPosition();
        assertEquals(5, pos.x());
        assertEquals(15, pos.y());
    }

}