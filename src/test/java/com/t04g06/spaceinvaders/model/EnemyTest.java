package com.t04g06.spaceinvaders.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.Position;

class EnemyTest {


    private Enemy enemy;

    @BeforeEach
    void setUp() {
        enemy = new Enemy(5, 5);
    }

    @Test
    void testInitialPosition() {
        Position pos = enemy.getPosition();
        assertEquals(5, pos.getX());
        assertEquals(5, pos.getY());
    }

    @Test
    void testMoveLeft() {
        enemy.moveLeft();
        Position pos = enemy.getPosition();
        assertEquals(4, pos.getX());
        assertEquals(5, pos.getY());
    }

    @Test
    void testMoveRight() {
        enemy.moveRight();
        Position pos = enemy.getPosition();
        assertEquals(6, pos.getX());
        assertEquals(5, pos.getY());
    }

    @Test
    void testMoveDown() {
        enemy.moveDown();
        Position pos = enemy.getPosition();
        assertEquals(5, pos.getX());
        assertEquals(15, pos.getY());
    }

    @Test
    void testMultipleMoves() {
        enemy.moveLeft();
        enemy.moveRight();
        enemy.moveDown();
        Position pos = enemy.getPosition();
        assertEquals(5, pos.getX());
        assertEquals(15, pos.getY());
    }

}