package com.t04g06.spaceinvaders.controller;

import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.model.Levels.LevelOneSpace;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class EnemyContrTest {

    private Enemy enemy;
    private LevelOneSpace space;
    private EnemyController controller;
    private Position position;

    @BeforeEach
    void setUp() {
        enemy = mock(Enemy.class);
        position = mock(Position.class);
        when(enemy.getPosition()).thenReturn(position);
        space = mock(LevelOneSpace.class);
        controller = new EnemyController(enemy, space);
    }

    @Test
    void testMoveLeftWhenControlFalseAndXAboveLimit() {
        when(position.x()).thenReturn(10);
        when(space.getMinX()).thenReturn(0);

        controller.update();

        verify(enemy, times(1)).moveLeft();
        verify(enemy, never()).moveDown();
        verify(enemy, never()).moveRight();
    }

    @Test
    void testMoveDownAndControlTrueWhenLeftLimitReached() {
        when(position.x()).thenReturn(5);
        when(space.getMinX()).thenReturn(0);

        controller.update();

        verify(enemy, times(1)).moveDown();
        verify(enemy, never()).moveLeft();
        verify(enemy, never()).moveRight();
    }

    @Test
    void testMoveRightWhenControlTrueAndXBelowMaxLimit() {
        when(position.x()).thenReturn(5);
        when(space.getMinX()).thenReturn(0);
        controller.update();

        when(position.x()).thenReturn(6);
        when(space.getMaxX()).thenReturn(15);
        controller.update();

        verify(enemy, times(1)).moveRight();
    }

    @Test
    void testMoveDownAndControlFalseWhenRightLimitReached() {
        when(position.x()).thenReturn(5);
        when(space.getMinX()).thenReturn(0);
        controller.update();

        when(position.x()).thenReturn(10);
        when(space.getMaxX()).thenReturn(15);
        controller.update();

        verify(enemy, times(2)).moveDown();
    }

}